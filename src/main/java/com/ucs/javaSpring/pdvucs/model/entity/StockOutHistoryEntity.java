package com.ucs.javaSpring.pdvucs.model.entity;

import com.ucs.javaSpring.pdvucs.model.entity.Enum.ReasonLeaving;

import java.util.UUID;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
@Entity
@Table(name = "stocks_out_histories")
public class StockOutHistoryEntity {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "stock_id",referencedColumnName = "id",nullable = false)
    private StockEntity stock;

    @Column(nullable = false)
    private Long quantity;

    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private ReasonLeaving reason;

    private String comentary;
}
