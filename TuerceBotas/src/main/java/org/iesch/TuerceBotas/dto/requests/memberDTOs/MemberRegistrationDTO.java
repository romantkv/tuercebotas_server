package org.iesch.TuerceBotas.dto.requests.memberDTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.MemberType;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MemberRegistrationDTO {
    @NotBlank(message = "El DNI no puede estar vacío")
    private String dni;

    @NotBlank(message = "El nombre no puede estar vacío")
    private String name;

    @NotBlank(message = "El apellido no puede estar vacío")
    private String lastName;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha de nacimiento debe estar en el pasado")
    private LocalDate birthDate;

    private String address;
    private String phoneNumber;

    @NotBlank(message = "El email no puede estar vacío")
    @Email(message = "Debe ser un formato de correo electrónico válido")
    private String email;

    @NotNull(message = "El tipo de miembro es obligatorio")
    private MemberType memberType;

    @NotBlank(message = "La contraseña es obligatoria")
    private String passwd;

    @NotBlank(message = "La contraseña es obligatoria")
    private String repeatPasswd;
}
