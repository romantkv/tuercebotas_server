package org.iesch.TuerceBotas.config;

import org.iesch.TuerceBotas.dto.requests.MemberRegistrationDTO;
import org.iesch.TuerceBotas.model.MemberEntities.Member;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MemberMapper {

    Member toEntity(MemberRegistrationDTO dto);
}
