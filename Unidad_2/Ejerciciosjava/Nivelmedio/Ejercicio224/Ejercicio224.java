//Sistema para administrar evaluaciones, pertenecientes a diferentes participantes
//Solicitar la cantidad de participantes y registrar grupos de 30 registros
//cada registro deberá capturar un valor correspondiente a nivel alcanzado
//Datos ingresados se encuentren entre 0 y 100
//Registro inválido mostrar un mensaje y solicitar nuevamente la información
//Total procesado, cantidad registros válidos, cantidad registros rechazados, //promedio, mayor valor, menor valor y clasificación final
package Ejercicios.Medios;

import java.util.Scanner;

public class Ejercicio224 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int participantes, validos, rechazados, lop = 0;
        float puntos, suma, sumaP, mayor, menor, prom;
        do {
            validos = 0;
            rechazados = 0;
            suma = 0;
            mayor = 0;
            menor = 100;
            System.out.println("Ingrese la cantidad de participantes:");
            participantes = sc.nextInt();
            while (participantes < 1) {
                System.out.println("Debe ser mayor a 0, ingrese de nuevo:");
                participantes = sc.nextInt();
            }
            for (int i = 1; i <= participantes; i++) {
                sumaP = 0;
                for (int r = 1; r <= 30; r++) {
                    System.out.println("Participante " + i + ", registro " + r);
                    puntos = sc.nextFloat();
                    while (puntos < 0 || puntos > 100) {
                        rechazados++;
                        System.out.println("El dato debe estar entre 0 y 100");
                        puntos = sc.nextFloat();
                    }
                    validos++;
                    suma += puntos;
                    sumaP += puntos;
                    if (puntos > mayor)
                        mayor = puntos;
                    if (puntos < menor)
                        menor = puntos;
                    if (puntos < 50)
                        System.out.println("Nivel bajo");
                    else if (puntos < 70)
                        System.out.println("Nivel normal");
                    else if (puntos < 90)
                        System.out.println("Nivel intermedio");
                    else {
                        System.out.println("Nivel avanzado");
                        if (puntos == 100)
                            System.out.println("Puntaje perfecto");
                    }
                }
                System.out.println("Participante " + i + " - promedio: " + sumaP / 30 + " puntos");
            }
            prom = suma / validos;
            // Salida
            if (prom < 50)
                System.out.println("Clasificacion final: Baja");
            else if (prom < 70)
                System.out.println("Clasificacion final: Basico");
            else if (prom < 90)
                System.out.println("Clasificacion final: Intermedio");
            else
                System.out.println("Clasificacion final: Avanzado");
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