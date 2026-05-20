package org.iesch.TuerceBotas.dto.requests.memberDTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.MemberState;
import org.iesch.TuerceBotas.model.Enums.MemberType;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdminMemberUpdateDTO {
    private String DNI;
    private LocalDate birthDate;
    private MemberType memberType;
    private MemberState memberState;
}
