package com.bankmanagement.repository;

import com.bankmanagement.entity.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransferRepository extends JpaRepository<Transfer, Long> {
    List<Transfer> findByAccountIdOrderByCreatedOnDesc(Long accountId);
    
    @Query("SELECT t FROM Transfer t WHERE t.accountId = :accountId OR t.beneficiaryAccountId = :accountId ORDER BY t.createdOn DESC")
    List<Transfer> findAllTransfersByAccountId(@Param("accountId") Long accountId);
}
