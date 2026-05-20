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
public class LoginRequestDTO {
    @NotBlank(message = "El dni no puede estar vacio")
    private String dni;
    @NotBlank(message = "La contraseña no puede estar vacia")
    private String passwd;
}
