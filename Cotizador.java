import java.io.PrintStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

/** Cotiza un servicio aplicando un descuento sobre el subtotal. */
public class Cotizador {
    public static void main(String[] args) {
        ejecutar(new Scanner(System.in), System.out);
    }

    static void ejecutar(Scanner entrada, PrintStream salida) {
        salida.println("Cotizador de servicios (COP)");
        try {
            BigDecimal precio = leer(entrada, salida, "Precio por unidad:");
            BigDecimal cantidad = leer(entrada, salida, "Cantidad de unidades (entero):");
            BigDecimal descuento = leer(entrada, salida, "Descuento (%) entre 0 y 100:");
            if (precio.signum() < 0 || cantidad.stripTrailingZeros().scale() > 0
                    || cantidad.signum() <= 0 || descuento.signum() < 0
                    || descuento.compareTo(BigDecimal.valueOf(100)) > 0) {
                throw new IllegalArgumentException();
            }
            BigDecimal subtotal = precio.multiply(cantidad).setScale(2, RoundingMode.HALF_UP);
            BigDecimal ahorro = subtotal.multiply(descuento).movePointLeft(2)
                    .setScale(2, RoundingMode.HALF_UP);
            salida.println("Subtotal: " + subtotal.toPlainString() + " COP");
            salida.println("Descuento: " + ahorro.toPlainString() + " COP");
            salida.println("Total: " + subtotal.subtract(ahorro).toPlainString() + " COP");
        } catch (IllegalArgumentException e) {
            salida.println("Datos inválidos. Usa números sin separador de miles.");
        }
    }

    private static BigDecimal leer(Scanner entrada, PrintStream salida, String mensaje) {
        salida.println(mensaje);
        if (!entrada.hasNextLine()) {
            throw new IllegalArgumentException();
        }
        String texto = entrada.nextLine().trim();
        if (!texto.matches("[0-9]{1,12}([.,][0-9]{1,2})?")) {
            throw new IllegalArgumentException();
        }
        return new BigDecimal(texto.replace(',', '.'));
    }
}
