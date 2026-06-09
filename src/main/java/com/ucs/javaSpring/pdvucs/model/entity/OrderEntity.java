package com.ucs.javaSpring.pdvucs.model.entity;

import com.ucs.javaSpring.pdvucs.model.entity.Enum.StatusOrder;

import java.math.BigDecimal;
import java.util.UUID;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class OrderEntity {
    private UUID id;
    private String customerName;
    private BigDecimal totalValue;
    private BigDecimal totalDiscount;
    private StatusOrder status;
}
