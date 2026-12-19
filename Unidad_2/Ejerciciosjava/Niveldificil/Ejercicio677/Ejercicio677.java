/*Sistema integral para administrar ventas de diferentes vendedores
Programa debe administrar múltiples grupos organizados en grupos de 30 registro
Valores permitidos estarán comprendidos entre 100 y 5000. validar todos los datos
Informe general con totales, promedios, máximos, mínimos, porcentajes, clasificaciones, 
registros rechazados y comparación de resultados entre grupos */
package Ejercicios.Dificiles;

import java.util.Scanner;

public class Ejercicio677 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int grupos, validos, rechazados, metas, opcion = 0;
        int mejorGrupo, peorGrupo, bajas, medias, altas, excelentes;
        float venta, suma, sumaG, mayor, menor, promG, promedio;
        float mejorProm, peorProm;
        boolean hayDatos = false;
        int uValidos = 0, uRechazados = 0, uMetas = 0, uMejor = 0, uPeor = 0;
        int uBajas = 0, uMedias = 0, uAltas = 0, uExcel = 0;
        float uProm = 0, uMayor = 0, uMenor = 0, uMejorProm = 0, uPeorProm = 0;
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
                mayor = 100;
                menor = 5000;
                metas = 0;
                bajas = 0;
                medias = 0;
                altas = 0;
                excelentes = 0;
                mejorGrupo = 0;
                peorGrupo = 0;
                mejorProm = -1;
                peorProm = 5001;
                System.out.println("Ingrese la cantidad de vendedores:");
                grupos = sc.nextInt();
                while (grupos < 1) {
                    System.out.println("Debe ser mayor a 0, ingrese de nuevo:");
                    grupos = sc.nextInt();
                }
                for (int i = 1; i <= grupos; i++) {
                    sumaG = 0;
                    int validosG = 0, rechazadosG = 0;
                    float mayorG = 100, menorG = 5000;
                    for (int n = 1; n <= 30; n++) {
                        System.out.println("Vendedor " + i + ", registro " + n + " (dolares):");
                        venta = sc.nextFloat();
                        while (venta < 100 || venta > 5000) {
                            rechazados++;
                            rechazadosG++;
                            System.out.println("El dato debe estar entre 100 y 5000");
                            venta = sc.nextFloat();
                        }
                        validos++;
                        validosG++;
                        suma += venta;
                        sumaG += venta;
                        if (venta > mayor)
                            mayor = venta;
                        if (venta < menor)
                            menor = venta;
                        if (venta > mayorG)
                            mayorG = venta;
                        if (venta < menorG)
                            menorG = venta;
                        if (venta < 500) {
                            System.out.println("Venta baja");
                            bajas++;
                        } else if (venta < 1500) {
                            System.out.println("Venta media");
                            medias++;
                        } else if (venta < 3000) {
                            System.out.println("Venta alta");
                            altas++;
                        } else {
                            System.out.println("Venta excelente");
                            excelentes++;
                            if (venta > 4500) {
                                System.out.println("Meta superada");
                                metas++;
                            }
                        }
                    }
                    // Informe parcial del vendedor (promedio parcial)
                    if (validosG > 0)
                        promG = sumaG / validosG;
                    else
                        promG = 0;
                    System.out.println("--- Informe parcial vendedor " + i + " ---");
                    System.out.println("Validos: " + validosG);
                    System.out.println("Rechazados: " + rechazadosG);
                    System.out.println("Promedio parcial: " + promG + " dolares");
                    System.out.println("Mayor: " + mayorG + " dolares");
                    System.out.println("Menor: " + menorG + " dolares");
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
                if (promedio < 500)
                    clasif = "Bajo";
                else if (promedio < 1500)
                    clasif = "Medio";
                else if (promedio < 3000)
                    clasif = "Alto";
                else
                    clasif = "Excelente";

                uValidos = validos;
                uRechazados = rechazados;
                uMetas = metas;
                uMejor = mejorGrupo;
                uPeor = peorGrupo;
                uBajas = bajas;
                uMedias = medias;
                uAltas = altas;
                uExcel = excelentes;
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
                System.out.println("Promedio: " + uProm + " dolares");
                System.out.println("Mayor: " + uMayor + " dolares");
                System.out.println("Menor: " + uMenor + " dolares");
                if (uValidos > 0) {
                    System.out.println("Ventas bajas: " + uBajas + " (" + (uBajas * 100f / uValidos) + "%)");
                    System.out.println("Ventas medias: " + uMedias + " (" + (uMedias * 100f / uValidos) + "%)");
                    System.out.println("Ventas altas: " + uAltas + " (" + (uAltas * 100f / uValidos) + "%)");
                    System.out.println("Ventas excelentes: " + uExcel + " (" + (uExcel * 100f / uValidos) + "%)");
                    System.out.println("Metas superadas: " + uMetas);
                }
                System.out.println("Mejor vendedor: " + uMejor + " (promedio " + uMejorProm + ")");
                System.out.println("Peor vendedor: " + uPeor + " (promedio " + uPeorProm + ")");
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