package com.example.demo.Service;

import java.security.Timestamp;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Quota;
import com.example.demo.Entity.QuotaTransaction;
import com.example.demo.Repository.QuotaRepository;
import com.example.demo.Repository.QuotaTransactionRepository;

@Service
public class QuotaService {
    @Autowired
    private QuotaRepository quotaRepo;

    @Autowired
    private QuotaTransactionRepository quotaTransactionRepo;

    @CacheEvict(value = "quotaCache", key = "#quotaId") // invalidate cache
    public QuotaTransaction reserveQuota(String quotaId, String takenBy) {
        Quota quota = quotaRepo.findById(quotaId)
                .orElseThrow(() -> new RuntimeException("Quota not found"));

        int used = quotaTransactionRepo.countByStatus(quotaId, QuotaTransaction.Status.RESERVED)
                + quotaTransactionRepo.countByStatus(quotaId, QuotaTransaction.Status.CONSUMED);

        if (used >= quota.getLimit()) {
            throw new RuntimeException("Quota limit reached");
        }

        QuotaTransaction tx = new QuotaTransaction();
        tx.setId(UUID.randomUUID().toString());
        tx.setQuota(quota);
        tx.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        tx.setStatus(QuotaTransaction.Status.RESERVED);
        tx.setTakenBy(takenBy);

        return quotaTransactionRepo.save(tx);
    }

    // Get available quota (cached)
    @Cacheable(value = "quotaCache", key = "#quotaId")
    public int getAvailableQuota(String quotaId) {
        Quota quota = quotaRepo.findById(quotaId)
                .orElseThrow(() -> new RuntimeException("Quota not found"));

        int used = quotaTransactionRepo.countByStatus(quotaId, QuotaTransaction.Status.RESERVED)
                + quotaTransactionRepo.countByStatus(quotaId, QuotaTransaction.Status.CONSUMED);

        return quota.getLimit() - used;
    }


}
