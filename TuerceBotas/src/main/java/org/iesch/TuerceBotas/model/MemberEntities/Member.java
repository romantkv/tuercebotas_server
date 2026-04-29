package org.iesch.TuerceBotas.model.MemberEntities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.iesch.TuerceBotas.model.Enums.MemberState;
import org.iesch.TuerceBotas.model.Enums.MemberType;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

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
    private Date birthDate;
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
    @Enumerated(EnumType.STRING)
    @NotNull
    private MemberState memberState;

    @NotBlank
    private String passwd;

    @NotNull
    @OneToOne
    @JoinColumn(name = "card_id", referencedColumnName = "id")
    private Card card;

    @NotNull
    @OneToMany(mappedBy = "member", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pass> passes;
}
