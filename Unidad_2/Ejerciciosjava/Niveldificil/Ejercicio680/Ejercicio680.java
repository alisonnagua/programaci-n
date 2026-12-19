package Ejercicios.Dificiles;

import java.util.Scanner;

public class Ejercicio680 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int grupos, produccion, validos, rechazados, metas, opcion = 0;
        int mejorGrupo, peorGrupo, bajas, medias, altas, mayor, menor;
        float suma, sumaG, promG, promedio, mejorProm, peorProm;
        boolean hayDatos = false;
        int uValidos = 0, uRechazados = 0, uMetas = 0, uMejor = 0, uPeor = 0;
        int uBajas = 0, uMedias = 0, uAltas = 0, uMayor = 0, uMenor = 0;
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
                mayor = 10;
                menor = 2000;
                metas = 0;
                bajas = 0;
                medias = 0;
                altas = 0;
                mejorGrupo = 0;
                peorGrupo = 0;
                mejorProm = -1;
                peorProm = 2001;
                System.out.println("Ingrese la cantidad de operarios:");
                grupos = sc.nextInt();
                while (grupos < 1) {
                    System.out.println("Debe ser mayor a 0, ingrese de nuevo:");
                    grupos = sc.nextInt();
                }
                for (int i = 1; i <= grupos; i++) {
                    sumaG = 0;
                    int validosG = 0, rechazadosG = 0, mayorG = 10, menorG = 2000;
                    for (int n = 1; n <= 30; n++) {
                        System.out.println("Operario " + i + ", registro " + n + " (unidades):");
                        produccion = sc.nextInt();
                        while (produccion < 10 || produccion > 2000) {
                            rechazados++;
                            rechazadosG++;
                            System.out.println("El dato debe estar entre 10 y 2000");
                            produccion = sc.nextInt();
                        }
                        validos++;
                        validosG++;
                        suma += produccion;
                        sumaG += produccion;
                        if (produccion > mayor)
                            mayor = produccion;
                        if (produccion < menor)
                            menor = produccion;
                        if (produccion > mayorG)
                            mayorG = produccion;
                        if (produccion < menorG)
                            menorG = produccion;
                        if (produccion < 200) {
                            System.out.println("Produccion baja");
                            bajas++;
                        } else if (produccion < 1000) {
                            System.out.println("Produccion media");
                            medias++;
                        } else {
                            System.out.println("Produccion alta");
                            altas++;
                            if (produccion > 1800) {
                                System.out.println("Meta superada");
                                metas++;
                            }
                        }
                    }

                    if (validosG > 0)
                        promG = sumaG / validosG;
                    else
                        promG = 0;
                    System.out.println("--- Informe parcial operario " + i + " ---");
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
                if (promedio < 200)
                    clasif = "Bajo";
                else if (promedio < 1000)
                    clasif = "Medio";
                else
                    clasif = "Alto";

                uValidos = validos;
                uRechazados = rechazados;
                uMetas = metas;
                uMejor = mejorGrupo;
                uPeor = peorGrupo;
                uBajas = bajas;
                uMedias = medias;
                uAltas = altas;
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
                    System.out.println("Produccion baja: " + uBajas + " (" + (uBajas * 100f / uValidos) + "%)");
                    System.out.println("Produccion media: " + uMedias + " (" + (uMedias * 100f / uValidos) + "%)");
                    System.out.println("Produccion alta: " + uAltas + " (" + (uAltas * 100f / uValidos) + "%)");
                    System.out.println("Metas superadas: " + uMetas);
                }
                System.out.println("Mejor operario: " + uMejor + " (promedio " + uMejorProm + ")");
                System.out.println("Peor operario: " + uPeor + " (promedio " + uPeorProm + ")");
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