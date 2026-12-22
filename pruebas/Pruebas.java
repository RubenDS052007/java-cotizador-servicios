import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Pruebas {
    public static void main(String[] args) throws IOException {
        contiene(cotizar("12000\n3\n10\n"), "Total: 32400.00 COP");
        contiene(cotizar("1,01\n2\n33,33\n"), "Total: 1.35 COP");
        contiene(cotizar("100\n1\n100\n"), "Total: 0.00 COP");
        contiene(cotizar("100\n1.50\n10\n"), "Datos inválidos");
        contiene(cotizar("100\n1\n101\n"), "Datos inválidos");
        contiene(cotizar(""), "Datos inválidos");

        System.out.println("OK: pruebas de Cotizador.");
    }

    private static String cotizar(String s) throws IOException {
        return capturar(out -> Cotizador.ejecutar(new Scanner(s), out));
    }

    private interface Consola { void ejecutar(PrintStream salida) throws IOException; }

    private static String capturar(Consola consola) throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        try (PrintStream salida = new PrintStream(buffer, true, StandardCharsets.UTF_8)) {
            consola.ejecutar(salida);
        }
        return buffer.toString(StandardCharsets.UTF_8);
    }

    private static void contiene(String actual, String esperado) {
        if (!actual.contains(esperado)) {
            throw new AssertionError("Se esperaba: " + esperado + "\nSe obtuvo: " + actual);
        }
    }
}
