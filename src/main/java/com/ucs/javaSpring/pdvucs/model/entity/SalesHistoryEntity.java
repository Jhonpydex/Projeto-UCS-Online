package com.ucs.javaSpring.pdvucs.model.entity;

import java.time.LocalDateTime;
import java.util.UUID;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class SalesHistoryEntity {
    private UUID id;
    private OrderEntity order;
    private LocalDateTime localDateTime;
}
