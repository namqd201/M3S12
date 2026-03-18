package com.tmdt.m3s12.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Supply {
    @Id
    @GeneratedValue
    private Long id;

    private String name;
    private String specification;
    private String provider;

    private Integer quantity;

    private Boolean isDeleted;
}
