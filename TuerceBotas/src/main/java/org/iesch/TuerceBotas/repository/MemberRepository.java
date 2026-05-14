package org.iesch.TuerceBotas.repository;

import org.iesch.TuerceBotas.model.MemberEntities.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface MemberRepository extends JpaRepository<Member,Long> {

    Optional<Member> findByDNI(String dni);

    Optional<Member> findByUuid(UUID uuid);

    Optional<Member> findByCard_CardNumber(String cardNumber);

    @Query("SELECT COUNT(DISTINCT m) FROM Member m WHERE m.memberState = ACTIVE")
    Integer countMembers();
}
