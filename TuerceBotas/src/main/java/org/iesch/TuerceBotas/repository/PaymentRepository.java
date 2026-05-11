package org.iesch.TuerceBotas.repository;

import org.iesch.TuerceBotas.model.MemberEntities.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment,Long> {
}
