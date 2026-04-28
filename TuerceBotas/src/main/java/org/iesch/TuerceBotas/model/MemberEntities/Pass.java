package org.iesch.TuerceBotas.model.MemberEntities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.iesch.TuerceBotas.model.Enums.PassState;
import org.iesch.TuerceBotas.model.Enums.PassType;

import java.util.Date;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Pass {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private Date startDate;
    @NotNull
    private Date endDate;
    @NotNull
    private Double price;

    private String zone;
    private String seat;

    @Enumerated(EnumType.STRING)
    @NotNull
    private PassType passType;
    @Enumerated(EnumType.STRING)
    @NotNull
    private PassState passState;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "member_id")
    private Member member;

    @NotNull
    @OneToMany(mappedBy = "pass", cascade = CascadeType.ALL)
    private List<Payment> payments;

}
