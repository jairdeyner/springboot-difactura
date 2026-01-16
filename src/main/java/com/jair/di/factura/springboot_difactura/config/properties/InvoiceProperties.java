package com.jair.di.factura.springboot_difactura.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "invoice")
public class InvoiceProperties {
    private final String description;

    public InvoiceProperties(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

}
