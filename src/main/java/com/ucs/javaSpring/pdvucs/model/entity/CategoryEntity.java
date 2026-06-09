package com.ucs.javaSpring.pdvucs.model.entity;

import lombok.*;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class CategoryEntity {
    private UUID id;
    private String name;

}
