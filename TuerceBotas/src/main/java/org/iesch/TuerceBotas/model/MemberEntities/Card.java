package org.iesch.TuerceBotas.model.MemberEntities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.iesch.TuerceBotas.model.Enums.CardState;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(updatable = false, nullable = false, unique = true)
    private UUID uuid = UUID.randomUUID();

    @Column(nullable = false, unique = true)
    private Long cardNumber;

    @Enumerated(EnumType.STRING)
    @NotNull
    private CardState cardState;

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
