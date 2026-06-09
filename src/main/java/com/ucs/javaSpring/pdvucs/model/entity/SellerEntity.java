package com.ucs.javaSpring.pdvucs.model.entity;

import java.util.UUID;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class SellerEntity {
    private UUID id;
    private String name;
    private String cpf;
    private Double comission;
}
