package com.ucs.javaSpring.pdvucs.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
@Entity
@Table(name = "products")
public class ProductEntity {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String code;

    private String description;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private BigDecimal discount;

    @ManyToOne
    @JoinColumn(name = "category_id",nullable = false, referencedColumnName = "id")
    private CategoryEntity category;

    @OneToOne
    @JoinColumn(name = "stock_id",nullable = false, referencedColumnName = "id")
    private StockEntity stock;

    @OneToMany(mappedBy = "id.product")
    private Set<OrderProductEntity> orderProducts = new HashSet<>();
}
