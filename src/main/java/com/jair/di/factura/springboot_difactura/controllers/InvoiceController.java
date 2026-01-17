package com.jair.di.factura.springboot_difactura.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jair.di.factura.springboot_difactura.dto.ClientResponse;
import com.jair.di.factura.springboot_difactura.dto.InvoiceResponse;
import com.jair.di.factura.springboot_difactura.models.Invoice;

@RestController
@RequestMapping("/invoices")
public class InvoiceController {

    private final Invoice invoice;

    public InvoiceController(Invoice invoice) {
        this.invoice = invoice;
    }

    @GetMapping("/show")
    public InvoiceResponse show() {
        ClientResponse clientResponse = new ClientResponse(invoice.getClient().getName(),
                invoice.getClient().getLastname());

        InvoiceResponse invoiceResponse = new InvoiceResponse(invoice.getDescription(), clientResponse,
                invoice.getItems(), invoice.getTotalAmount());

        return invoiceResponse;
    }
}
