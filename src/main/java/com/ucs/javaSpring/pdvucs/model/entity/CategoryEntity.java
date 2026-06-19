package com.ucs.javaSpring.pdvucs.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
@Entity
@Table (name = "categories")
public class CategoryEntity {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    @Column (unique = true, nullable = false)
    private String name;

}
