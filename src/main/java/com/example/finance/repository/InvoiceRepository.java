package com.example.finance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.finance.entity.Invoice;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {

}
