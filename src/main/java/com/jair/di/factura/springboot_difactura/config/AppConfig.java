package com.jair.di.factura.springboot_difactura.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.PropertySources;

import com.jair.di.factura.springboot_difactura.models.Item;
import com.jair.di.factura.springboot_difactura.models.Product;

@Configuration
@PropertySources({ @PropertySource("classpath:data.properties") })
public class AppConfig {

    @Bean
    @Primary
    List<Item> itemsInvoice() {
        return List.of(new Item(new Product("Product 1", 10.0), 2), new Item(new Product("Product 2", 20.0), 3));
    };

    @Bean
    List<Item> itemsInvoiceOffice() {
        return List.of(new Item(new Product("Monitor Asus", 100.0), 2),
                new Item(new Product("Teclado Logitech", 20.0), 3),
                new Item(new Product("Mouse Logitech", 10.0), 1));
    };
}
