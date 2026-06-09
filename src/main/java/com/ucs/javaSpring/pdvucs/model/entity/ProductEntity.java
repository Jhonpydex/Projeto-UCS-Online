package com.ucs.javaSpring.pdvucs.model.entity;

import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class ProductEntity {
    private UUID id;
    private String name;
    private String code;
    private String description;
    private BigDecimal price;
    private BigDecimal discount;
    private CategoryEntity category;

}
