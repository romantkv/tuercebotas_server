package org.iesch.TuerceBotas.model.MemberEntities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.iesch.TuerceBotas.model.Enums.PaymentMethod;
import org.iesch.TuerceBotas.model.Enums.PaymentState;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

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
    private LocalDate paymentDate;

    @Enumerated(EnumType.STRING)
    @NotNull
    private PaymentState paymentState;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "pass_id")
    private Pass pass;

}
