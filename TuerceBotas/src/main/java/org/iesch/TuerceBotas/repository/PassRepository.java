package org.iesch.TuerceBotas.repository;

import org.iesch.TuerceBotas.model.Enums.PassState;
import org.iesch.TuerceBotas.model.MemberEntities.Pass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PassRepository extends JpaRepository<Pass,Long> {

    Optional<Pass> findByUuid(UUID uuid);

    List<Pass> findAllByMember_Uuid(UUID uuid);

    List<Pass> findByPassStateAndEndDateBefore(PassState passState, LocalDate endDateBefore);
}
