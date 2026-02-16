package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@Entity
public class Loan {
    @Id
    private int id;
    @ManyToOne
    Client client;
    @ManyToOne
    Item item;
    Date loanDate;
    Date returnDate;


}




