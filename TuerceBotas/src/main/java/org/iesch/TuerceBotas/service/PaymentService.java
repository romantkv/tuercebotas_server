package org.iesch.TuerceBotas.service;

import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.config.AppMapper;
import org.iesch.TuerceBotas.dto.requests.NewPaymentRequestDTO;
import org.iesch.TuerceBotas.dto.responses.PaymentResponseDTO;
import org.iesch.TuerceBotas.model.Enums.PaymentMethod;
import org.iesch.TuerceBotas.model.Enums.PaymentState;
import org.iesch.TuerceBotas.model.MemberEntities.Payment;
import org.iesch.TuerceBotas.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final AppMapper appMapper;
    private final PaymentRepository paymentRepository;

    public PaymentResponseDTO newPayment(NewPaymentRequestDTO request) {
        Payment payment = appMapper.toEntity(request);

        boolean paid = request.getPaymentMethod() == PaymentMethod.CASH ||
                (request.getPaymentToken() != null && !request.getPaymentToken().isBlank());

        payment.setPaymentState(paid ? PaymentState.COMPLETED : PaymentState.FAILED);

        return new PaymentResponseDTO(paymentRepository.save(payment));
    }

    public List<PaymentResponseDTO> getMyPayments(String uuid) {
        List<Payment> payments = paymentRepository.findAllByUuid(UUID.fromString(uuid));
        return payments.stream().map(PaymentResponseDTO::new).toList();
    }
}
