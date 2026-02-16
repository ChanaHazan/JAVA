package org.example;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "CLIENT_TABLE")
public class Client {

    @Id
    private int id;

    @Embedded
    private ContactDetails contactDetails;
}
