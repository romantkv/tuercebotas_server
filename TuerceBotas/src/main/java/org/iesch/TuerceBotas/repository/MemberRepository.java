package org.iesch.TuerceBotas.repository;

import org.iesch.TuerceBotas.model.MemberEntities.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<Member,Long> {

    Optional<Member> findByDNI(String dni);
}
