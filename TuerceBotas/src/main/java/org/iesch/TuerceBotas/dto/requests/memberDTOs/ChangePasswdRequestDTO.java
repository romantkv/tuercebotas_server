package org.iesch.TuerceBotas.dto.requests.memberDTOs;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChangePasswdRequestDTO {

    @NotBlank
    private String currentPasswd;

    @NotBlank
    private String newPasswd;

    @NotBlank
    private String repeatNewPasswd;
}
