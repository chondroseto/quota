package com.example.demo.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.Entity.Quota;
import com.example.demo.Entity.QuotaTransaction;

public interface QuotaRepository extends JpaRepository<Quota, String> {}

public interface QuotaTransactionRepository extends JpaRepository<QuotaTransaction, String> {
    @Query("SELECT COUNT(t) FROM QuotaTransaction t WHERE t.quota.id = :quotaId AND t.status = 'RESERVED'")
    int countReserved(@Param("quotaId") String quotaId);

    @Query("SELECT COUNT(t) FROM QuotaTransaction t WHERE t.quota.id = :quotaId AND t.status = 'CONSUMED'")
    int countConsumed(@Param("quotaId") String quotaId);
}

