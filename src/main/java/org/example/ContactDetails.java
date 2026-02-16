package org.example;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class ContactDetails {

    private String name;
    private String phone;
}
