/*Sistema para administrar transacciones, pertenecientes a diferentes clientes
Programa debe validar operaciones financieras y cálculo de promedios parciales.
Solicitar la cantidad de clientes y registrar grupos de 30 registros 
Para cada registro deberá capturar un valor correspondiente a saldo
datos validos (0 y 10000)
Registro inválido, deberá mostrar un mensaje y solicitar nuevamente la información.
Informe del total procesado, registros válidos, registros rechazados, promedio, mayor
valor, menor valor y clasificación final*/
package Ejercicios.Medios;

import java.util.Scanner;

public class Ejercicio229 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int clientes, validos, rechazados, lop = 0;
        float saldo, suma, sumaC, mayor, menor, promedio;
        do {
            rechazados = 0;
            validos = 0;
            suma = 0;
            mayor = 0;
            menor = 10000;
            System.out.println("Ingrese la cantidad de clientes:");
            clientes = sc.nextInt();
            while (clientes < 1) {
                System.out.println("Debe ser mayor a 0, ingrese de nuevo:");
                clientes = sc.nextInt();
            }
            for (int i = 1; i <= clientes; i++) {
                sumaC = 0;
                for (int n = 1; n <= 30; n++) {
                    System.out.println("Cliente " + i + ", registro " + n + " (dolares):");
                    saldo = sc.nextFloat();
                    while (saldo < 0 || saldo > 10000) {
                        rechazados++;
                        System.out.println("El dato debe estar entre 0 y 10000");
                        saldo = sc.nextFloat();
                    }
                    validos++;
                    suma += saldo;
                    sumaC += saldo;
                    if (saldo > mayor)
                        mayor = saldo;
                    if (saldo < menor)
                        menor = saldo;
                    if (saldo == 0)
                        System.out.println("Sin saldo");
                    else if (saldo <= 1000)
                        System.out.println("Saldo bajo");
                    else if (saldo <= 5000)
                        System.out.println("Saldo medio");
                    else {
                        System.out.println("Saldo alto");
                        if (saldo > 9000)
                            System.out.println("Saldo muy alto");
                    }
                }
                System.out.println("Cliente " + i + " - promedio parcial: " + sumaC / 30 + " dolares");
            }
            promedio = suma / validos;
            if (promedio <= 1000)
                System.out.println("Clasificacion final: Bajo");
            else if (promedio <= 5000)
                System.out.println("Clasificacion final: Medio");
            else
                System.out.println("Clasificacion final: Alto");
            System.out.println("Total procesado: " + (validos + rechazados));
            System.out.println("Validos: " + validos);
            System.out.println("Rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio + " dolares");
            System.out.println("Mayor: " + mayor);
            System.out.println("Menor: " + menor);
            System.out.println("Ingrese 0 para continuar u otro numero para salir");
            lop = sc.nextInt();
        } while (lop == 0);
        sc.close();
    }
}