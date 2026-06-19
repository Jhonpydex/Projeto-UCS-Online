package com.ucs.javaSpring.pdvucs.model.entity;

import java.math.BigDecimal;

import com.ucs.javaSpring.pdvucs.model.entity.pk.OrderProductPK;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
@Entity
@Table(name = "orders_products")
public class OrderProductEntity {


    @EmbeddedId
    private OrderProductPK id;

    @Column(nullable = false)
    private Long quantity;

    @Column(nullable = false)
    private BigDecimal value;
}
