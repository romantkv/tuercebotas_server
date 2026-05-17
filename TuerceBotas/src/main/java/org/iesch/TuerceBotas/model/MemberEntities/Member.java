package org.iesch.TuerceBotas.model.MemberEntities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.iesch.TuerceBotas.model.Enums.MemberState;
import org.iesch.TuerceBotas.model.Enums.MemberType;
import org.iesch.TuerceBotas.model.Enums.Role;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Builder.Default
    @Column(updatable = false, nullable = false, unique = true)
    private UUID uuid = UUID.randomUUID();

    @NotBlank(message = "El dni no puede estar vacio")
    @Column(nullable = false, unique = true)
    private String DNI;

    @NotBlank
    private String name;
    @NotBlank
    private String lastName;
    @NotNull
    private LocalDate birthDate;
    private String address;
    @NotBlank(message = "El email no puede estar vacio")
    @Column(nullable = false,unique = true)
    private String email;
    private String phoneNumber;

    @NotNull
    private LocalDate registerDate;

    @Enumerated(EnumType.STRING)
    @NotNull
    private MemberType memberType;
    @Builder.Default
    @Enumerated(EnumType.STRING)
    @NotNull
    private MemberState memberState = MemberState.ACTIVE;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @NotNull
    private Role role = Role.MEMBER;

    @NotBlank
    private String passwd;

    @NotNull
    @OneToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "card_id", referencedColumnName = "id")
    private Card card;

    @Builder.Default
    @NotNull
    @OneToMany(mappedBy = "member", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pass> passes = new ArrayList<>();

    @PrePersist
    protected void onCreate(){
        this.registerDate = LocalDate.now();
    }
}
