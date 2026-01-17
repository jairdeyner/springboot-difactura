package com.jair.di.factura.springboot_difactura.models;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.jair.di.factura.springboot_difactura.config.properties.InvoiceProperties;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
@RequestScope
@JsonIgnoreProperties({ "advisors" })
public class Invoice {
    private String description;
    private final Client client;
    private final List<Item> items;
    private final InvoiceProperties invoiceProperties;

    public Invoice(Client client, InvoiceProperties invoiceProperties,
            @Qualifier("itemsInvoiceOffice") List<Item> items) {
        this.client = client;
        this.invoiceProperties = invoiceProperties;
        this.items = items;
    }

    @PostConstruct
    public void init() {
        System.out.println("Inicializando factura...");
        this.description = this.invoiceProperties.getDescription();
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Destruyendo factura...");
    }

    public String getDescription() {
        return description;
    }

    public Client getClient() {
        return client;
    }

    public List<Item> getItems() {
        return items;
    }

    public double getTotalAmount() {
        return this.items.stream().mapToDouble(Item::getAmount).sum();
    }
}
