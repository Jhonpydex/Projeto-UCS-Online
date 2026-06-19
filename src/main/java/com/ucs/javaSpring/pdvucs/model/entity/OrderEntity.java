package com.ucs.javaSpring.pdvucs.model.entity;

import com.ucs.javaSpring.pdvucs.model.entity.Enum.PaymentMethod;
import com.ucs.javaSpring.pdvucs.model.entity.Enum.StatusOrder;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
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
@Table(name = "orders")
public class OrderEntity {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    @Column(name = "customer_name",nullable = false)
    private String customerName;

    @Column(name = "total_value", nullable = false)
    private BigDecimal totalValue;

    @Column(name = "total_discount", nullable = false)
    private BigDecimal totalDiscount;

    @Enumerated(value = EnumType.STRING)
    @Column(nullable = false)
    private StatusOrder status;

    @Enumerated(value = EnumType.STRING)
    @Column(name = "payment_method",nullable = false)
    private PaymentMethod paymentMethod;

    @OneToMany(mappedBy = "id.order")
    private Set<OrderProductEntity> orderProduct = new HashSet<>();
}
