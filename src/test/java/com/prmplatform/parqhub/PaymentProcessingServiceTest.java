package com.prmplatform.parqhub;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import com.prmplatform.parqhub.model.Booking;
import com.prmplatform.parqhub.model.Payment;
import com.prmplatform.parqhub.service.PaymentProcessingService;

class PaymentProcessingServiceTest {

    private final PaymentProcessingService paymentService = new PaymentProcessingService();

    @Test
    void deveProcessarPagamentoComCartao() {
        Booking booking = new Booking();
        BigDecimal valor = new BigDecimal("50.00");

        Payment pagamento = paymentService.processPayment(booking, valor, "card");

        assertNotNull(pagamento);
        assertEquals(valor, pagamento.getAmount());
    }

    @Test
    void deveProcessarPagamentoEmDinheiro() {
        Booking booking = new Booking();
        BigDecimal valor = new BigDecimal("30.00");

        Payment pagamento = paymentService.processPayment(booking, valor, "cash");

        assertNotNull(pagamento);
        assertEquals(valor, pagamento.getAmount());
    }

    @Test
    void deveProcessarPagamentoNaChegada() {
        Booking booking = new Booking();
        BigDecimal valor = new BigDecimal("25.00");

        Payment pagamento = paymentService.processPayment(booking, valor, "arrival");

        assertNotNull(pagamento);
        assertEquals(valor, pagamento.getAmount());
    }

    @Test
    void deveLancarExcecaoParaMetodoPagamentoInvalido() {
        Booking booking = new Booking();
        BigDecimal valor = new BigDecimal("40.00");

        assertThrows(IllegalArgumentException.class, () -> {
            paymentService.processPayment(booking, valor, "pix_invalido");
        });
    }
}