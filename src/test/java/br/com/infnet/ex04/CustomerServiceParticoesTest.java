package br.com.infnet.ex04;

import net.jqwik.api.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CustomerServiceParticoesTest {
    private final CustomerService service = new CustomerService();

    // ----------------------------
    // PARTIÇÃO DE E-MAIL
    // ----------------------------

    @Test
    void emailValidoDeveCadastrar() {
        Customer customer = new Customer(1, "Ana", "ana@example.com", 30, true);

        assertTrue(service.registerCustomer(customer));
    }

    @Test
    void emailSemArrobaNaoDeveCadastrar() {
        Customer customer = new Customer(1, "Ana", "anaexample.com", 30, true);

        assertFalse(service.registerCustomer(customer));
    }

    @Test
    void emailSemDominioNaoDeveCadastrar() {
        Customer customer = new Customer(1, "Ana", "ana@", 30, true);

        assertFalse(service.registerCustomer(customer));
    }

    @Property
    boolean emailsValidosDevemCadastrar(
            @ForAll("validEmails") String email
    ) {
        Customer customer = new Customer(5, "User", email, 30, true);
        return service.registerCustomer(customer);
    }

    @Provide
    Arbitrary<String> validEmails() {
        return Arbitraries.strings().withCharRange('a', 'z').ofMinLength(3).ofMaxLength(8)
                .map(local -> local + "@test.com");
    }

    // ----------------------------
    // PARTIÇÃO DE IDADE
    // ----------------------------

    @Property
    boolean idadesValidasDevemCadastrar(
            @ForAll("idadesValidas") int idade
    ) {
        Customer customer = new Customer(5, "User", "user@email.com", idade, true);
        return service.registerCustomer(customer);
    }

    @Property
    boolean idadesInvalidasDevemCadastrar(
            @ForAll("idadesInalidas") int idade
    ) {
        Customer customer = new Customer(5, "User", "user@email.com", idade, true);
        return !service.registerCustomer(customer);
    }

    @Provide
    Arbitrary<Integer> idadesValidas() {
        return Arbitraries.integers().between(18, 99);
    }

    @Provide
    Arbitrary<Integer> idadesInalidas() {
        Arbitrary<Integer> idadesMenores = Arbitraries.integers().between(-100, 17);
        Arbitrary<Integer> idadesMaiores = Arbitraries.integers().between(100, 500);

        return Arbitraries.oneOf(idadesMenores, idadesMaiores);
    }

    // ----------------------------
    // PARTIÇÃO ATIVO / INATIVO: UPDATE
    // ----------------------------

    @Test
    void clienteAtivoPodeSerAtualizado() {
        Customer customer = new Customer(1, "Ana", "ana@test.com", 26, true);

        boolean result = service.updateCustomer(customer, "Ana Nova", "novo@test.com", 28);

        assertTrue(result);
        assertEquals("Ana Nova", customer.getName());
        assertEquals("novo@test.com", customer.getEmail());
        assertEquals(28, customer.getAge());
    }

    @Test
    void clienteInativoNaoPodeSerAtualizado() {
        Customer customer = new Customer(1, "Ana", "ana@test.com", 26, false);

        boolean result = service.updateCustomer(customer, "Nova", "novo@test.com", 28);

        assertFalse(result);
    }

    // ----------------------------
    // PARTIÇÃO ATIVO / INATIVO: DELETE
    // ----------------------------

    @Test
    void clienteAtivoPodeSerExcluido() {
        Customer customer = new Customer(1, "Ana", "ana@test.com", 26, true);

        assertTrue(service.deleteCustomer(customer));
    }

    @Test
    void clienteInativoNaoPodeSerExcluido() {
        Customer customer = new Customer(1, "Ana", "ana@test.com", 26, false);

        assertFalse(service.deleteCustomer(customer));
    }
}
