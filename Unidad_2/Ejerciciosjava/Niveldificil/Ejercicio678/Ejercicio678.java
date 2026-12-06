/*Sistema integral para administrar existencias de diferentes productos
Controlar las cantidades disponibles, con un módulo de cálculo de promedios parciales
Programa debe administrar múltiples grupos organizados en grupos de 30 registros
Valores permitidos estarán comprendidos entre 0 y 1000
Informe general totales, promedios, máximos, mínimos, porcentajes, clasificaciones,
registros rechazados y comparación de resultados entre grupos*/
package Ejercicios.Dificiles;

import java.util.Scanner;

public class Ejercicio678 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int grupos, stock, validos, rechazados, sobrestock, opcion = 0;
        int mejorGrupo, peorGrupo, agotados, bajos, medios, altos, mayor, menor;
        float suma, sumaG, promG, promedio, mejorProm, peorProm;
        // Variables que guardan el ultimo informe (no se reinician al volver al menu)
        boolean hayDatos = false;
        int uValidos = 0, uRechazados = 0, uSobre = 0, uMejor = 0, uPeor = 0;
        int uAgot = 0, uBajos = 0, uMedios = 0, uAltos = 0, uMayor = 0, uMenor = 0;
        float uProm = 0, uMejorProm = 0, uPeorProm = 0;
        String uClasif = "";
        do {
            System.out.println("-- Menu --");
            System.out.println("1. Procesar nuevos datos");
            System.out.println("2. Consultar ultimo informe");
            System.out.println("3. Salir");
            opcion = sc.nextInt();
            if (opcion == 1) {
                validos = 0;
                rechazados = 0;
                suma = 0;
                mayor = 0;
                menor = 1000;
                sobrestock = 0;
                agotados = 0;
                bajos = 0;
                medios = 0;
                altos = 0;
                mejorGrupo = 0;
                peorGrupo = 0;
                mejorProm = -1;
                peorProm = 1001;
                System.out.println("Ingrese la cantidad de productos:");
                grupos = sc.nextInt();
                while (grupos < 1) {
                    System.out.println("Debe ser mayor a 0, ingrese de nuevo:");
                    grupos = sc.nextInt();
                }
                for (int i = 1; i <= grupos; i++) {
                    sumaG = 0;
                    int validosG = 0, rechazadosG = 0, mayorG = 0, menorG = 1000;
                    for (int n = 1; n <= 30; n++) {
                        System.out.println("Producto " + i + ", registro " + n + " (unidades):");
                        stock = sc.nextInt();
                        while (stock < 0 || stock > 1000) {
                            rechazados++;
                            rechazadosG++;
                            System.out.println("El dato debe estar entre 0 y 1000");
                            stock = sc.nextInt();
                        }
                        validos++;
                        validosG++;
                        suma += stock;
                        sumaG += stock;
                        if (stock > mayor)
                            mayor = stock;
                        if (stock < menor)
                            menor = stock;
                        if (stock > mayorG)
                            mayorG = stock;
                        if (stock < menorG)
                            menorG = stock;
                        if (stock == 0) {
                            System.out.println("Agotado");
                            agotados++;
                        } else if (stock <= 100) {
                            System.out.println("Stock bajo");
                            bajos++;
                        } else if (stock <= 500) {
                            System.out.println("Stock medio");
                            medios++;
                        } else {
                            System.out.println("Stock alto");
                            altos++;
                            if (stock > 900) {
                                System.out.println("Stock muy alto");
                                sobrestock++;
                            }
                        }
                    }

                    if (validosG > 0)
                        promG = sumaG / validosG;
                    else
                        promG = 0;
                    System.out.println("--- Informe parcial producto " + i + " ---");
                    System.out.println("Validos: " + validosG);
                    System.out.println("Rechazados: " + rechazadosG);
                    System.out.println("Promedio parcial: " + promG + " unidades");
                    System.out.println("Mayor: " + mayorG + " unidades");
                    System.out.println("Menor: " + menorG + " unidades");
                    if (promG > mejorProm) {
                        mejorProm = promG;
                        mejorGrupo = i;
                    }
                    if (promG < peorProm) {
                        peorProm = promG;
                        peorGrupo = i;
                    }
                }

                if (validos > 0)
                    promedio = suma / validos;
                else
                    promedio = 0;
                String clasif;
                if (promedio <= 100)
                    clasif = "Bajo";
                else if (promedio <= 500)
                    clasif = "Medio";
                else
                    clasif = "Alto";

                uValidos = validos;
                uRechazados = rechazados;
                uSobre = sobrestock;
                uMejor = mejorGrupo;
                uPeor = peorGrupo;
                uAgot = agotados;
                uBajos = bajos;
                uMedios = medios;
                uAltos = altos;
                uProm = promedio;
                uMayor = mayor;
                uMenor = menor;
                uMejorProm = mejorProm;
                uPeorProm = peorProm;
                uClasif = clasif;
                hayDatos = true;
            }
            if (opcion == 1 || (opcion == 2 && hayDatos)) {
                System.out.println("-- Informe General --");
                System.out.println("Total procesado: " + (uValidos + uRechazados));
                System.out.println("Validos: " + uValidos);
                System.out.println("Rechazados: " + uRechazados);
                System.out.println("Promedio: " + uProm + " unidades");
                System.out.println("Mayor: " + uMayor + " unidades");
                System.out.println("Menor: " + uMenor + " unidades");
                if (uValidos > 0) {
                    System.out.println("Agotados: " + uAgot + " (" + (uAgot * 100f / uValidos) + "%)");
                    System.out.println("Stock bajo: " + uBajos + " (" + (uBajos * 100f / uValidos) + "%)");
                    System.out.println("Stock medio: " + uMedios + " (" + (uMedios * 100f / uValidos) + "%)");
                    System.out.println("Stock alto: " + uAltos + " (" + (uAltos * 100f / uValidos) + "%)");
                    System.out.println("Registros con sobrestock: " + uSobre);
                }
                System.out.println("Mejor producto: " + uMejor + " (promedio " + uMejorProm + ")");
                System.out.println("Peor producto: " + uPeor + " (promedio " + uPeorProm + ")");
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