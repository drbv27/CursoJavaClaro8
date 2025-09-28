package ejerciciosClase;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

public class DemoNumeros {
    public static void main(String[] args) {
        double numeroGrande = 1234567.89123;
        System.out.println("Número original: " + numeroGrande);

        // DecimalFormat para patrones personalizados (separador de miles, 2 decimales)
        DecimalFormat formatoMiles = new DecimalFormat("#,###.00");
        System.out.println("Número grande formateado: " + formatoMiles.format(numeroGrande));

        // NumberFormat para formato de moneda local
        // Usamos Locale para especificar el país (y por tanto la moneda)
        NumberFormat formatoMonedaCR = NumberFormat.getCurrencyInstance(new Locale("es", "CR"));
        System.out.println("Formato de moneda Costa Rica: " + formatoMonedaCR.format(numeroGrande));

        NumberFormat formatoMonedaUS = NumberFormat.getCurrencyInstance(Locale.US);
        System.out.println("Formato de moneda USA: " + formatoMonedaUS.format(numeroGrande));
    }
}