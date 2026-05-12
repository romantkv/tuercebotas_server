package org.iesch.TuerceBotas.controller;

import lombok.RequiredArgsConstructor;
import org.iesch.TuerceBotas.dto.requests.NewPaymentRequestDTO;
import org.iesch.TuerceBotas.dto.responses.PaymentResponseDTO;
import org.iesch.TuerceBotas.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/payments")
@RequiredArgsConstructor
public class PaymentController {

    /*
    private final PaymentService paymentService;

    @PostMapping("new")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PaymentResponseDTO> createPayment(@RequestBody NewPaymentRequestDTO request){
        PaymentResponseDTO response = paymentService.newPayment(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("me")
    public ResponseEntity<List<PaymentResponseDTO>> getMyPayments(@AuthenticationPrincipal String uuid){
        List<PaymentResponseDTO> response = paymentService.getMyPayments(uuid);
        return ResponseEntity.ok(response);
    }
    */


}
