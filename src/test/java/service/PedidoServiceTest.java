package service;

import org.junit.jupiter.api.Test;
import vallegrande.edu.pe.service.ClienteType;
import vallegrande.edu.pe.service.PedidoService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PedidoServiceTest {

    private final PedidoService service = new PedidoService();

    @Test
    public void testClienteVIP() {
        double total = service.calcularTotal(100, 2, ClienteType.VIP);
        assertEquals(160.0, total);
    }

    @Test
    public void testClienteRegular() {
        double total = service.calcularTotal(100, 2, ClienteType.REGULAR);
        assertEquals(180.0, total);
    }

    @Test
    public void testSinDescuento() {
        double total = service.calcularTotal(100, 2, ClienteType.OTRO);
        assertEquals(200.0, total);
    }

    @Test
    public void testDescuentoAdicionalRegular() {
        double total = service.calcularTotal(100, 6, ClienteType.REGULAR);
        assertEquals(520.0, total); // (600 - 10%) - 20 = 540 - 20 = 520
    }

    @Test
    public void testDescuentoAdicionalVIP() {
        double total = service.calcularTotal(1000, 1, ClienteType.VIP);
        assertEquals(780.0, total); // (1000 - 20%) - 20 = 800 - 20 = 780
    }

    @Test
    public void testSinDescuentoAdicionalLimite() {
        double total = service.calcularTotal(500, 1, ClienteType.OTRO);
        assertEquals(500.0, total); // No supera los 500
    }

    @Test
    public void testDescuentoAdicionalJustoEncima() {
        double total = service.calcularTotal(501, 1, ClienteType.OTRO);
        assertEquals(481.0, total); // 501 - 20 = 481
    }

    @Test
    public void testPrecioNegativo() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.calcularTotal(-100, 1, ClienteType.REGULAR);
        });
    }

    @Test
    public void testCantidadNegativa() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.calcularTotal(100, -5, ClienteType.REGULAR);
        });
    }

    @Test
    public void testClienteTipoNulo() {
        double total = service.calcularTotal(100, 2, null);
        assertEquals(200.0, total); // Debe comportarse como sin descuento de categoría
    }
}