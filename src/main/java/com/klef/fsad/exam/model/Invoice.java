package com.klef.fsad.exam.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
@Table(name = "invoice")
public class Invoice {

    @Id
    @Column(name = "invoice_id", nullable = false)
    @NotNull(message = "Invoice ID must be provided manually and cannot be null")
    private Long invoiceId;

    @Column(nullable = false)
    @NotBlank(message = "Name is required")
    private String name;

    @Column(name = "invoice_date", nullable = false)
    @NotNull(message = "Date is required")
    private LocalDate date;

    @Column(nullable = false)
    @NotBlank(message = "Status is required")
    private String status;

    @PositiveOrZero(message = "Amount cannot be negative")
    private double amount;

    private String description;

    public Invoice() {
    }

    public Invoice(Long invoiceId, String name, LocalDate date, String status, double amount, String description) {
        this.invoiceId = invoiceId;
        this.name = name;
        this.date = date;
        this.status = status;
        this.amount = amount;
        this.description = description;
    }

    public Long getInvoiceId() {
        return invoiceId;
    }

    public void setInvoiceId(Long invoiceId) {
        this.invoiceId = invoiceId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
