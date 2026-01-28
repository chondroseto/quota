package com.example.demo.Controller;

import java.security.Timestamp;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Quota;
import com.example.demo.Repository.QuotaRepository;

@RestController
@RequestMapping("/api/quota-admin")
public class QuotaAdminController {
    @Autowired
    private QuotaRepository quotaRepo;

    @PostMapping
    public Quota createQuota(@RequestBody Quota quota) {
        quota.setId(UUID.randomUUID().toString());
        quota.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        return quotaRepo.save(quota);
    }

    @GetMapping
    public List<Quota> getAll() {
        return quotaRepo.findAll();
    }

    @PutMapping("/{id}")
    public Quota updateQuota(@PathVariable String id, @RequestBody Quota quota) {
        quota.setId(id);
        return quotaRepo.save(quota);
    }

    @DeleteMapping("/{id}")
    public void deleteQuota(@PathVariable String id) {
        quotaRepo.deleteById(id);
    }

}
