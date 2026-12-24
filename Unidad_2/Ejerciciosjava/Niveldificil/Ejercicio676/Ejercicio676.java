/*Sistema integral para administrar calificaciones de diferentes estudiantes
Evaluar el rendimiento académico con un módulo de cálculo de promedios parciales
Administrar múltiples grupos de 30 registros
Los valores permitidos entre 0 y 100. Se deben validar todos los datos 
Informe general con totales, promedios, máximos, mínimos, porcentajes, clasificaciones, 
registros rechazados y comparación de resultados entre grupos */
package Ejercicios.Dificiles;

import java.util.Scanner;

public class Ejercicio676 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int grupos, validos, rechazados, perfectas, opcion = 0;
        int mejorGrupo, peorGrupo, reprobados, aprobados, notables, sobresalientes;
        float nota, suma, sumaG, mayor, menor, promG, promedio;
        float mejorProm, peorProm;
        boolean hayDatos = false;
        int uValidos = 0, uRechazados = 0, uPerfectas = 0, uMejor = 0, uPeor = 0;
        int uReprob = 0, uAprob = 0, uNotab = 0, uSobres = 0;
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
                mayor = 0;
                menor = 100;
                perfectas = 0;
                reprobados = 0;
                aprobados = 0;
                notables = 0;
                sobresalientes = 0;
                mejorGrupo = 0;
                peorGrupo = 0;
                mejorProm = -1;
                peorProm = 101;
                System.out.println("Ingrese la cantidad de estudiantes:");
                grupos = sc.nextInt();
                while (grupos < 1) {
                    System.out.println("Debe ser mayor a 0, ingrese de nuevo:");
                    grupos = sc.nextInt();
                }
                for (int i = 1; i <= grupos; i++) {
                    sumaG = 0;
                    int validosG = 0, rechazadosG = 0;
                    float mayorG = 0, menorG = 100;
                    for (int n = 1; n <= 30; n++) {
                        System.out.println("Estudiante " + i + ", registro " + n + " (puntos):");
                        nota = sc.nextFloat();
                        while (nota < 0 || nota > 100) {
                            rechazados++;
                            rechazadosG++;
                            System.out.println("El dato debe estar entre 0 y 100");
                            nota = sc.nextFloat();
                        }
                        validos++;
                        validosG++;
                        suma += nota;
                        sumaG += nota;
                        if (nota > mayor)
                            mayor = nota;
                        if (nota < menor)
                            menor = nota;
                        if (nota > mayorG)
                            mayorG = nota;
                        if (nota < menorG)
                            menorG = nota;
                        if (nota < 60) {
                            System.out.println("Reprobado");
                            reprobados++;
                        } else if (nota < 75) {
                            System.out.println("Aprobado");
                            aprobados++;
                        } else if (nota < 90) {
                            System.out.println("Notable");
                            notables++;
                        } else {
                            System.out.println("Sobresaliente");
                            sobresalientes++;
                            if (nota == 100) {
                                System.out.println("Calificacion perfecta");
                                perfectas++;
                            }
                        }
                    }
                    // Informe parcial del estudiante (promedio parcial)
                    if (validosG > 0)
                        promG = sumaG / validosG;
                    else
                        promG = 0;
                    System.out.println("--- Informe parcial estudiante " + i + " ---");
                    System.out.println("Validos: " + validosG);
                    System.out.println("Rechazados: " + rechazadosG);
                    System.out.println("Promedio parcial: " + promG + " puntos");
                    System.out.println("Mayor: " + mayorG + " puntos");
                    System.out.println("Menor: " + menorG + " puntos");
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
                if (promedio < 60)
                    clasif = "Reprobado";
                else if (promedio < 75)
                    clasif = "Aprobado";
                else if (promedio < 90)
                    clasif = "Notable";
                else
                    clasif = "Sobresaliente";

                uValidos = validos;
                uRechazados = rechazados;
                uPerfectas = perfectas;
                uMejor = mejorGrupo;
                uPeor = peorGrupo;
                uReprob = reprobados;
                uAprob = aprobados;
                uNotab = notables;
                uSobres = sobresalientes;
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
                System.out.println("Promedio: " + uProm + " puntos");
                System.out.println("Mayor: " + uMayor + " puntos");
                System.out.println("Menor: " + uMenor + " puntos");
                if (uValidos > 0) {
                    System.out.println("Reprobados: " + uReprob + " (" + (uReprob * 100f / uValidos) + "%)");
                    System.out.println("Aprobados: " + uAprob + " (" + (uAprob * 100f / uValidos) + "%)");
                    System.out.println("Notables: " + uNotab + " (" + (uNotab * 100f / uValidos) + "%)");
                    System.out.println("Sobresalientes: " + uSobres + " (" + (uSobres * 100f / uValidos) + "%)");
                    System.out.println("Calificaciones perfectas: " + uPerfectas);
                }
                System.out.println("Mejor estudiante: " + uMejor + " (promedio " + uMejorProm + ")");
                System.out.println("Peor estudiante: " + uPeor + " (promedio " + uPeorProm + ")");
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