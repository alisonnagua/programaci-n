/*Sistema para administrar operaciones de diferentes facturas
Calcular importes e impuestos, con un módulo de control de operaciones consecutivas
El programa debe administrar múltiples grupos organizados en grupos de 30 registros 
Cada grupo registros individuales y almacenar información correspondiente a importe
Los valores estarán comprendidos entre 1 y 10000. Se deben validar todos los datos 
Informe parcial con totales, promedios, máximos, mínimos, porcentajes, clasificaciones, //
registros rechazados y comparación de resultados entre grupos */
package Ejercicios.Dificiles;

import java.util.Scanner;

public class Ejercicio673 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int grupos, validos, rechazados, especiales, opcion = 0;
        int mejorGrupo, peorGrupo, bajos, medios, altos, muyAltos;
        float importe, suma, sumaG, mayor, menor, promG, promedio;
        float mejorProm, peorProm, impuestoTotal;
        boolean hayDatos = false;
        int uValidos = 0, uRechazados = 0, uEspeciales = 0, uMejor = 0, uPeor = 0;
        int uBajos = 0, uMedios = 0, uAltos = 0, uMuyAltos = 0;
        float uProm = 0, uMayor = 0, uMenor = 0, uMejorProm = 0, uPeorProm = 0, uImpuesto = 0;
        String uClasif = "";
        do {
            System.out.println("-- MENU --");
            System.out.println("1. Procesar nuevos datos");
            System.out.println("2. Consultar ultimo informe");
            System.out.println("3. Salir");
            opcion = sc.nextInt();
            if (opcion == 1) {
                validos = 0;
                rechazados = 0;
                suma = 0;
                mayor = 1;
                menor = 10000;
                especiales = 0;
                bajos = 0;
                medios = 0;
                altos = 0;
                muyAltos = 0;
                mejorGrupo = 0;
                peorGrupo = 0;
                mejorProm = -1;
                peorProm = 10001;
                System.out.println("Ingrese la cantidad de facturas:");
                grupos = sc.nextInt();
                while (grupos < 1) {
                    System.out.println("Debe ser mayor a 0, ingrese de nuevo:");
                    grupos = sc.nextInt();
                }
                for (int i = 1; i <= grupos; i++) {
                    sumaG = 0;
                    int validosG = 0, rechazadosG = 0;
                    float mayorG = 1, menorG = 10000;
                    for (int n = 1; n <= 30; n++) {
                        System.out.println("Factura " + i + ", registro " + n + " (dolares):");
                        importe = sc.nextFloat();
                        while (importe < 1 || importe > 10000) {
                            rechazados++;
                            rechazadosG++;
                            System.out.println("El dato debe estar entre 1 y 10000");
                            importe = sc.nextFloat();
                        }
                        validos++;
                        validosG++;
                        suma += importe;
                        sumaG += importe;
                        if (importe > mayor)
                            mayor = importe;
                        if (importe < menor)
                            menor = importe;
                        if (importe > mayorG)
                            mayorG = importe;
                        if (importe < menorG)
                            menorG = importe;
                        if (importe <= 100) {
                            System.out.println("Importe bajo");
                            bajos++;
                        } else if (importe <= 1000) {
                            System.out.println("Importe medio");
                            medios++;
                        } else if (importe <= 5000) {
                            System.out.println("Importe alto");
                            altos++;
                        } else {
                            System.out.println("Importe muy alto");
                            muyAltos++;
                            if (importe > 9000) {
                                System.out.println("Requiere autorizacion");
                                especiales++;
                            }
                        }
                    }
                    // Informe parcial de la factura
                    if (validosG > 0)
                        promG = sumaG / validosG;
                    else
                        promG = 0;
                    System.out.println("--- Informe parcial factura " + i + " ---");
                    System.out.println("Validos: " + validosG);
                    System.out.println("Rechazados: " + rechazadosG);
                    System.out.println("Promedio: " + promG + " dolares");
                    System.out.println("Mayor: " + mayorG + " dolares");
                    System.out.println("Menor: " + menorG + " dolares");
                    System.out.println("Impuesto (15%): " + sumaG * 0.15f + " dolares");
                    if (promG > mejorProm) {
                        mejorProm = promG;
                        mejorGrupo = i;
                    }
                    if (promG < peorProm) {
                        peorProm = promG;
                        peorGrupo = i;
                    }
                }
                // Informe general
                if (validos > 0)
                    promedio = suma / validos;
                else
                    promedio = 0;
                impuestoTotal = suma * 0.15f;
                String clasif;
                if (promedio <= 100)
                    clasif = "Bajo";
                else if (promedio <= 1000)
                    clasif = "Medio";
                else if (promedio <= 5000)
                    clasif = "Alto";
                else
                    clasif = "Muy alto";

                uValidos = validos;
                uRechazados = rechazados;
                uEspeciales = especiales;
                uMejor = mejorGrupo;
                uPeor = peorGrupo;
                uBajos = bajos;
                uMedios = medios;
                uAltos = altos;
                uMuyAltos = muyAltos;
                uProm = promedio;
                uMayor = mayor;
                uMenor = menor;
                uMejorProm = mejorProm;
                uPeorProm = peorProm;
                uImpuesto = impuestoTotal;
                uClasif = clasif;
                hayDatos = true;
            }
            if (opcion == 1 || (opcion == 2 && hayDatos)) {
                System.out.println("-- Informe General --");
                System.out.println("Total procesado: " + (uValidos + uRechazados));
                System.out.println("Validos: " + uValidos);
                System.out.println("Rechazados: " + uRechazados);
                System.out.println("Promedio: " + uProm + " dolares");
                System.out.println("Mayor: " + uMayor + " dolares");
                System.out.println("Menor: " + uMenor + " dolares");
                System.out.println("Impuesto total (15%): " + uImpuesto + " dolares");
                if (uValidos > 0) {
                    System.out.println("Importe bajo: " + uBajos + " (" + (uBajos * 100f / uValidos) + "%)");
                    System.out.println("Importe medio: " + uMedios + " (" + (uMedios * 100f / uValidos) + "%)");
                    System.out.println("Importe alto: " + uAltos + " (" + (uAltos * 100f / uValidos) + "%)");
                    System.out.println("Importe muy alto: " + uMuyAltos + " (" + (uMuyAltos * 100f / uValidos) + "%)");
                    System.out.println("Registros que requieren autorizacion: " + uEspeciales);
                }
                System.out.println("Mejor factura: " + uMejor + " (promedio " + uMejorProm + ")");
                System.out.println("Peor factura: " + uPeor + " (promedio " + uPeorProm + ")");
                System.out.println("Clasificacion final: " + uClasif);
            } else if (opcion == 2) {
                System.out.println("Aun no hay datos procesados");
            } else if (opcion != 3) {
                System.out.println("Opcion invalida");
            }
        } while (opcion != 3);
        System.out.println("Programa finalizado");
        sc.close();
    }
}
