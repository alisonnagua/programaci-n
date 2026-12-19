//Sistema para administrar entregas, pertenecientes a diferentes repartidores
//Solicitar la cantidad de repartidores y registrar grupos de 30 registros
//Cada registro deberá capturar un valor correspondiente a entregas realizadas
//Datos ingresados se encuentren entre 0 y 500
//Registro sea inválido mostrar un mensaje y solicitar nuevamente la información
//Total procesado, cantidad de registros válidos, cantidad de registros rechazados, //promedio, mayor valor, menor valor y clasificación final.
package Ejercicios.Medios;

import java.util.Scanner;

public class Ejercicio225 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int repartidores, paquetes, validos, rechazados, mayor, menor, lop = 0;
        float suma, sumaR, prom;
        do {
            validos = 0;
            rechazados = 0;
            suma = 0;
            mayor = 0;
            menor = 500;
            System.out.println("Ingrese la cantidad de repartidores:");
            repartidores = sc.nextInt();
            while (repartidores < 1) {
                System.out.println("Debe ser mayor a 0, ingrese de nuevo:");
                repartidores = sc.nextInt();
            }
            for (int i = 1; i <= repartidores; i++) {
                sumaR = 0;
                for (int r = 1; r <= 30; r++) {
                    System.out.println("Repartidor " + i + ", registro " + r + " (paquetes):");
                    paquetes = sc.nextInt();
                    while (paquetes < 0 || paquetes > 500) {
                        rechazados++;
                        System.out.println("El dato debe estar entre 0 y 500");
                        paquetes = sc.nextInt();
                    }
                    validos++;
                    suma += paquetes;
                    sumaR += paquetes;
                    if (paquetes > mayor)
                        mayor = paquetes;
                    if (paquetes < menor)
                        menor = paquetes;
                    if (paquetes == 0)
                        System.out.println("No hay entregas");
                    else if (paquetes <= 100)
                        System.out.println("Cumplimiento bajo");
                    else if (paquetes <= 300)
                        System.out.println("Cumplimiento medio");
                    else {
                        System.out.println("Cumplimiento alto");
                        if (paquetes > 450)
                            System.out.println("Cumplimiento muy alto");
                    }
                }
                System.out.println("Repartidor " + i + " - promedio: " + sumaR / 30 + "paquetes: ");
            }
            prom = suma / validos;
            if (prom <= 100)
                System.out.println("Clasificacion final: Bajo");
            else if (prom <= 300)
                System.out.println("Clasificacion final: Medio");
            else
                System.out.println("Clasificacion final: Alto");
            // Salida
            System.out.println("Total procesado: " + (validos + rechazados));
            System.out.println("Validos: " + validos);
            System.out.println("Rechazados: " + rechazados);
            System.out.println("Promedio: " + prom + " paquetes");
            System.out.println("Mayor: " + mayor + " paquetes");
            System.out.println("Menor: " + menor + " paquetes");
            System.out.println("Ingrese 0 para continuar o otro numero para salir");
            lop = sc.nextInt();
        } while (lop == 0);
        sc.close();
    }
}