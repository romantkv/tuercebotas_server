package org.iesch.TuerceBotas.repository;

import org.iesch.TuerceBotas.model.Enums.ContractState;
import org.iesch.TuerceBotas.model.SponsorEntities.Contract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ContractRepository extends JpaRepository<Contract,Long> {

    List<Contract> findAllBySponsor_Uuid(UUID uuid);

    Optional<Contract> findByUuid(UUID uuid);

    List<Contract> findByContractStateAndEndDateBefore(ContractState contractState, LocalDate endDateBefore);

    @Query("SELECT SUM(c.paymentAmount) FROM Contract c")
    Double sumAllAmounts();

    @Query("SELECT SUM(c.paymentAmount) FROM Contract c WHERE c.sponsor.uuid = :sponsorUuid")
    Double sumSponsorAmount(UUID sponsorUuid);
}
