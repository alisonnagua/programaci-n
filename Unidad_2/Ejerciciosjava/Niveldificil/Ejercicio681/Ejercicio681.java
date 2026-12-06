/*Sistema integral para administrar viajes de diferentes conductores
Evaluar las operaciones de transporte, con un módulo de cálculo de promedios parciales
Programa debe administrar múltiples grupos organizados en grupos de 30 registros
Valores permitidos estarán comprendidos entre 1 y 500
Informe general con totales, promedios, máximos, mínimos, porcentajes, clasificaciones, 
registros rechazados y comparación de resultados entre grupos */
package Ejercicios.Dificiles;

import java.util.Scanner;

public class Ejercicio681 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int grupos, validos, rechazados, descansos, opcion = 0;
        int mejorGrupo, peorGrupo, cortos, medios, largos;
        float distancia, suma, sumaG, mayor, menor, promG, promedio;
        float mejorProm, peorProm;
        boolean hayDatos = false;
        int uValidos = 0, uRechazados = 0, uDescansos = 0, uMejor = 0, uPeor = 0;
        int uCortos = 0, uMedios = 0, uLargos = 0;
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
                mayor = 1;
                menor = 500;
                descansos = 0;
                cortos = 0;
                medios = 0;
                largos = 0;
                mejorGrupo = 0;
                peorGrupo = 0;
                mejorProm = -1;
                peorProm = 501;
                System.out.println("Ingrese la cantidad de conductores:");
                grupos = sc.nextInt();
                while (grupos < 1) {
                    System.out.println("Debe ser mayor a 0, ingrese de nuevo:");
                    grupos = sc.nextInt();
                }
                for (int i = 1; i <= grupos; i++) {
                    sumaG = 0;
                    int validosG = 0, rechazadosG = 0;
                    float mayorG = 1, menorG = 500;
                    for (int n = 1; n <= 30; n++) {
                        System.out.println("Conductor " + i + ", registro " + n + " (km):");
                        distancia = sc.nextFloat();
                        while (distancia < 1 || distancia > 500) {
                            rechazados++;
                            rechazadosG++;
                            System.out.println("El dato debe estar entre 1 y 500");
                            distancia = sc.nextFloat();
                        }
                        validos++;
                        validosG++;
                        suma += distancia;
                        sumaG += distancia;
                        if (distancia > mayor)
                            mayor = distancia;
                        if (distancia < menor)
                            menor = distancia;
                        if (distancia > mayorG)
                            mayorG = distancia;
                        if (distancia < menorG)
                            menorG = distancia;
                        if (distancia <= 50) {
                            System.out.println("Viaje corto");
                            cortos++;
                        } else if (distancia <= 200) {
                            System.out.println("Viaje medio");
                            medios++;
                        } else {
                            System.out.println("Viaje largo");
                            largos++;
                            if (distancia > 450) {
                                System.out.println("Requiere descanso");
                                descansos++;
                            }
                        }
                    }

                    if (validosG > 0)
                        promG = sumaG / validosG;
                    else
                        promG = 0;
                    System.out.println("--- Informe parcial conductor " + i + " ---");
                    System.out.println("Validos: " + validosG);
                    System.out.println("Rechazados: " + rechazadosG);
                    System.out.println("Promedio parcial: " + promG + " km");
                    System.out.println("Mayor: " + mayorG + " km");
                    System.out.println("Menor: " + menorG + " km");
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
                if (promedio <= 50)
                    clasif = "Corto";
                else if (promedio <= 200)
                    clasif = "Medio";
                else
                    clasif = "Largo";

                uValidos = validos;
                uRechazados = rechazados;
                uDescansos = descansos;
                uMejor = mejorGrupo;
                uPeor = peorGrupo;
                uCortos = cortos;
                uMedios = medios;
                uLargos = largos;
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
                System.out.println("Promedio: " + uProm + " km");
                System.out.println("Mayor: " + uMayor + " km");
                System.out.println("Menor: " + uMenor + " km");
                if (uValidos > 0) {
                    System.out.println("Viajes cortos: " + uCortos + " (" + (uCortos * 100f / uValidos) + "%)");
                    System.out.println("Viajes medios: " + uMedios + " (" + (uMedios * 100f / uValidos) + "%)");
                    System.out.println("Viajes largos: " + uLargos + " (" + (uLargos * 100f / uValidos) + "%)");
                    System.out.println("Viajes que requieren descanso: " + uDescansos);
                }
                System.out.println("Mejor conductor: " + uMejor + " (promedio " + uMejorProm + ")");
                System.out.println("Peor conductor: " + uPeor + " (promedio " + uPeorProm + ")");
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