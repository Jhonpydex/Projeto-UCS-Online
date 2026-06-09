package com.ucs.javaSpring.pdvucs.model.entity;
import lombok.*;

import java.util.UUID;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class UserEntity {
    private UUID id;
    private String login;
    private String senha;
    private String email;
    private UserProfile profile;
}
