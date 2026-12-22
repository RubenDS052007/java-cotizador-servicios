# Cotizador de servicios · Súper fácil

Calcula el precio total de un servicio en COP a partir del precio unitario, la cantidad y el descuento. Acepta coma o punto como separador decimal. Usa `BigDecimal` y redondea el dinero a dos decimales.

**Ejecutar desde la raíz:** `java Cotizador.java`

**Demo:** escribe `12000`, `3` y `10`, uno por línea. El programa muestra un subtotal de 36000.00 COP, un descuento de 3600.00 COP y un total de 32400.00 COP.

No calcula IVA ni genera facturas.

Proyecto de aprendizaje con asistencia de IA y datos ficticios. Requiere JDK 21 o posterior y no usa dependencias externas.

## Pruebas

```text
javac -encoding UTF-8 -d out Cotizador.java pruebas/Pruebas.java
java -cp out Pruebas
```
