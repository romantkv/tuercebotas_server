package org.iesch.TuerceBotas.model.SponsorEntities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.iesch.TuerceBotas.model.Enums.BenefitType;
import org.iesch.TuerceBotas.model.Enums.ContractState;
import org.iesch.TuerceBotas.model.Enums.SponsorshipType;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Contract {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private Date startDate;
    @NotNull
    private Date endDate;

    private Double paymentAmount;

    @Enumerated(EnumType.STRING)
    private ContractState contractState;

    @Enumerated(EnumType.STRING)
    private SponsorshipType sponsorshipType;
    @Enumerated(EnumType.STRING)
    private List<BenefitType> benefits;

    @ManyToOne
    @JoinColumn(name = "sponsor_id")
    private Sponsor sponsor;
}