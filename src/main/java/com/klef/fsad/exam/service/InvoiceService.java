package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Invoice;
import com.klef.fsad.exam.repository.InvoiceRepository;

@Service
public class InvoiceService {

    private final InvoiceRepository invoiceRepository;

    public InvoiceService(InvoiceRepository invoiceRepository) {
        this.invoiceRepository = invoiceRepository;
    }

    public Invoice addInvoice(Invoice invoice) {
        if (invoice.getInvoiceId() == null) {
            throw new IllegalArgumentException("Invoice ID must be provided manually and cannot be null");
        }
        if (invoiceRepository.existsById(invoice.getInvoiceId())) {
            throw new IllegalArgumentException("Invoice ID already exists");
        }
        return invoiceRepository.save(invoice);
    }

    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    public Invoice getInvoiceById(Long invoiceId) {
        return invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new IllegalArgumentException("Invoice not found with ID: " + invoiceId));
    }
}
