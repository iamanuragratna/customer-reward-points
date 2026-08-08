package com.charter.customerrewardpoints.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a customer in the reward points system.
 * <p>
 * A customer can have multiple transactions.
 */
@Entity
@Getter
@Setter
@NoArgsConstructor
public class Customer {
    @Id
    private Long id;

    private String name;

    @OneToMany(mappedBy = "customer")
    private List<Transaction> transactions = new ArrayList<>();
}
