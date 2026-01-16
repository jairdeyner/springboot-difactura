package com.jair.di.factura.springboot_difactura;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import com.jair.di.factura.springboot_difactura.config.properties.ClientProperties;
import com.jair.di.factura.springboot_difactura.config.properties.InvoiceProperties;

@SpringBootApplication
@EnableConfigurationProperties({ ClientProperties.class, InvoiceProperties.class })
public class SpringbootDifacturaApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootDifacturaApplication.class, args);
	}

}
