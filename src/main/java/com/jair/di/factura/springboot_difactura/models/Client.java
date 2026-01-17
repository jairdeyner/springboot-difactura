package com.jair.di.factura.springboot_difactura.models;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.jair.di.factura.springboot_difactura.config.properties.ClientProperties;

@Component
@RequestScope
@JsonIgnoreProperties({ "advisors" })
public class Client {
    private final String name;
    private final String lastname;
    private final ClientProperties clientProperties;

    public Client(ClientProperties clientProperties) {
        this.clientProperties = clientProperties;
        this.name = this.clientProperties.getName();
        this.lastname = this.clientProperties.getLastname();
    }

    public String getName() {
        return name;
    }

    public String getLastname() {
        return lastname;
    }

}
