/*Sistema para administrar viajes, pertenecientes a diferentes conductores
Programa debe evaluar las operaciones de transporte y cálculo de promedios parciales
Solicitar la cantidad de conductores que se van a procesar y registrar grupos de 30
Algoritmo debe validar que los datos ingresados se encuentren entre 1 y 500
Informe del total procesado, registros válidos, registros rechazados, promedio, mayor 
valor, menor valor y clasificación final*/
package Ejercicios.Medios;

import java.util.Scanner;

public class Ejercicio231 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int conductores, validos, rechazados, lop = 0;
        float distancia, suma, sumaC, mayor, menor, promedio;
        do {
            rechazados = 0;
            validos = 0;
            suma = 0;
            mayor = 1;
            menor = 500;
            System.out.println("Ingrese la cantidad de conductores:");
            conductores = sc.nextInt();
            while (conductores < 1) {
                System.out.println("Debe ser mayor a 0, ingrese de nuevo:");
                conductores = sc.nextInt();
            }
            for (int i = 1; i <= conductores; i++) {
                sumaC = 0;
                for (int n = 1; n <= 30; n++) {
                    System.out.println("Conductor " + i + ", registro " + n + " (km):");
                    distancia = sc.nextFloat();
                    while (distancia < 1 || distancia > 500) {
                        rechazados++;
                        System.out.println("El dato debe estar entre 1 y 500");
                        distancia = sc.nextFloat();
                    }
                    validos++;
                    suma += distancia;
                    sumaC += distancia;
                    if (distancia > mayor)
                        mayor = distancia;
                    if (distancia < menor)
                        menor = distancia;
                    if (distancia <= 50)
                        System.out.println("Viaje corto");
                    else if (distancia <= 200)
                        System.out.println("Viaje medio");
                    else {
                        System.out.println("Viaje largo");
                        if (distancia > 450)
                            System.out.println("Viaje demasiado largo");
                    }
                }
                System.out.println("Conductor " + i + " - promedio parcial: " + sumaC / 30 + " km");
            }
            promedio = suma / validos;
            //Salida
            if (promedio <= 50)
                System.out.println("Clasificacion final: Corto");
            else if (promedio <= 200)
                System.out.println("Clasificacion final: Medio");
            else
                System.out.println("Clasificacion final: Largo");
            System.out.println("Total procesado: " + (validos + rechazados));
            System.out.println("Validos: " + validos);
            System.out.println("Rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio);
            System.out.println("Mayor: " + mayor + " km");
            System.out.println("Menor: " + menor + " km");
            System.out.println("Ingrese 0 para continuar o otro numero para salir");
            lop = sc.nextInt();
        } while (lop == 0);
        sc.close();
    }
}