package com.example.onlinecourses.repository;

import com.example.onlinecourses.model.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CertificateRepository extends JpaRepository<Certificate, Long> {
}
