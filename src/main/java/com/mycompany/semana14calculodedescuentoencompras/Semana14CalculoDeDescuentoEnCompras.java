/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semana14calculodedescuentoencompras;

/**
 *
 * @author USER
 */
import java.util.Scanner;

public class Semana14CalculoDeDescuentoEnCompras {

    // Función que recibe monto y porcentaje
    public static double calcular_descuento(double montoTotal, double porcentaje) {
        double descuento = montoTotal * (porcentaje / 100);
        return descuento;
    }

    // Sobrecarga de la función con valor predeterminado (10%)
    public static double calcular_descuento(double montoTotal) {
        return calcular_descuento(montoTotal, 10.0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //  solo monto (usa 10% por defecto)
        System.out.print("Ingrese el monto total de la primera compra: ");
        double monto1 = sc.nextDouble();
        double descuento1 = calcular_descuento(monto1);
        double montoFinal1 = monto1 - descuento1;

        System.out.println("\n----- PRIMERA COMPRA -----");
        System.out.println("Monto total: $" + monto1);
        System.out.println("Descuento (10% por defecto): $" + descuento1);
        System.out.println("Monto final a pagar: $" + montoFinal1);

        //  monto + porcentaje
        System.out.print("\nIngrese el monto total de la segunda compra: ");
        double monto2 = sc.nextDouble();
        System.out.print("Ingrese el porcentaje de descuento: ");
        double porcentaje = sc.nextDouble();

        double descuento2 = calcular_descuento(monto2, porcentaje);
        double montoFinal2 = monto2 - descuento2;

        System.out.println("\n----- SEGUNDA COMPRA -----");
        System.out.println("Monto total: $" + monto2);
        System.out.println("Descuento (" + porcentaje + "%): $" + descuento2);
        System.out.println("Monto final a pagar: $" + montoFinal2);

        sc.close();
    }
}
