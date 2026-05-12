package org.iesch.TuerceBotas.model.MemberEntities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.iesch.TuerceBotas.model.Enums.PaymentMethod;
import org.iesch.TuerceBotas.model.Enums.PaymentState;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Builder.Default
    @Column(updatable = false, nullable = false, unique = true)
    private UUID uuid = UUID.randomUUID();

    @NotBlank(message = "El concepto no puede estar vacio")
    private String concept;
    @NotNull
    private Double amount;
    @Enumerated(EnumType.STRING)
    @NotNull
    private PaymentMethod paymentMethod;
    @NotNull
    private LocalDateTime paymentDate;

    @Enumerated(EnumType.STRING)
    @NotNull
    private PaymentState paymentState;

    private String paymentToken;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "pass_id")
    private Pass pass;

    @PrePersist
    protected void onCreate(){
        this.paymentDate = LocalDateTime.now();
    }

}
