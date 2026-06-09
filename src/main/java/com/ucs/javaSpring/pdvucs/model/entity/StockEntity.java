package com.ucs.javaSpring.pdvucs.model.entity;



import java.util.UUID;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class StockEntity {
    private UUID id;
    private ProductEntity product;
    private Long quantity;

}
