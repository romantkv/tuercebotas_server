package org.iesch.TuerceBotas.dto.responses;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.iesch.TuerceBotas.model.Enums.MemberState;
import org.iesch.TuerceBotas.model.Enums.MemberType;
import org.iesch.TuerceBotas.model.Enums.Role;
import org.iesch.TuerceBotas.model.MemberEntities.Member;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MemberResponseDTO {

    private UUID uuid;
    private String dni;
    private String name;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String address;
    private Role role;
    private MemberType memberType;  // Enviamos el String del Enum
    private MemberState memberState; // Enviamos el String del Enum
    private LocalDate registerDate; // Puedes formatearlo a String para el cliente

    // Relaciones simplificadas para evitar ciclos
    private UUID cardUuid;
    private List<PassResponseDTO> passes;

    public MemberResponseDTO(Member member){
        this.uuid = member.getUuid();
        this.dni = member.getDNI();
        this.name = member.getName();
        this.lastName = member.getLastName();
        this.email = member.getEmail();
        this.phoneNumber = member.getPhoneNumber();
        this.address = member.getAddress();
        this.role = member.getRole();
        this.memberType = member.getMemberType();
        this.memberState = member.getMemberState();
        this.registerDate = member.getRegisterDate();

        this.cardUuid = member.getCard().getUuid();
        this.passes = member.getPasses().stream().map(PassResponseDTO::new).toList();
    }

}
