package com.example.expense.entity;


import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;

@Entity
@Table(name="expense_entries")
@Data
@NoArgsConstructor
public class Expense {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String description;

        private Integer price;

        @CreationTimestamp
        @Column(updatable = false)
        private LocalDate date;

}
