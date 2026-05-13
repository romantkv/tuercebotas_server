package org.iesch.TuerceBotas.repository;

import org.iesch.TuerceBotas.model.MemberEntities.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PaymentRepository extends JpaRepository<Payment,Long> {

    List<Payment> findAllByUuid(UUID uuid);
}
