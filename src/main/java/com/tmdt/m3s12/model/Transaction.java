package com.tmdt.m3s12.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Transaction {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Supply supply;

    private Integer amount;

    @Enumerated(EnumType.STRING)
    private TransactionType type; // IMPORT / EXPORT

    private LocalDateTime createdAt;
}
