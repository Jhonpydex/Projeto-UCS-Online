package com.ucs.javaSpring.pdvucs.model.entity;

import java.math.BigDecimal;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class OrderProductEntity {
    private ProductEntity product;
    private OrderEntity order;
    private Long quantity;
    private BigDecimal value;
}
