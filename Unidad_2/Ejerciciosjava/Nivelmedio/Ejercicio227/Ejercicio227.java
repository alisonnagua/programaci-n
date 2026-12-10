/*Sistema para administrar ventas, pertenecientes a diferentes vendedores
Programa debe analizar el rendimiento comercial y cálculo de promedios parciales
Solicitar la cantidad de vendedores y registrar grupos de 30 registros
Cada registro deberá capturar un valor correspondiente a total vendido
Validar que los datos ingresados se encuentren entre 100 y 5000
Registro inválido, debera mostrar un mensaje y solicitar nuevamente la información
Informe total procesado, cantidad de registros válidos, cantidad de registros rechazados, 
promedio, mayor valor, menor valor y clasificación final*/
package Ejercicios.Medios;

import java.util.Scanner;

public class Ejercicio227 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int vendedores, validos, rechazados, lop = 0;
        float total_vendido, promedio, mayor, menor, suma, sumaV;
        do {
            rechazados = 0;
            suma = 0;
            validos = 0;
            promedio = 0;
            mayor = 100;
            menor = 5000;
            System.out.println("Ingrese la cantidad de vendedores: ");
            vendedores = sc.nextInt();
            while (vendedores < 1) {
                System.out.println("Debe ser mayor a 0");
                vendedores = sc.nextInt();
            }
            for (int i = 1; i <= vendedores; i++) {
                sumaV = 0;
                for (int n = 1; n <= 30; n++) {
                    System.out.println("Vendedor" + i + ", registro " + n);
                    total_vendido = sc.nextFloat();
                    while (total_vendido < 100 || total_vendido > 5000) {
                        rechazados++;
                        System.out.println("El dato debe estar entre 100 y 5000");
                        total_vendido = sc.nextFloat();
                    }
                    validos++;
                    suma += total_vendido;
                    sumaV += total_vendido;
                    if (total_vendido > mayor)
                        mayor = total_vendido;
                    if (total_vendido < menor)
                        menor = total_vendido;
                    if (total_vendido < 500)
                        System.out.println("Hubo pocas ventas");
                    else if (total_vendido < 1500)
                        System.out.println("Venta normal");
                    else {
                        System.out.println("Venta alta");
                        if (total_vendido > 4500)
                            System.out.println("Venta muy alta");
                    }
                }
                System.out.println("Vendedor " + i + "- promedio parcial: " + sumaV / 30);
            }
            promedio = suma / validos;
            if (promedio < 500)
                System.out.println("Clasificacion final: Bajo");
            else if (promedio < 1500)
                System.out.println("Clasificacion final: Medio");
            else if (promedio < 3000)
                System.out.println("Clasificacion final: Alto");
            else
                System.out.println("Clasificacion final: Excelente");
            System.out.println("Total procesado: " + (validos + rechazados));
            System.out.println("Validos: " + validos);
            System.out.println("Rechazados: " + rechazados);
            System.out.println("Promedio: " + promedio + " dolares");
            System.out.println("Mayor: " + mayor + " dolares");
            System.out.println("Menor: " + menor + " dolares");
            System.out.println("Ingrese 0 para continuar o otro numero para salir");
            lop = sc.nextInt();
        } while (lop == 0);
        sc.close();
    }
}