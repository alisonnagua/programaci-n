//Programa debe evaluar el rendimiento académico y cálculo de promedios parciales
//Sistema deberá solicitar la cantidad de estudiantes 
//Registrar grupos de 30 registros
//Para cada registro capturar un valor correspondiente a promedio, expresado en puntos.
//Validar que los datos ingresados se encuentren entre 0 y 100
//Registro sea inválido, deberá mostrar un mensaje y solicitar nuevamente la información
//Presente un informe total procesado, cantidad de registros válidos, cantidad de registros 
//rechazados, promedio, mayor valor, menor valor y clasificación final
package Ejercicios.Medios;

import java.util.Scanner;

public class Ejercicio226 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int estudiantes, validos, rechazados, lop = 0;
        float nota, suma, sumaE, mayor, menor, prom;
        do {
            validos = 0;
            rechazados = 0;
            suma = 0;
            mayor = 0;
            menor = 100;
            System.out.println("Ingrese la cantidad de estudiantes:");
            estudiantes = sc.nextInt();
            while (estudiantes < 1) {
                System.out.println("Debe ser mayor a 0");
                estudiantes = sc.nextInt();
            }
            for (int i = 1; i <= estudiantes; i++) {
                sumaE = 0;
                for (int n = 1; n <= 30; n++) {
                    System.out.println("Estudiante " + i + ", registro " + n);
                    nota = sc.nextFloat();
                    while (nota < 0 || nota > 100) {
                        rechazados++;
                        System.out.println("El dato debe estar entre 0 y 100");
                        nota = sc.nextFloat();
                    }
                    validos++;
                    suma += nota;
                    sumaE += nota;
                    if (nota > mayor)
                        mayor = nota;
                    if (nota < menor)
                        menor = nota;
                    if (nota < 70)
                        System.out.println("Reprobado");
                    else if (nota < 75)
                        System.out.println("Aprobado");
                    else if (nota < 90)
                        System.out.println("Notable");
                    else {
                        System.out.println("Sobresaliente");
                        if (nota == 100)
                            System.out.println("Calificacion excelente");
                    }
                }
                System.out.println("Estudiante " + i + " tiene: " + sumaE / 30 + " puntos");
            }
            prom = suma / validos;
            // Salida
            if (prom < 60)
                System.out.println("Clasificacion final: Reprobado");
            else if (prom < 75)
                System.out.println("Clasificacion final: Aprobado");
            else if (prom < 90)
                System.out.println("Clasificacion final: Execelente");
            else
                System.out.println("Clasificacion final: Sobresaliente");
            // Salida
            System.out.println("Total procesado: " + (validos + rechazados));
            System.out.println("Validos: " + validos);
            System.out.println("Rechazados: " + rechazados);
            System.out.println("Promedio: " + prom + " puntos");
            System.out.println("Mayor: " + mayor + " puntos");
            System.out.println("Menor: " + menor + " puntos");
            System.out.println("Ingrese 0 para continuar o otro numero para salir");
            lop = sc.nextInt();
        } while (lop == 0);
        sc.close();
    }
}