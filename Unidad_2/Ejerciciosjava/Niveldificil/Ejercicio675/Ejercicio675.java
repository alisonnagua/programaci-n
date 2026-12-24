/*Sistema para administrar entregas de diferentes repartidores
//Evaluar el cumplimiento de entregas con un módulo de control de operaciones consecutivas
//Programa debe administrar múltiples grupos organizados en grupos de 30 registros
//Valore permitidos (0-500)
//Informe parcial: totales, promedios, máximos, mínimos, porcentajes, clasificaciones, 
//registros rechazados y comparación de resultados entre grupos*/
package Ejercicios.Dificiles;

import java.util.Scanner;

public class Ejercicio675 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int grupos, paquetes, validos, rechazados, sobresalientes, opcion = 0;
        int mejorGrupo, peorGrupo, sinEntregas, bajos, medios, altos, mayor, menor;
        float suma, sumaG, promG, promedio, mejorProm, peorProm;
        boolean hayDatos = false;
        int uValidos = 0, uRechazados = 0, uSobresal = 0, uMejor = 0, uPeor = 0;
        int uSinEnt = 0, uBajos = 0, uMedios = 0, uAltos = 0, uMayor = 0, uMenor = 0;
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
                menor = 500;
                sobresalientes = 0;
                sinEntregas = 0;
                bajos = 0;
                medios = 0;
                altos = 0;
                mejorGrupo = 0;
                peorGrupo = 0;
                mejorProm = -1;
                peorProm = 501;
                System.out.println("Ingrese la cantidad de repartidores:");
                grupos = sc.nextInt();
                while (grupos < 1) {
                    System.out.println("Debe ser mayor a 0, ingrese de nuevo:");
                    grupos = sc.nextInt();
                }
                for (int i = 1; i <= grupos; i++) {
                    sumaG = 0;
                    int validosG = 0, rechazadosG = 0, mayorG = 0, menorG = 500;
                    for (int n = 1; n <= 30; n++) {
                        System.out.println("Repartidor " + i + ", registro " + n + " (paquetes):");
                        paquetes = sc.nextInt();
                        while (paquetes < 0 || paquetes > 500) {
                            rechazados++;
                            rechazadosG++;
                            System.out.println("El dato debe estar entre 0 y 500");
                            paquetes = sc.nextInt();
                        }
                        validos++;
                        validosG++;
                        suma += paquetes;
                        sumaG += paquetes;
                        if (paquetes > mayor)
                            mayor = paquetes;
                        if (paquetes < menor)
                            menor = paquetes;
                        if (paquetes > mayorG)
                            mayorG = paquetes;
                        if (paquetes < menorG)
                            menorG = paquetes;
                        if (paquetes == 0) {
                            System.out.println("Sin entregas");
                            sinEntregas++;
                        } else if (paquetes <= 100) {
                            System.out.println("Cumplimiento bajo");
                            bajos++;
                        } else if (paquetes <= 300) {
                            System.out.println("Cumplimiento medio");
                            medios++;
                        } else {
                            System.out.println("Cumplimiento alto");
                            altos++;
                            if (paquetes > 450) {
                                System.out.println("Cumplimiento en exceso");
                                sobresalientes++;
                            }
                        }
                    }

                    if (validosG > 0)
                        promG = sumaG / validosG;
                    else
                        promG = 0;
                    System.out.println("--- Informe parcial repartidor " + i + " ---");
                    System.out.println("Validos: " + validosG);
                    System.out.println("Rechazados: " + rechazadosG);
                    System.out.println("Promedio: " + promG + " paquetes");
                    System.out.println("Mayor: " + mayorG + " paquetes");
                    System.out.println("Menor: " + menorG + " paquetes");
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
                else if (promedio <= 300)
                    clasif = "Medio";
                else
                    clasif = "Alto";

                uValidos = validos;
                uRechazados = rechazados;
                uSobresal = sobresalientes;
                uMejor = mejorGrupo;
                uPeor = peorGrupo;
                uSinEnt = sinEntregas;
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
                System.out.println("Promedio: " + uProm + " paquetes");
                System.out.println("Mayor: " + uMayor + " paquetes");
                System.out.println("Menor: " + uMenor + " paquetes");
                if (uValidos > 0) {
                    System.out.println("Sin entregas: " + uSinEnt + " (" + (uSinEnt * 100f / uValidos) + "%)");
                    System.out.println("Cumplimiento bajo: " + uBajos + " (" + (uBajos * 100f / uValidos) + "%)");
                    System.out.println("Cumplimiento medio: " + uMedios + " (" + (uMedios * 100f / uValidos) + "%)");
                    System.out.println("Cumplimiento alto: " + uAltos + " (" + (uAltos * 100f / uValidos) + "%)");
                    System.out.println("Entregas sobresalientes: " + uSobresal);
                }
                System.out.println("Mejor repartidor: " + uMejor + " (promedio " + uMejorProm + ")");
                System.out.println("Peor repartidor: " + uPeor + " (promedio " + uPeorProm + ")");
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