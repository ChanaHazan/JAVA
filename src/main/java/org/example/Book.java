package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;

import java.util.Date;

@Data
@Entity
public class Book extends Item{
    @Enumerated(EnumType.STRING)
    private Category category;
    private Date _year;
}
