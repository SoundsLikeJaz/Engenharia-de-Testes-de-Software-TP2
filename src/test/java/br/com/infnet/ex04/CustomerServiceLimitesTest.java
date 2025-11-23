package br.com.infnet.ex04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CustomerServiceLimitesTest {
    private final CustomerService service = new CustomerService();

    @Test
    void idadeMinimaValida() {
        Customer customer = new Customer(1, "Ana", "ana@test.com", 18, true);

        assertTrue(service.registerCustomer(customer));
    }

    @Test
    void idadeMenorQuePermitida() {
        Customer customer = new Customer(1, "Ana", "ana@test.com", 17, true);

        assertFalse(service.registerCustomer(customer));
    }

    @Test
    void idadeMaximaValida() {
        Customer customer = new Customer(1, "Ana", "ana@test.com", 99, true);

        assertTrue(service.registerCustomer(customer));
    }

    @Test
    void idadeMaiorQuePermitida() {
        Customer c = new Customer(1, "Ana", "ana@test.com", 100, true);

        assertFalse(service.registerCustomer(c));
    }

    @Test
    void cadastroCompletoValido() {
        Customer c = new Customer(
                10,
                "Carlos",
                "carlos@example.com",
                25,
                true
        );

        assertTrue(service.registerCustomer(c));
    }
}
