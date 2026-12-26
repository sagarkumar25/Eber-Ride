package com.EberRide.EberRide.Backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.EberRide.EberRide.Backend.Model.Transaction;
import com.EberRide.EberRide.Backend.Model.TransactionType;
import com.EberRide.EberRide.Backend.Model.User;

import java.util.List;
import java.util.UUID;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, UUID> {

    List<Transaction> findByRiderOrDriverOrderByCreatedAtDesc(User rider, User driver);

    @Query("SELECT COALESCE(SUM(t.amount), 0.0) FROM Transaction t WHERE t.driver = :driver AND t.type = :type AND t.status = 'COMPLETED'")
    Double sumCompletedTransactionsByDriverAndType(User driver, TransactionType type);
}
