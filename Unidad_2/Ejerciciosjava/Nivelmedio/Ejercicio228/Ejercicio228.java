/*/Sistema para administrar existencias de diferentes productos
Programa controlar las cantidades disponibles y cálculo de promedios parciales
Sistema deberá solicitar cantidad de productos y registrar grupos de 30 registros 
Para cada registro deberá capturar un valor correspondiente a stock
Validar que los datos ingresados se encuentren entre 0 y 1000
Registro inválido deberá mostrar un mensaje y solicitar nuevamente la información
Informe total procesado, cantidad de registros válidos, cantidad de registros rechazados, 
promedio, mayor valor, menor valor y clasificación final*/
package Ejercicios.Medios;

import java.util.Scanner;

public class Ejercicio228 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int productos, stock, validos, rechazados, mayor, menor, lop = 0;
        float suma, sumaP, promedio;
        do {
            rechazados = 0;
            validos = 0;
            suma = 0;
            mayor = 0;
            menor = 1000;
            System.out.println("Ingrese la cantidad de productos:");
            productos = sc.nextInt();
            while (productos < 1) {
                System.out.println("Debe ser mayor a 0, ingrese de nuevo:");
                productos = sc.nextInt();
            }
            for (int i = 1; i <= productos; i++) {
                sumaP = 0;
                for (int n = 1; n <= 30; n++) {
                    System.out.println("Producto " + i + ", registro " + n + " unidades:");
                    stock = sc.nextInt();
                    while (stock < 0 || stock > 1000) {
                        rechazados++;
                        System.out.println("El dato debe estar entre 0 y 1000");
                        stock = sc.nextInt();
                    }
                    validos++;
                    suma += stock;
                    sumaP += stock;
                    if (stock > mayor)
                        mayor = stock;
                    if (stock < menor)
                        menor = stock;
                    if (stock == 0)
                        System.out.println("No hay stock");
                    else if (stock <= 100)
                        System.out.println("Stock bajo");
                    else if (stock <= 500)
                        System.out.println("Stock medio");
                    else {
                        System.out.println("Stock alto");
                        if (stock > 900)
                            System.out.println("Stock muy alto");
                    }
                }
                System.out.println("Producto " + i + " - promedio parcial: " + sumaP / 30 + " unidades");
            }
            promedio = suma / validos;
            if (promedio <= 100)
                System.out.println("Clasificacion final: Bajo");
            else if (promedio <= 500)
                System.out.println("Clasificacion final: Medio");
            else
                System.out.println("Clasificacion final: Alto");
            System.out.println("Total procesado: " + (validos + rechazados));
            System.out.println("Validos: " + validos);
            System.out.println("Rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio + " unidades");
            System.out.println("Mayor: " + mayor + " unidades");
            System.out.println("Menor: " + menor + " unidades");
            System.out.println("Ingrese 0 para continuar o otro numero para salir");
            lop = sc.nextInt();
        } while (lop == 0);
        sc.close();
    }
}
