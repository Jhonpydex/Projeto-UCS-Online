package com.ucs.javaSpring.pdvucs.model.entity;

import com.ucs.javaSpring.pdvucs.model.entity.Enum.ReasonLeaving;

import java.util.UUID;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class StockHistoricalEntity {
    private UUID id;
    private StockEntity stockEntity;
    private Long quantityLeaving;
    private ReasonLeaving reasonLeaving;
    private String comentaryLeaving;
}
