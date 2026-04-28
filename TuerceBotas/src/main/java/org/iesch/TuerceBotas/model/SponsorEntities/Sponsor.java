package org.iesch.TuerceBotas.model.SponsorEntities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Sponsor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nif no puede estar vacio")
    @Column(nullable = false, unique = true)
    private String nif;

    @NotBlank(message = "El nombre no puede estar vacio")
    private String name;
    private String phoneNumber;
    private String address;
    @NotBlank(message = "El email no puede estar vacio")
    private String email;
    private String sector;
    private String contact;

    @OneToMany(mappedBy = "sponsor", cascade = CascadeType.ALL)
    private List<Contract> contracts = new ArrayList<>();
}
