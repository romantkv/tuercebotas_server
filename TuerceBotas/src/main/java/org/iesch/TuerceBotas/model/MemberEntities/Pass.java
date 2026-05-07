package org.iesch.TuerceBotas.model.MemberEntities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.iesch.TuerceBotas.model.Enums.PassState;
import org.iesch.TuerceBotas.model.Enums.PassType;
import org.iesch.TuerceBotas.model.Enums.PassZone;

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
public class Pass {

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
    private Double price;

    @NotNull
    private Integer usesLeft;

    @NotNull
    private PassZone zone;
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
    @Builder.Default
    @OneToMany(mappedBy = "pass", cascade = CascadeType.ALL)
    private List<Payment> payments = new ArrayList<>();

    @PrePersist
    protected void onCreate(){
        this.startDate = LocalDate.now();
    }

}
