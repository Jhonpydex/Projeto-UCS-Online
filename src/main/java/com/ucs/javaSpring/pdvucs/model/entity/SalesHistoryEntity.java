package com.ucs.javaSpring.pdvucs.model.entity;

import java.time.LocalDateTime;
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
@Table(name = "sales_histories")
public class SalesHistoryEntity {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    /** Relacionamento 1:1 com Order; carregamento apenas quando acessado (LAZY) */
    @OneToOne(fetch = FetchType.LAZY)
    /** Chave estrangeira 'order_id' que referencia o id de Order */
    @JoinColumn(name = "order_id",referencedColumnName = "id",nullable = false)
    private OrderEntity order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seller_id",referencedColumnName = "id",nullable = false)
    private SellerEntity seller;

    @Column(nullable = false)
    private LocalDateTime localDateTime;
}
