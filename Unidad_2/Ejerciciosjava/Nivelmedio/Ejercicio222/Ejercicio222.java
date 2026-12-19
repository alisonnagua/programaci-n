//Sistema para administrar registros de asistencia 
//diferentes trabajadores
//Solicitar la cantidad de trabajadores 
//Registrar grupos de 30 registros
//Datos ingresados se encuentren entre 0 y 240 
//Presente Total procesado, cantidad de registros válidos, 
//Cantidad de registros rechazados, promedio, mayor valor, menor valor 
//Clasificación final
package Ejercicios.Medios;
import java.util.Scanner;
public class Ejercicio222 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int trabajadores, validos, rechazados, lop = 0;
        float cantidad_horas, suma, sumaT, mayor, menor, prom;
        do {
            validos = 0;
            rechazados = 0;
            suma = 0;
            mayor = 0;
            menor = 240;
            System.out.println("Ingrese la cantidad de trabajadores:");
            trabajadores = sc.nextInt();
            while (trabajadores < 1) {
                System.out.println("Debe ser mayor a 0, ingrese de nuevo:");
                trabajadores = sc.nextInt();
            }
            for (int i = 1; i <= trabajadores; i++) {
                sumaT = 0;
                for (int r = 1; r <= 30; r++) {
                    System.out.println("Trabajador " + i + ", registro " + r + ":");
                    cantidad_horas = sc.nextFloat();
                    while (cantidad_horas < 0 || cantidad_horas > 240) {
                        rechazados++;
                        System.out.println("El dato debe estar entre 0 y 240");
                        cantidad_horas = sc.nextFloat();
                    }
                    validos++;
                    suma += cantidad_horas;
                    sumaT += cantidad_horas;
                    if (cantidad_horas > mayor)
                        mayor = cantidad_horas;
                    if (cantidad_horas < menor)
                        menor = cantidad_horas;
                    if (cantidad_horas == 0)
                        System.out.println("Ausente");
                    else if (cantidad_horas < 80)
                        System.out.println("Asistencia baja");
                    else if (cantidad_horas <= 160)
                        System.out.println("Asistencia normal");
                    else {
                        System.out.println("Asistencia alta");
                        if (cantidad_horas > 200)
                            System.out.println("Exceso de horas");
                    }
                }
                System.out.println("Trabajador " + i + " - promedio: " + sumaT / 30 + " horas");
            }
            prom = suma / validos;
            if (prom < 80)
                System.out.println("Clasificacion final: Baja");
            else if (prom <= 160)
                System.out.println("Clasificacion final: Normal");
            else
                System.out.println("Clasificacion final: Alta");
            // Salida
            System.out.println("Total procesado: " + (validos + rechazados));
            System.out.println("Validos: " + validos);
            System.out.println("Rechazados: " + rechazados);
            System.out.println("Mayor: " + mayor + "horas");
            System.out.println("Menor: " + menor + "horas");
            System.out.println("Ingrese 0 para continuar o otro numero para salir");
            lop = sc.nextInt();
        } while (lop == 0);
        sc.close();
    }
}