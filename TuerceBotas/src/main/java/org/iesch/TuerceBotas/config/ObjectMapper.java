package org.iesch.TuerceBotas.config;

import org.iesch.TuerceBotas.dto.requests.MemberRegistrationDTO;
import org.iesch.TuerceBotas.dto.requests.NewPaymentRequestDTO;
import org.iesch.TuerceBotas.model.MemberEntities.Member;
import org.iesch.TuerceBotas.model.MemberEntities.Payment;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ObjectMapper {

    Member toEntity(MemberRegistrationDTO dto);

    Payment toEntity(NewPaymentRequestDTO dto);
}
