package org.iesch.TuerceBotas.dto.requests.memberDTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MemberUpdateDTO {

    private String name;
    private String lastname;
    private String address;
    private String email;
    private String phoneNumber;
}
