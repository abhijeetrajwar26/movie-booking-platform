
package com.xyz.moviebooking.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Booking {
    @Id
    @GeneratedValue
    private Long id;

    private Long userId;

    @ManyToOne
    private Show show;

    private Double totalAmount;
}
