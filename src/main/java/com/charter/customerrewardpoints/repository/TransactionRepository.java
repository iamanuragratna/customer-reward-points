package com.charter.customerrewardpoints.repository;

import com.charter.customerrewardpoints.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for accessing transaction data.
 * <p>
 * Provides standard CRUD operations for the Transaction entity
 * through Spring Data JPA.
 */
@Repository
public interface TransactionRepository extends JpaRepository<Transaction,Long> {
}
