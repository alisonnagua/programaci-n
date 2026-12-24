/*Sistema integral para administrar evaluaciones de diferentes participantes
Medir el progreso de aprendizaje con un módulo de control de operaciones consecutivas
Programa debe administrar múltiples grupos organizados en grupos de 30 registros 
Cada grupo tendrá registros individuales y almacenar información al nivel alcanzado
Los valores permitidos entre (0 y 100) Se deben validar todos los datos
Informe general con totales, promedios, máximos, mínimos, porcentajes, clasificaciones, 
registros rechazados y comparación de resultados entre grupos*/
package Ejercicios.Dificiles;

import java.util.Scanner;

public class Ejercicio674 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int grupos, validos, rechazados, perfectos, opcion = 0;
        int mejorGrupo, peorGrupo, insuficientes, basicos, intermedios, avanzados;
        float puntos, suma, sumaG, mayor, menor, promG, promedio;
        float mejorProm, peorProm;

        boolean hayDatos = false;
        int uValidos = 0, uRechazados = 0, uPerfectos = 0, uMejor = 0, uPeor = 0;
        int uInsuf = 0, uBasicos = 0, uInter = 0, uAvanz = 0;
        float uProm = 0, uMayor = 0, uMenor = 0, uMejorProm = 0, uPeorProm = 0;
        String uClasif = "";
        // Proceso
        do {
            System.out.println("-- MENU --");
            System.out.println("1. Nuevos datos");
            System.out.println("2. Consultar ultimo informe");
            System.out.println("3. Salir");
            opcion = sc.nextInt();
            if (opcion == 1) {
                validos = 0;
                rechazados = 0;
                suma = 0;
                mayor = 0;
                menor = 100;
                perfectos = 0;
                insuficientes = 0;
                basicos = 0;
                intermedios = 0;
                avanzados = 0;
                mejorGrupo = 0;
                peorGrupo = 0;
                mejorProm = -1;
                peorProm = 101;
                // Entrada
                System.out.println("Ingrese la cantidad de participantes:");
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
                        System.out.println("Participante " + i + ", registro " + n + " (puntos):");
                        puntos = sc.nextFloat();
                        while (puntos < 0 || puntos > 100) {
                            rechazados++;
                            rechazadosG++;
                            System.out.println("El dato debe estar entre 0 y 100");
                            puntos = sc.nextFloat();
                        }
                        validos++;
                        validosG++;
                        suma += puntos;
                        sumaG += puntos;
                        if (puntos > mayor)
                            mayor = puntos;
                        if (puntos < menor)
                            menor = puntos;
                        if (puntos > mayorG)
                            mayorG = puntos;
                        if (puntos < menorG)
                            menorG = puntos;
                        if (puntos < 50) {
                            System.out.println("Nivel insuficiente");
                            insuficientes++;
                        } else if (puntos < 70) {
                            System.out.println("Nivel basico");
                            basicos++;
                        } else if (puntos < 90) {
                            System.out.println("Nivel intermedio");
                            intermedios++;
                        } else {
                            System.out.println("Nivel avanzado");
                            avanzados++;
                            if (puntos == 100) {
                                System.out.println("Puntaje perfecto");
                                perfectos++;
                            }
                        }
                    }
                    if (validosG > 0)
                        promG = sumaG / validosG;
                    else
                        promG = 0;
                    System.out.println("--- Informe parcial participante " + i + " ---");
                    System.out.println("Validos: " + validosG);
                    System.out.println("Rechazados: " + rechazadosG);
                    System.out.println("Promedio: " + promG + " puntos");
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
                if (promedio < 50)
                    clasif = "Insuficiente";
                else if (promedio < 70)
                    clasif = "Basico";
                else if (promedio < 90)
                    clasif = "Intermedio";
                else
                    clasif = "Avanzado";
                
                uValidos = validos;
                uRechazados = rechazados;
                uPerfectos = perfectos;
                uMejor = mejorGrupo;
                uPeor = peorGrupo;
                uInsuf = insuficientes;
                uBasicos = basicos;
                uInter = intermedios;
                uAvanz = avanzados;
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
                    System.out.println("Nivel insuficiente: " + uInsuf + " (" + (uInsuf * 100f / uValidos) + "%)");
                    System.out.println("Nivel basico: " + uBasicos + " (" + (uBasicos * 100f / uValidos) + "%)");
                    System.out.println("Nivel intermedio: " + uInter + " (" + (uInter * 100f / uValidos) + "%)");
                    System.out.println("Nivel avanzado: " + uAvanz + " (" + (uAvanz * 100f / uValidos) + "%)");
                    System.out.println("Puntajes perfectos: " + uPerfectos);
                }
                System.out.println("Mejor participante: " + uMejor + " (promedio " + uMejorProm + ")");
                System.out.println("Peor participante: " + uPeor + " (promedio " + uPeorProm + ")");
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