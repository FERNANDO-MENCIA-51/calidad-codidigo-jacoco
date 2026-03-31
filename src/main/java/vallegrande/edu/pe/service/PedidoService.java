package vallegrande.edu.pe.service;

public class PedidoService {

    private static final double DESCUENTO_VIP = 0.20;
    private static final double DESCUENTO_REGULAR = 0.10;
    private static final double UMBRAL_DESCUENTO_ADICIONAL = 500.0;
    private static final double VALOR_DESCUENTO_ADICIONAL = 20.0;

    public double calcularTotal(double precio, int cantidad, ClienteType tipoCliente) {
        validarEntrada(precio, cantidad);
        
        double subtotal = precio * cantidad;
        double totalConDescuentoCategoria = aplicarDescuentoPorCategoria(subtotal, tipoCliente);
        
        return aplicarDescuentoAdicional(totalConDescuentoCategoria);
    }

    private void validarEntrada(double precio, int cantidad) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
    }

    private double aplicarDescuentoPorCategoria(double subtotal, ClienteType tipoCliente) {
        if (tipoCliente == null) {
            return subtotal;
        }
        
        return switch (tipoCliente) {
            case VIP -> subtotal * (1 - DESCUENTO_VIP);
            case REGULAR -> subtotal * (1 - DESCUENTO_REGULAR);
            default -> subtotal;
        };
    }

    private double aplicarDescuentoAdicional(double total) {
        if (total > UMBRAL_DESCUENTO_ADICIONAL) {
            return total - VALOR_DESCUENTO_ADICIONAL;
        }
        return total;
    }
}