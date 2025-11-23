package br.com.infnet.ex03;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class OrderServiceTest {
    @Mock
    PaymentProcessor processor;

    @InjectMocks
    OrderService service;

    @Test
    void shoudAcceptPayment() {
        when(processor.processPayment(anyDouble())).thenReturn(true);

        assertTrue(service.processOrder(40.0));
    }

    @Test
    void shoudNotAcceptPayment() {
        when(processor.processPayment(anyDouble())).thenReturn(false);

        assertFalse(service.processOrder(40.0));
    }
}
