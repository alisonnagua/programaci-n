/*sistema para administrar unidades fabricadas, pertenecientes a diferentes operarios
programa debe supervisar la producción y cálculo de promedios parciales
sistema deberá solicitar la cantidad de operarios y grupos de 30 registros
El algoritmo debe validar que los datos ingresados se encuentren entre 10 y 2000
Registro inválido, deberá mostrar un mensaje y solicitar nuevamente la información.
Informe que incluya el total procesado, registros válidos, registros rechazados,
promedio, mayor valor, menor valor y clasificación final.*/
package Ejercicios.Medios;

import java.util.Scanner;

public class Ejercicio230 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int operarios, produccion, validos, rechazados, mayor, menor, lop = 0;
        float suma, sumaO, promedio;
        do {
            rechazados = 0;
            validos = 0;
            suma = 0;
            mayor = 10;
            menor = 2000;
            System.out.println("Ingrese la cantidad de operarios:");
            operarios = sc.nextInt();
            while (operarios < 1) {
                System.out.println("Debe ser mayor a 0, ingrese de nuevo:");
                operarios = sc.nextInt();
            }
            for (int i = 1; i <= operarios; i++) {
                sumaO = 0;
                for (int n = 1; n <= 30; n++) {
                    System.out.println("Operario " + i + ", registro " + n);
                    produccion = sc.nextInt();
                    while (produccion < 10 || produccion > 2000) {
                        rechazados++;
                        System.out.println("El dato debe estar entre 10 y 2000");
                        produccion = sc.nextInt();
                    }
                    validos++;
                    suma += produccion;
                    sumaO += produccion;
                    if (produccion > mayor)
                        mayor = produccion;
                    if (produccion < menor)
                        menor = produccion;
                    if (produccion < 500)
                        System.out.println("Produccion baja");
                    else if (produccion < 1000)
                        System.out.println("Produccion media");
                    else {
                        System.out.println("Produccion alta");
                        if (produccion > 1500)
                            System.out.println("Produccion muy alta");
                    }
                }
                System.out.println("Operario " + i + " - promedio parcial: " + sumaO / 30 + " unidades");
            }
            promedio = suma / validos;
            if (promedio < 200)
                System.out.println("Clasificacion final: Bajo");
            else if (promedio < 1000)
                System.out.println("Clasificacion final: Medio");
            else
                System.out.println("Clasificacion final: Alto");
            System.out.println("Total procesado: " + (validos + rechazados));
            System.out.println("Validos: " + validos);
            System.out.println("Rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio + " unidades");
            System.out.println("Mayor: " + mayor);
            System.out.println("Menor: " + menor);
            System.out.println("Ingrese 0 para continuar o otro numero para salir");
            lop = sc.nextInt();
        } while (lop == 0);
        sc.close();
    }
}