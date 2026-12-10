/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.text.DecimalFormat;

public class NumeroALetras {

    private static final String[] UNIDADES = {
            "", "UNO", "DOS", "TRES", "CUATRO", "CINCO", "SEIS", "SIETE", "OCHO", "NUEVE"
    };

    private static final String[] DECENAS = {
            "", "DIEZ", "VEINTE", "TREINTA", "CUARENTA", "CINCUENTA", "SESENTA", "SETENTA", "OCHENTA", "NOVENTA"
    };

    private static final String[] CENTENAS = {
            "", "CIEN", "DOSCIENTOS", "TRESCIENTOS", "CUATROCIENTOS", "QUINIENTOS",
            "SEISCIENTOS", "SETECIENTOS", "OCHOCIENTOS", "NOVECIENTOS"
    };

    private static final String[] DIEZ_Y_ALGO = {
            "ONCE", "DOCE", "TRECE", "CATORCE", "QUINCE", "DIECISÉIS", "DIECISIETE", "DIECIOCHO", "DIECINUEVE"
    };

    public static String convertir(int numero) {
        if (numero == 0) {
            return "CERO";
        }

        if (numero > 999999) {
            return convertir(numero / 1000000) + " MILLONES " + convertir(numero % 1000000);
        }

        if (numero > 999) {
            return convertir(numero / 1000) + " MIL " + convertir(numero % 1000);
        }

        if (numero > 99) {
            if (numero == 100) return "CIEN";
            return CENTENAS[numero / 100] + " " + convertir(numero % 100);
        }

        if (numero > 10 && numero < 20) {
            return DIEZ_Y_ALGO[numero - 11];
        }

        if (numero >= 10) {
            return DECENAS[numero / 10] + (numero % 10 > 0 ? " Y " + UNIDADES[numero % 10] : "");
        }

        return UNIDADES[numero];
    }

    public static String convertirCantidadALetras(double cantidad) {
        DecimalFormat df = new DecimalFormat("0.00");
        String[] partes = df.format(cantidad).split("\\.");
        int enteros = Integer.parseInt(partes[0]);
        int decimales = Integer.parseInt(partes[1]);

        return convertir(enteros) + " PESOS " + decimales + "/100 M.N";
    }
}

