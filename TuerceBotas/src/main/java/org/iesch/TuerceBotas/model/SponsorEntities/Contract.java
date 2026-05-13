package org.iesch.TuerceBotas.model.SponsorEntities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.iesch.TuerceBotas.model.Enums.BenefitType;
import org.iesch.TuerceBotas.model.Enums.ContractState;
import org.iesch.TuerceBotas.model.Enums.SponsorshipType;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Contract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Builder.Default
    @Column(updatable = false, nullable = false, unique = true)
    private UUID uuid = UUID.randomUUID();

    @NotNull
    private LocalDate startDate;
    @NotNull
    private LocalDate endDate;

    @NotNull
    private Double paymentAmount;

    @NotNull
    @Enumerated(EnumType.STRING)
    private ContractState contractState;

    @NotNull
    @Enumerated(EnumType.STRING)
    private SponsorshipType sponsorshipType;

    @Enumerated(EnumType.STRING)
    private BenefitType benefit;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "sponsor_id")
    private Sponsor sponsor;
}