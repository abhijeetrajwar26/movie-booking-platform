
package com.xyz.moviebooking.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Movie {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String genre;
}
