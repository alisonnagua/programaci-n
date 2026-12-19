/*Sistema integral para administrar transacciones de diferentes clientes
Validar operaciones financieras con un módulo de cálculo de promedios parciales
Programa debe administrar múltiples grupos organizados en grupos de 30 registros
Valores permitidos estarán comprendidos entre 0 y 10000. Se deben validar todos los datos 
Informe general con totales, promedios, máximos, mínimos, porcentajes, clasificaciones, 
registros rechazados y comparación de resultados entre grupos */
package Ejercicios.Dificiles;

import java.util.Scanner;

public class Ejercicio679 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int grupos, validos, rechazados, preferenciales, opcion = 0;
        int mejorGrupo, peorGrupo, sinFondos, bajos, medios, altos;
        float saldo, suma, sumaG, mayor, menor, promG, promedio;
        float mejorProm, peorProm;

        boolean hayDatos = false;
        int uValidos = 0, uRechazados = 0, uPref = 0, uMejor = 0, uPeor = 0;
        int uSinFondos = 0, uBajos = 0, uMedios = 0, uAltos = 0;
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
                menor = 10000;
                preferenciales = 0;
                sinFondos = 0;
                bajos = 0;
                medios = 0;
                altos = 0;
                mejorGrupo = 0;
                peorGrupo = 0;
                mejorProm = -1;
                peorProm = 10001;
                System.out.println("Ingrese la cantidad de clientes:");
                grupos = sc.nextInt();
                while (grupos < 1) {
                    System.out.println("Debe ser mayor a 0, ingrese de nuevo:");
                    grupos = sc.nextInt();
                }
                for (int i = 1; i <= grupos; i++) {
                    sumaG = 0;
                    int validosG = 0, rechazadosG = 0;
                    float mayorG = 0, menorG = 10000;
                    for (int n = 1; n <= 30; n++) {
                        System.out.println("Cliente " + i + ", registro " + n + " (dolares):");
                        saldo = sc.nextFloat();
                        while (saldo < 0 || saldo > 10000) {
                            rechazados++;
                            rechazadosG++;
                            System.out.println("El dato debe estar entre 0 y 10000");
                            saldo = sc.nextFloat();
                        }
                        validos++;
                        validosG++;
                        suma += saldo;
                        sumaG += saldo;
                        if (saldo > mayor)
                            mayor = saldo;
                        if (saldo < menor)
                            menor = saldo;
                        if (saldo > mayorG)
                            mayorG = saldo;
                        if (saldo < menorG)
                            menorG = saldo;
                        if (saldo == 0) {
                            System.out.println("Cuenta sin fondos");
                            sinFondos++;
                        } else if (saldo <= 1000) {
                            System.out.println("Saldo bajo");
                            bajos++;
                        } else if (saldo <= 5000) {
                            System.out.println("Saldo medio");
                            medios++;
                        } else {
                            System.out.println("Saldo alto");
                            altos++;
                            if (saldo > 9000) {
                                System.out.println("Cliente preferencial");
                                preferenciales++;
                            }
                        }
                    }

                    if (validosG > 0)
                        promG = sumaG / validosG;
                    else
                        promG = 0;
                    System.out.println("--- Informe parcial cliente " + i + " ---");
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
                // Informe general
                if (validos > 0)
                    promedio = suma / validos;
                else
                    promedio = 0;
                String clasif;
                if (promedio <= 1000)
                    clasif = "Bajo";
                else if (promedio <= 5000)
                    clasif = "Medio";
                else
                    clasif = "Alto";

                uValidos = validos;
                uRechazados = rechazados;
                uPref = preferenciales;
                uMejor = mejorGrupo;
                uPeor = peorGrupo;
                uSinFondos = sinFondos;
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
                System.out.println("Promedio: " + uProm + " dolares");
                System.out.println("Mayor: " + uMayor + " dolares");
                System.out.println("Menor: " + uMenor + " dolares");
                if (uValidos > 0) {
                    System.out.println(
                            "Cuentas sin fondos: " + uSinFondos + " (" + (uSinFondos * 100f / uValidos) + "%)");
                    System.out.println("Saldo bajo: " + uBajos + " (" + (uBajos * 100f / uValidos) + "%)");
                    System.out.println("Saldo medio: " + uMedios + " (" + (uMedios * 100f / uValidos) + "%)");
                    System.out.println("Saldo alto: " + uAltos + " (" + (uAltos * 100f / uValidos) + "%)");
                    System.out.println("Clientes preferenciales: " + uPref);
                }
                System.out.println("Mejor cliente: " + uMejor + " (promedio " + uMejorProm + ")");
                System.out.println("Peor cliente: " + uPeor + " (promedio " + uPeorProm + ")");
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
