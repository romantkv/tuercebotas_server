package org.iesch.TuerceBotas.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginRequestDTO {
    private String dni;
    private String passwd;
}
