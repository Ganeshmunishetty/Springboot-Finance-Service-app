package com.example.finance.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.finance.entity.Expense;
import com.example.finance.entity.Invoice;
import com.example.finance.service.FinanceService;
@RestController
@RequestMapping("/api/v1/finance")
public class FinanceController {

    private final FinanceService service;

    public FinanceController(FinanceService service) {
        this.service = service;
    }

    // Invoices
    @PostMapping("/invoices")
    public Invoice addInvoice(@RequestBody Invoice invoice) {
        return service.addInvoice(invoice);
    }

    @GetMapping("/invoices")
    public List<Invoice> getInvoices() {
        return service.getInvoices();
    }

    @GetMapping("/invoices/{id}")
    public Invoice getInvoice(@PathVariable Long id) {
        return service.getInvoiceById(id);
    }

    @PutMapping("/invoices/{id}")
    public Invoice updateInvoice(@PathVariable Long id, @RequestBody Invoice invoice) {
        return service.updateInvoice(id, invoice);
    }

    @DeleteMapping("/invoices/{id}")
    public String deleteInvoice(@PathVariable Long id) {
        return service.deleteInvoiceById(id) ? "Invoice deleted successfully" : "Invoice not found";
    }

    // Expenses
    @PostMapping("/expenses")
    public Expense addExpense(@RequestBody Expense expense) {
        return service.addExpense(expense);
    }

    @GetMapping("/expenses")
    public List<Expense> getExpenses() {
        return service.getAllExpenses();
    }

    @GetMapping("/expenses/{id}")
    public Expense getExpense(@PathVariable Long id) {
        return service.getExpenseById(id);
    }

    @PutMapping("/expenses/{id}")
    public Expense updateExpense(@PathVariable Long id, @RequestBody Expense expense) {
        return service.updateExpense(id, expense);
    }

    @DeleteMapping("/expenses/{id}")
    public String deleteExpense(@PathVariable Long id) {
        return service.deleteExpenseById(id) ? "Expense deleted successfully" : "Expense not found";
    }
}
