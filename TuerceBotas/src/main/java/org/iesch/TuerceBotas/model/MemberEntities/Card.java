package org.iesch.TuerceBotas.model.MemberEntities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.iesch.TuerceBotas.config.CardNumberGenerator;
import org.iesch.TuerceBotas.model.Enums.CardState;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Builder.Default
    @Column(updatable = false, nullable = false, unique = true)
    private UUID uuid = UUID.randomUUID();

    @Builder.Default
    @Column(nullable = false, unique = true)
    private String cardNumber = CardNumberGenerator.generateCardNumber();

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @NotNull
    private CardState cardState = CardState.ACTIVE;

    @NotNull
    private LocalDate creationDate;

    @NotNull
    private LocalDate expirationDate;

    @PrePersist
    protected void onCreate(){
        this.creationDate = LocalDate.now();
        this.expirationDate = LocalDate.now().plusYears(1);
    }

    @NotNull
    @OneToOne(mappedBy = "card")
    private Member member;
}
