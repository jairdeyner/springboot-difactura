package com.jair.di.factura.springboot_difactura.dto;

import java.util.List;

import com.jair.di.factura.springboot_difactura.models.Item;

public record InvoiceResponse(String description, ClientResponse client, List<Item> items, double totalAmount) {

}
