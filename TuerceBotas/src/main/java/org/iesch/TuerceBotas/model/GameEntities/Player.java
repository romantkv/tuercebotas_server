package org.iesch.TuerceBotas.model.GameEntities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.iesch.TuerceBotas.model.Enums.PlayerGoodFoot;
import org.iesch.TuerceBotas.model.Enums.PlayerPosition;
import org.iesch.TuerceBotas.model.Enums.PlayerStatus;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Builder.Default
    @Column(updatable = false, nullable = false, unique = true)
    private UUID uuid = UUID.randomUUID();

    @NotBlank
    private String name;

    @NotBlank
    private String lastName;

    @NotNull
    @Column(nullable = false, unique = true)
    private Integer number;

    @NotNull
    @Enumerated(EnumType.STRING)
    private PlayerPosition playerPosition;

    @NotNull
    @Enumerated(EnumType.STRING)
    private PlayerGoodFoot goodFoot;

    @NotNull
    @Enumerated(EnumType.STRING)
    private PlayerStatus playerStatus;

    @NotNull
    @Builder.Default
    private Integer goals = 0;

    @NotNull
    @Builder.Default
    private Integer assists = 0;

    @NotNull
    @Builder.Default
    private Integer yellowCards = 0;

    @NotNull
    @Builder.Default
    private Integer redCards = 0;
}
