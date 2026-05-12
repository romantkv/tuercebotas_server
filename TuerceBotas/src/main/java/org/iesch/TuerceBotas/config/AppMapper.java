package org.iesch.TuerceBotas.config;

import org.iesch.TuerceBotas.dto.requests.MemberRegistrationDTO;
import org.iesch.TuerceBotas.dto.requests.NewPaymentRequestDTO;
import org.iesch.TuerceBotas.dto.requests.NewSponsorRequestDTO;
import org.iesch.TuerceBotas.model.MemberEntities.Member;
import org.iesch.TuerceBotas.model.MemberEntities.Payment;
import org.iesch.TuerceBotas.model.SponsorEntities.Sponsor;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AppMapper {

    Member toEntity(MemberRegistrationDTO dto);

    Payment toEntity(NewPaymentRequestDTO dto);

    Sponsor toEntity(NewSponsorRequestDTO dto);
}
