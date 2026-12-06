//Sistema para administrar operaciones, pertenecientes a diferentes facturas
//Calcular importes e impuestos
//Solicitar cantidad de facturas, capturar un valor correspondiente a importe
//Registrar grupos de 30 registros
//Deben datos entre 1 - 10000
//Registro inválido mostrar un mensaje y solicitar nuevamente la información
//Total procesado, cantidad registros válidos, cantidad registros rechazados
//promedio, mayor valor, menor valor y clasificación final
package Ejercicios.Medios;

import java.util.Scanner;

public class Ejercicio223 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int facturas, validos, rechazados, lop = 0;
        float importe, suma, sumaF, mayor, menor, prom;
        do {
            validos = 0;
            rechazados = 0;
            suma = 0;
            mayor = 0;
            menor = 10000;
            System.out.println("Ingrese la cantidad de facturas:");
            facturas = sc.nextInt();
            while (facturas < 1) {
                System.out.println("Debe ser mayor a 0, ingrese de nuevo:");
                facturas = sc.nextInt();
            }
            for (int i = 1; i <= facturas; i++) {
                sumaF = 0;
                for (int r = 1; r <= 30; r++) {
                    System.out.println("Factura " + i + ", registro " + r);
                    importe = sc.nextFloat();
                    while (importe < 1 || importe > 10000) {
                        rechazados++;
                        System.out.println("El dato debe estar entre 1 y 10000");
                        importe = sc.nextFloat();
                    }
                    validos++;
                    suma += importe;
                    sumaF += importe;
                    if (importe > mayor)
                        mayor = importe;
                    if (importe < menor)
                        menor = importe;
                    if (importe <= 100)
                        System.out.println("Importe bajo");
                    else if (importe <= 1000)
                        System.out.println("Importe medio");
                    else if (importe <= 5000)
                        System.out.println("Importe alto");
                    else {
                        System.out.println("Importe muy alto");
                        if (importe > 9000)
                            System.out.println("Pasa el limite");
                    }
                }
                System.out.println("Factura " + i + " - promedio: " + sumaF / 30 + " dolares");
            }
            prom = suma / validos;
            if (prom <= 100)
                System.out.println("Clasificacion final: Bajo");
            else if (prom <= 1000)
                System.out.println("Clasificacion final: Medio");
            else if (prom <= 5000)
                System.out.println("Clasificacion final: Alto");
            else
                System.out.println("Clasificacion final: Muy alta");
            // Salida
            System.out.println("Total procesado: " + (validos + rechazados));
            System.out.println("Validos: " + validos);
            System.out.println("Rechazados: " + rechazados);
            System.out.println("Promedio: " + prom + " dolares");
            System.out.println("Mayor: " + mayor + " dolares");
            System.out.println("Menor: " + menor + " dolares");
            System.out.println("Ingrese 0 para continuar o otro numero para salir");
            lop = sc.nextInt();
        } while (lop == 0);
        sc.close();
    }
}