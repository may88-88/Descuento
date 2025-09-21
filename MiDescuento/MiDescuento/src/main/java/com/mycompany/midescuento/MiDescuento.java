
package com.mycompany.midescuento;
import java.util.Scanner; 
public class MiDescuento {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double valorCompra;
        double porcentaje;
        double descuento;

        for (int i = 0; i < 2; i++) {
            System.out.println("Ingrese el valor de la compra:");
            valorCompra = entrada.nextDouble();

            System.out.println("Ingrese el porcentaje de descuento:");
            porcentaje = entrada.nextDouble();

            descuento = calcular_descuento(valorCompra, porcentaje);

            System.out.println("El descuento de la compra es: " + descuento);
            System.out.println("El total a pagar es: " + (valorCompra - descuento));
        }
    }

    static public double calcular_descuento(double valorCompra, double porcentajeDescuento) {
        double valorDescuento = (valorCompra * porcentajeDescuento / 100);
        return valorDescuento;
    }
}

