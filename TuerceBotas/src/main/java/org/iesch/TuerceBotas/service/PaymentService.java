package org.iesch.TuerceBotas.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.CompletePaymentRequestDTO;
import org.iesch.TuerceBotas.dto.requests.NewPaymentRequestDTO;
import org.iesch.TuerceBotas.dto.responses.PaymentResponseDTO;
import org.iesch.TuerceBotas.exceptions.BusinessException;
import org.iesch.TuerceBotas.exceptions.ResourceNotFoundException;
import org.iesch.TuerceBotas.model.Enums.PaymentMethod;
import org.iesch.TuerceBotas.model.Enums.PaymentState;
import org.iesch.TuerceBotas.model.MemberEntities.Payment;
import org.iesch.TuerceBotas.repository.PaymentRepository;
import org.springframework.context.PayloadApplicationEvent;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentResponseDTO newPayment(NewPaymentRequestDTO request) {
        Payment payment = Payment.builder()
                .concept(request.getConcept())
                .amount(request.getAmount())
                .paymentMethod(request.getPaymentMethod())
                .paymentToken(request.getPaymentToken()).build();

        boolean paid = request.getPaymentMethod() == PaymentMethod.CASH ||
                (request.getPaymentToken() != null && !request.getPaymentToken().isBlank());

        payment.setPaymentState(paid ? PaymentState.COMPLETED : PaymentState.FAILED);

        return new PaymentResponseDTO(paymentRepository.save(payment));
    }

    public List<PaymentResponseDTO> getMyPayments(String uuid) {
        List<Payment> payments = paymentRepository.findAllByMemberUuid(UUID.fromString(uuid));
        return payments.stream().map(PaymentResponseDTO::new).toList();
    }

    @Transactional
    public PaymentResponseDTO completePayment(String uuid, CompletePaymentRequestDTO request) {
        Payment payment = paymentRepository.findByUuid(UUID.fromString(uuid)).orElseThrow(()->
                new ResourceNotFoundException("No such payment in the system"));

        if (payment.getPaymentState() == PaymentState.COMPLETED){
            throw new BusinessException("Payment already completed");
        }

        if (request.getPaymentToken() == null || request.getPaymentToken().isBlank()){
            payment.setPaymentState(PaymentState.FAILED);
        }else{
            payment.setPaymentState(PaymentState.COMPLETED);
        }

        return new PaymentResponseDTO(payment);
    }
}
