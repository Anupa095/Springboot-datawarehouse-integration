package com.example.dmdw.config;

import com.example.dmdw.model.Customer;
import com.example.dmdw.model.Location;
import com.example.dmdw.model.Product;
import com.example.dmdw.model.Sale;
import com.example.dmdw.repository.CustomerRepository;
import com.example.dmdw.repository.LocationRepository;
import com.example.dmdw.repository.ProductRepository;
import com.example.dmdw.repository.SaleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(
            CustomerRepository customerRepository,
            ProductRepository productRepository,
            LocationRepository locationRepository,
            SaleRepository saleRepository
    ) {
        return args -> {
            if (saleRepository.count() > 0) {
                return;
            }

            Customer c1 = new Customer();
            c1.setFirstName("Alice");
            c1.setLastName("Perera");
            c1.setEmail("alice@example.com");

            Customer c2 = new Customer();
            c2.setFirstName("Nimal");
            c2.setLastName("Fernando");
            c2.setEmail("nimal@example.com");

            customerRepository.saveAll(List.of(c1, c2));

            Product p1 = new Product();
            p1.setProductName("Laptop Pro 14");
            p1.setSku("LAP-14-PRO");
            p1.setCategory("Electronics");
            p1.setUnitPrice(new BigDecimal("1250.00"));

            Product p2 = new Product();
            p2.setProductName("Wireless Mouse");
            p2.setSku("MOU-WIR-01");
            p2.setCategory("Accessories");
            p2.setUnitPrice(new BigDecimal("25.00"));

            productRepository.saveAll(List.of(p1, p2));

            Location l1 = new Location();
            l1.setLocationName("Colombo Main Branch");
            l1.setCity("Colombo");
            l1.setCountry("Sri Lanka");

            Location l2 = new Location();
            l2.setLocationName("Kandy Branch");
            l2.setCity("Kandy");
            l2.setCountry("Sri Lanka");

            locationRepository.saveAll(List.of(l1, l2));

            saleRepository.saveAll(List.of(
                    createSale(c1, p1, l1, 2, "2026-03-01T10:15:00"),
                    createSale(c2, p1, l1, 1, "2026-03-01T14:20:00"),
                    createSale(c1, p1, l2, 3, "2026-03-02T09:00:00"),
                    createSale(c2, p1, l1, 4, "2026-03-03T11:30:00"),
                    createSale(c1, p2, l2, 5, "2026-03-03T16:45:00")
            ));
        };
    }

    private Sale createSale(Customer customer, Product product, Location location, int qty, String dateTime) {
        Sale sale = new Sale();
        sale.setCustomer(customer);
        sale.setProduct(product);
        sale.setLocation(location);
        sale.setQuantity(qty);
        sale.setSaleDatetime(LocalDateTime.parse(dateTime));
        sale.setUnitPriceAtSale(product.getUnitPrice());
        sale.setDiscountAmount(BigDecimal.ZERO);
        sale.setTaxAmount(BigDecimal.ZERO);
        return sale;
    }
}
