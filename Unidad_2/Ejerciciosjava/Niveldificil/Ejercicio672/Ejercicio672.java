/*Sistema integral para administrar registros de asistencia de diferentes trabajadores
Calcular asistencia laboral, con un módulo de control de operaciones consecutivas
Programa debe administrar múltiples grupos organizados en grupos de 30 registros 
Cada grupo con registros individuales, almacenar información de horas trabajadas
Valores permitidos estarán comprendidos entre 0 y 240. Validar los datos de entrada
Informe con totales, promedios, máximos, mínimos, porcentajes, clasificaciones, registros 
rechazados y comparación de resultados entre grupos.*/
package Ejercicios.Dificiles;

import java.util.Scanner;

public class Ejercicio672 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int grupos, validos, rechazados, ausentes, excesos, opcion = 0;
        int mejorGrupo, peorGrupo, bajos, normales, altos;
        float horas, suma, sumaG, mayor, menor, promG, promedio;
        float mejorProm, peorProm;
        boolean hayDatos = false;
        int uValidos = 0, uRechazados = 0, uAusentes = 0, uBajos = 0, uNormales = 0, uAltos = 0, uExcesos = 0;
        int uMejorGrupo = 0, uPeorGrupo = 0;
        float uPromedio = 0, uMayor = 0, uMenor = 0, uMejorProm = 0, uPeorProm = 0;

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
                mayor = 0;
                menor = 240;
                ausentes = 0;
                excesos = 0;
                bajos = 0;
                normales = 0;
                altos = 0;
                mejorGrupo = 0;
                peorGrupo = 0;
                mejorProm = -1;
                peorProm = 241;
                System.out.println("Ingrese la cantidad de grupos (trabajadores):");
                grupos = sc.nextInt();
                while (grupos < 1) {
                    System.out.println("Debe ser mayor a 0, ingrese de nuevo:");
                    grupos = sc.nextInt();
                }
                for (int i = 1; i <= grupos; i++) {
                    sumaG = 0;
                    int validosG = 0, rechazadosG = 0;
                    float mayorG = 0, menorG = 240;
                    for (int n = 1; n <= 30; n++) {
                        System.out.println("Grupo " + i + ", registro " + n + " (horas):");
                        horas = sc.nextFloat();
                        while (horas < 0 || horas > 240) {
                            rechazados++;
                            rechazadosG++;
                            System.out.println("El dato debe estar entre 0 y 240");
                            horas = sc.nextFloat();
                        }
                        validos++;
                        validosG++;
                        suma += horas;
                        sumaG += horas;
                        if (horas > mayor)
                            mayor = horas;
                        if (horas < menor)
                            menor = horas;
                        if (horas > mayorG)
                            mayorG = horas;
                        if (horas < menorG)
                            menorG = horas;
                        if (horas == 0) {
                            System.out.println("Ausente");
                            ausentes++;
                        } else if (horas < 80) {
                            System.out.println("Asistencia baja");
                            bajos++;
                        } else if (horas <= 160) {
                            System.out.println("Asistencia normal");
                            normales++;
                        } else {
                            System.out.println("Asistencia alta");
                            altos++;
                            if (horas > 200) {
                                System.out.println("Asistencia en exceso");
                                excesos++;
                            }
                        }
                    }
                    if (validosG > 0)
                        promG = sumaG / validosG;
                    else
                        promG = 0;
                    System.out.println("--- Informe parcial grupo " + i + " ---");
                    System.out.println("Validos: " + validosG);
                    System.out.println("Rechazados: " + rechazadosG);
                    System.out.println("Promedio: " + promG + " horas");
                    System.out.println("Mayor: " + mayorG + " horas");
                    System.out.println("Menor: " + menorG + " horas");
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
                System.out.println("-- Informe General --");
                System.out.println("Total procesado: " + (validos + rechazados));
                System.out.println("Validos: " + validos);
                System.out.println("Rechazados: " + rechazados);
                System.out.println("Promedio: " + promedio + " horas");
                System.out.println("Mayor: " + mayor + " horas");
                System.out.println("Menor: " + menor + " horas");
                if (validos > 0) {
                    System.out.println("Ausentes: " + ausentes + " (" + (ausentes * 100f / validos) + "%)");
                    System.out.println("Asistencia baja: " + bajos + " (" + (bajos * 100f / validos) + "%)");
                    System.out.println("Asistencia normal: " + normales + " (" + (normales * 100f / validos) + "%)");
                    System.out.println("Asistencia alta: " + altos + " (" + (altos * 100f / validos) + "%)");
                    System.out.println("Registros con exceso de horas: " + excesos);
                }
                System.out.println("Mejor grupo: " + mejorGrupo + " (promedio " + mejorProm + ")");
                System.out.println("Peor grupo: " + peorGrupo + " (promedio " + peorProm + ")");
                if (promedio < 80)
                    System.out.println("Clasificacion final: Baja");
                else if (promedio <= 160)
                    System.out.println("Clasificacion final: Normal");
                else
                    System.out.println("Clasificacion final: Alta");
                uValidos = validos;
                uRechazados = rechazados;
                uAusentes = ausentes;
                uBajos = bajos;
                uNormales = normales;
                uAltos = altos;
                uExcesos = excesos;
                uMejorGrupo = mejorGrupo;
                uPeorGrupo = peorGrupo;
                uPromedio = promedio;
                uMayor = mayor;
                uMenor = menor;
                uMejorProm = mejorProm;
                uPeorProm = peorProm;
                hayDatos = true;
            } else if (opcion == 2) {

                if (hayDatos) {
                    System.out.println("-- Informe General (ultimo) --");
                    System.out.println("Total procesado: " + (uValidos + uRechazados));
                    System.out.println("Validos: " + uValidos);
                    System.out.println("Rechazados: " + uRechazados);
                    System.out.println("Promedio: " + uPromedio + " horas");
                    System.out.println("Mayor: " + uMayor + " horas");
                    System.out.println("Menor: " + uMenor + " horas");
                    if (uValidos > 0) {
                        System.out.println("Ausentes: " + uAusentes + " (" + (uAusentes * 100f / uValidos) + "%)");
                        System.out.println("Asistencia baja: " + uBajos + " (" + (uBajos * 100f / uValidos) + "%)");
                        System.out.println("Asistencia normal: " + uNormales + " (" + (uNormales * 100f / uValidos) + "%)");
                        System.out.println("Asistencia alta: " + uAltos + " (" + (uAltos * 100f / uValidos) + "%)");
                        System.out.println("Registros con exceso de horas: " + uExcesos);
                    }
                    System.out.println("Mejor grupo: " + uMejorGrupo + " (promedio " + uMejorProm + ")");
                    System.out.println("Peor grupo: " + uPeorGrupo + " (promedio " + uPeorProm + ")");
                    if (uPromedio < 80)
                        System.out.println("Clasificacion final: Baja");
                    else if (uPromedio <= 160)
                        System.out.println("Clasificacion final: Normal");
                    else
                        System.out.println("Clasificacion final: Alta");
                } else {
                    System.out.println("Aun no hay datos procesados");
                }
            } else if (opcion != 3) {
                System.out.println("Opcion invalida");
            }
        } while (opcion != 3);
        System.out.println("Programa finalizado");
        sc.close();
    }
}
