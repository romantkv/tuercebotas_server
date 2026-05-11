package org.iesch.TuerceBotas.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.BuyPassRequestDTO;
import org.iesch.TuerceBotas.dto.requests.PassUpdateRequestDTO;
import org.iesch.TuerceBotas.dto.requests.RechargeRequestDTO;
import org.iesch.TuerceBotas.dto.responses.PassResponseDTO;
import org.iesch.TuerceBotas.dto.responses.PaymentResponseDTO;
import org.iesch.TuerceBotas.exceptions.BusinessException;
import org.iesch.TuerceBotas.exceptions.ResourceNotFoundException;
import org.iesch.TuerceBotas.model.Enums.PassState;
import org.iesch.TuerceBotas.model.Enums.PassType;
import org.iesch.TuerceBotas.model.Enums.PaymentMethod;
import org.iesch.TuerceBotas.model.Enums.PaymentState;
import org.iesch.TuerceBotas.model.MemberEntities.Card;
import org.iesch.TuerceBotas.model.MemberEntities.Member;
import org.iesch.TuerceBotas.model.MemberEntities.Pass;
import org.iesch.TuerceBotas.model.MemberEntities.Payment;
import org.iesch.TuerceBotas.repository.CardRepository;
import org.iesch.TuerceBotas.repository.MemberRepository;
import org.iesch.TuerceBotas.repository.PassRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PassService {

    private final MemberRepository memberRepository;
    private final PassRepository passRepository;
    private final CardRepository cardRepository;

    @Transactional
    public PassResponseDTO registerPass(String uuid, BuyPassRequestDTO request) {
        Member member = memberRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(() ->
                new ResourceNotFoundException("couldn't find member with uuid: " + uuid));

        LocalDate endDate;
        double price;
        int usesLeft;

        switch (request.getPassType()) {
            case SEASON_PASS -> {
                int endYear = LocalDate.now().getMonthValue() >= 7 ? LocalDate.now().getYear() + 1 : LocalDate.now().getYear();
                endDate = LocalDate.of(endYear, 6, 30);
                price = 250;
                usesLeft = -1;
            }

            case MULTI_PASS -> {
                endDate = LocalDate.now().plusYears(1);
                price = 80;
                usesLeft = 10;
            }

            case LEAGUE_ONLY -> {
                int endYear = LocalDate.now().getMonthValue() >= 7 ? LocalDate.now().getYear() + 1 : LocalDate.now().getYear();
                endDate = LocalDate.of(endYear, 6, 30);
                price = 100;
                usesLeft = -1;
            }

            case RECHARGEABLE -> {
                endDate = LocalDate.now().plusYears(1);
                price = 60;
                usesLeft = 5;
            }

            case PAY_AS_YOU_GO -> {
                if (request.getPaymentToken() == null || request.getPaymentToken().isBlank()) {
                    throw new BusinessException("There is no credit card associated");
                }
                endDate = LocalDate.now().plusYears(1);
                price = 0;
                usesLeft = -1;
            }

            default -> throw new BusinessException("Type is not supported by the system");
        }

        boolean paid = request.getPaymentMethod() == PaymentMethod.CASH || request.getPaymentToken() != null;

        Pass newPass = Pass.builder()
                .member(member)
                .startDate(LocalDate.now())
                .endDate(endDate)
                .price(price)
                .usesLeft(usesLeft)
                .zone(request.getZone())
                .seat(request.getSeat())
                .passType(request.getPassType())
                .passState(paid ? PassState.ACTIVE : PassState.PENDING)
                .build();

        Payment passPayment = Payment.builder()
                .concept("Initial Payment | Pass:" + request.getPassType()+" Zone: "+request.getZone())
                .amount(price)
                .paymentMethod(request.getPaymentMethod())
                .paymentDate(LocalDateTime.now())
                .paymentState(paid ? PaymentState.COMPLETED : PaymentState.PROCESSING)
                .paymentToken(request.getPaymentToken())
                .pass(newPass).build();

        newPass.getPayments().add(passPayment);

        Pass savedPass = passRepository.save(newPass);

        return new PassResponseDTO(savedPass);
    }

    @Transactional
    public PaymentResponseDTO chargeNewUse(String cardNumber) {
        Card card = cardRepository.findByCardNumber(cardNumber).orElseThrow(()->
                new ResourceNotFoundException("No such card in the system"));

        Pass pass = card.getMember().getPasses().stream()
                .filter(p -> p.getPassState() == PassState.ACTIVE)
                .filter(p-> p.getPassType() == PassType.PAY_AS_YOU_GO)
                .findFirst()
                .orElseThrow(()-> new BusinessException("Member doesn't have Pay As You Go pass active"));

        boolean alreadyPaid = pass.getPayments().stream()
                .anyMatch(p -> p.getPaymentDate().toLocalDate().equals(LocalDate.now()) && p.getPaymentState() == PaymentState.COMPLETED);

        if (alreadyPaid){
            throw new BusinessException("Member already bought a pass today");
        }

        Optional<String> savedToken = pass.getPayments().stream()
                .map(Payment::getPaymentToken)
                .filter(token -> token != null && !token.isBlank())
                .findFirst();

        Payment ticketPayment = Payment.builder()
                .concept("Ticket bought on box office (member discount)")
                .amount(15.00)
                .paymentMethod(PaymentMethod.CARD)
                .paymentDate(LocalDateTime.now())
                .paymentState(savedToken.isPresent() ? PaymentState.COMPLETED : PaymentState.FAILED)
                .paymentToken(savedToken.orElse(null))
                .pass(pass)
                .build();

        pass.getPayments().add(ticketPayment);

        passRepository.saveAndFlush(pass);

        return new PaymentResponseDTO(ticketPayment);
    }

    @Transactional
    public PassResponseDTO rechargePass(String passUuid, RechargeRequestDTO request) {
        Pass pass = passRepository.findByUuid(UUID.fromString(passUuid)).orElseThrow(()->
                new ResourceNotFoundException("No such pass in the system"));

        if (pass.getPassType() != PassType.RECHARGEABLE){
            throw new BusinessException("Pass type must be RECHARGEABLE");
        }

        boolean paid = request.getPaymentMethod() == PaymentMethod.CASH ||
                (request.getPaymentToken() != null && !request.getPaymentToken().isBlank());

        if (paid) {
            pass.setUsesLeft(pass.getUsesLeft() + request.getNumberUses());
        }

        Payment newPayment = Payment.builder()
                .concept("Pass recharge with "+request.getNumberUses()+" uses")
                .amount(request.getNumberUses()*12D)
                .paymentMethod(request.getPaymentMethod())
                .paymentDate(LocalDateTime.now())
                .paymentState(paid ? PaymentState.COMPLETED : PaymentState.FAILED)
                .paymentToken(request.getPaymentToken())
                .pass(pass).build();

        pass.getPayments().add(newPayment);

        return new PassResponseDTO(pass);
    }

    @Transactional
    public PassResponseDTO consumeAccess(String passUuid) {
        Pass pass = passRepository.findByUuid(UUID.fromString(passUuid)).orElseThrow(()->
                new ResourceNotFoundException("No such pass in the system"));

        if (pass.getPassState() != PassState.ACTIVE){
            throw new BusinessException("Access denied: The pass is not active");
        }

        if (pass.getEndDate().isBefore(LocalDate.now())){
            throw new BusinessException("Access denied: The pass is expired");
        }

        switch (pass.getPassType()){
            case SEASON_PASS,LEAGUE_ONLY ->
            {
                return new PassResponseDTO(pass);
            }
            case MULTI_PASS, RECHARGEABLE ->
            {
                if (pass.getUsesLeft() == 0){
                    throw new BusinessException("Access denied: No uses left in the pass");
                }
                pass.setUsesLeft(pass.getUsesLeft() - 1);
                return new PassResponseDTO(pass);
            }
            case PAY_AS_YOU_GO ->{
                boolean alreadyPaid = pass.getPayments().stream()
                        .anyMatch(p -> p.getPaymentDate().toLocalDate().equals(LocalDate.now()) && p.getPaymentState() == PaymentState.COMPLETED);
                if (!alreadyPaid){
                    throw new BusinessException("Access denied: there is no payment on today's date");
                }
                return new PassResponseDTO(pass);
            }
        }

        throw new BusinessException("Something went wrong, please try again later");
    }

    public List<PassResponseDTO> getPasses() {
        List<Pass> passes = passRepository.findAll();

        return passes.stream().map(PassResponseDTO::new).toList();
    }

    public List<PassResponseDTO> getUserPasses(String uuid) {
        List<Pass> passes = passRepository.findAllByUuid(UUID.fromString(uuid));

        return passes.stream().map(PassResponseDTO::new).toList();
    }

    public PassResponseDTO getPass(String uuid) {
        Pass pass = passRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(()->
                new ResourceNotFoundException("No such pass in the system"));

        return new PassResponseDTO(pass);
    }

    @Transactional
    public PassResponseDTO updatePass(String uuid, PassUpdateRequestDTO request) {
        Pass pass = passRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(()->
                new ResourceNotFoundException("No such pass in the system"));

        pass.setZone(request.getZone() != null ? request.getZone() : pass.getZone());
        pass.setSeat(request.getSeat());
        pass.setEndDate(request.getEndDate() != null ? request.getEndDate() : pass.getEndDate());
        pass.setPassState(request.getPassState() != null ? request.getPassState() : pass.getPassState());

        return new PassResponseDTO(pass);
    }
}
