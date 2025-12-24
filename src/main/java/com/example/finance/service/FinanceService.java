package com.example.finance.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.finance.entity.Expense;
import com.example.finance.entity.Invoice;
import com.example.finance.repository.ExpenseRepository;
import com.example.finance.repository.InvoiceRepository;

@Service
public class FinanceService {

	private final InvoiceRepository invoiceRepo;
	private final ExpenseRepository expenserepo;

	public FinanceService(InvoiceRepository invoiceRepo, ExpenseRepository expenseRepo) {
		this.expenserepo = expenseRepo;
		this.invoiceRepo = invoiceRepo;
	}

	public Invoice addInvoice(Invoice invoice) {
		return invoiceRepo.save(invoice);
	}

	public List<Invoice> getInvoices() {
		return invoiceRepo.findAll();
	}

	public Invoice getInvoiceById(Long id) {
		return invoiceRepo.findById(id).orElse(null);
	}

	public Invoice updateInvoice(Long id, Invoice updated) {
		Invoice inv = invoiceRepo.findById(id).orElse(null);
		if (inv != null) {
			inv.setCustomerName(updated.getCustomerName());
			inv.setAmount(updated.getAmount());
			inv.setDate(updated.getDate());
			return invoiceRepo.save(inv);
		}
		return null;
	}

	public boolean deleteInvoiceById(Long id) {
		if (invoiceRepo.existsById(id)) {
			invoiceRepo.deleteById(id);
			return true;
		}
		return false;

	}

//	====================================================================================

	public Expense addExpense(Expense expense) {
		return expenserepo.save(expense);
	}

	public List<Expense> getAllExpenses() {
		return expenserepo.findAll();
	}

	public Expense getExpenseById(Long id) {
		return expenserepo.findById(id).orElse(null);
	}

	public Expense updateExpense(Long id, Expense updated) {
		Expense exp = expenserepo.findById(id).orElse(null);
		if (exp != null) {
			exp.setDescription(updated.getDescription());
			exp.setAmount(updated.getAmount());
			exp.setExpensedate(updated.getExpensedate());
			return expenserepo.save(exp);
		}
		return null;
	}

	public boolean deleteExpenseById(Long id) {
		if (expenserepo.existsById(id)) {
			expenserepo.deleteById(id);
			return true;
		}
		return false;
	}
}
