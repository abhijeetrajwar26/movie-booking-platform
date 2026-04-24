
package com.xyz.moviebooking.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.*;

@Entity
@Data
public class Show {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Movie movie;

    private String city;
    private LocalDate showDate;
    private LocalTime showTime;
    private Double price;
}
