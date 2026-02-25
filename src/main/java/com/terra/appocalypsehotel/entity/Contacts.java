package com.terra.appocalypsehotel.entity;

import lombok.*;
import jakarta.persistence.Embeddable;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contacts {
    private String phone;
    private String email;
}
