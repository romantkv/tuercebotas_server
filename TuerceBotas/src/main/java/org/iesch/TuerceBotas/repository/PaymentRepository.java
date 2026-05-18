package org.iesch.TuerceBotas.repository;

import org.iesch.TuerceBotas.model.MemberEntities.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByUuid(UUID uuid);

    List<Payment> findAllByPass_Member_Uuid(UUID memberUuid);
}