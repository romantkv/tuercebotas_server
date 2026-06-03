package org.iesch.TuerceBotas.model.GameEntities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.iesch.TuerceBotas.model.Enums.MatchStatus;
import org.iesch.TuerceBotas.model.Enums.MatchType;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "matches")
@Entity
public class Match {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Builder.Default
    @Column(updatable = false, nullable = false, unique = true)
    private UUID uuid = UUID.randomUUID();

    @Column(unique = true)
    private LocalDate matchDate;
    private LocalTime matchTime;

    @NotNull
    private MatchType matchType;
    @NotNull
    private Boolean localMatch;

    private Integer homeGoals;
    private Integer awayGoals;

    //TODO: Añadir constaints en bd sql para que solo pueda existir 1 con matchStatus = IN_PLAY
    @NotNull
    private MatchStatus matchStatus;

    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team otherTeam;
}
