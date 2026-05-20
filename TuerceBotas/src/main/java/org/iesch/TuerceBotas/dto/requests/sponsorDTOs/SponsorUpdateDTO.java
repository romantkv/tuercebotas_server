package org.iesch.TuerceBotas.dto.requests.sponsorDTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SponsorUpdateDTO {

    private String name;

    private String phoneNumber;
    private String address;
    private String email;

    private String sector;
    private String contact;
}
