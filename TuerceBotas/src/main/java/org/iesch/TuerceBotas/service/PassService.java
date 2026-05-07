package org.iesch.TuerceBotas.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.BuyPassRequestDTO;
import org.iesch.TuerceBotas.dto.responses.PassResponseDTO;
import org.iesch.TuerceBotas.exceptions.BusinessException;
import org.iesch.TuerceBotas.exceptions.MemberNotFoundException;
import org.iesch.TuerceBotas.model.Enums.PassState;
import org.iesch.TuerceBotas.model.Enums.PaymentState;
import org.iesch.TuerceBotas.model.MemberEntities.Member;
import org.iesch.TuerceBotas.model.MemberEntities.Pass;
import org.iesch.TuerceBotas.model.MemberEntities.Payment;
import org.iesch.TuerceBotas.repository.MemberRepository;
import org.iesch.TuerceBotas.repository.PassRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PassService {

    private final MemberRepository memberRepository;
    private final PassRepository passRepository;

    @Transactional
    public PassResponseDTO registerPass(String uuid, BuyPassRequestDTO request) {
        Member member = memberRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(() ->
                new MemberNotFoundException("coudnt find member with uuid: " + uuid));

        LocalDate endDate;
        double price;
        int usesLeft;

        switch (request.getPassType()) {
            case SEASON_PASS -> {
                int endYear = LocalDate.now().getMonthValue() >= 7 ? LocalDate.now().getYear() + 1 : LocalDate.now().getYear();
                endDate = LocalDate.of(endYear, 6, 30);
                price = 250D;
                usesLeft = -1;
            }

            case MULTI_PASS -> {
                endDate = LocalDate.now().plusYears(1);
                price = 49.99;
                usesLeft = 10;
            }

            case LEAGUE_ONLY -> {
                int endYear = LocalDate.now().getMonthValue() >= 7 ? LocalDate.now().getYear() + 1 : LocalDate.now().getYear();
                endDate = LocalDate.of(endYear, 6, 30);
                price = 99.99;
                usesLeft = -1;
            }

            case RECHARGEABLE -> {
                endDate = LocalDate.now().plusYears(1);
                price = 60D;
                usesLeft = 5;
            }

            case PAY_AS_YOU_GO -> {
                if (request.getPaymentToken() == null || request.getPaymentToken().isBlank()) {
                    throw new BusinessException("There is no credit card associated");
                }
                endDate = LocalDate.now().plusYears(1);
                price = 0D;
                usesLeft = -1;
            }

            default -> throw new BusinessException("Type is not supported by the system");
        }

        Pass newPass = Pass.builder()
                .member(member)
                .startDate(LocalDate.now())
                .endDate(endDate)
                .price(price)
                .usesLeft(usesLeft)
                .zone(request.getZone())
                .seat(request.getSeat())
                .passType(request.getPassType())
                .passState(request.getPaymentToken() != null ? PassState.PAID : PassState.PENDING)
                .build();

        Payment passPayment = Payment.builder()
                .concept("Pass:" + request.getPassType()+" Zone: "+request.getZone())
                .amount(price)
                .paymentMethod(request.getPaymentMethod())
                .paymentDate(LocalDate.now())
                .paymentState(request.getPaymentToken() != null ? PaymentState.COMPLETED : PaymentState.PROCESSING)
                .pass(newPass).build();

        newPass.getPayments().add(passPayment);

        Pass savedPass = passRepository.save(newPass);

        return new PassResponseDTO(savedPass);
    }
}
