package org.iesch.TuerceBotas.model.GameEntities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Builder.Default
    @Column(updatable = false, nullable = false, unique = true)
    private UUID uuid = UUID.randomUUID();

    @NotBlank
    @Column(unique = true, nullable = false)
    private String name;

    @NotBlank
    @Column(unique = true, nullable = false)
    private String abbreviation;

    @NotBlank
    private String stadium;

    @NotBlank
    private String imageUrl;

    @NotNull
    @Builder.Default
    private Integer playedMatches = 0;

    @NotNull
    @Builder.Default
    private Integer matchesWon = 0;

    @NotNull
    @Builder.Default
    private Integer matchesDrawn = 0;

    @NotNull
    @Builder.Default
    private Integer matchesLost = 0;

    @NotNull
    @Builder.Default
    private Integer goalsScored = 0;

    @NotNull
    @Builder.Default
    private Integer goalsReceived = 0;

    @NotNull
    @Builder.Default
    private Integer points = 0;

    //TODO: Añadir constraints directamente en la base de datos sql para que solo pueda haber solo 1 con isMyTeam true
    @NotNull
    @Builder.Default
    private Boolean isMyTeam = false;

    @Builder.Default
    @OneToMany(mappedBy = "otherTeam", cascade = CascadeType.ALL)
    private List<Match> matches = new ArrayList<>();
}
