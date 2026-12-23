package sn.smartmobility.billingservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.smartmobility.billingservice.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
