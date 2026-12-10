import java.util.Scanner;

public class Cafeteria {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cantidad_prod, tipo_prod, cantidad_clientes;
        float cafe = 1.50f, sandwich = 2.50f, jugo_natural = 2.00f, total_venta = 0;
        String nombre_cliente;

        System.out.println("Ingrese la cantidad de clientes a atender: ");
        cantidad_clientes = sc.nextInt();

        while (cantidad_clientes < 1) {
            System.out.println("Debe haber al menos un cliente, ingrese de nuevo.");
            cantidad_clientes = sc.nextInt();
        }
        for (int i = 0; i < cantidad_clientes; i++) {
            System.out.println("Ingrese el nombre del cliente: ");
            nombre_cliente = sc.next();

            System.out.println("Ingrese el tipo de producto (1 = Cafe, 2 = Sandwich, 3 = Jugo natural): ");
            tipo_prod = sc.nextInt();
            while (tipo_prod < 1 || tipo_prod > 3) {
                System.out.println("Opcion invalida, ingrese de nuevo: ");
                System.out.println("(1 = Cafe, 2 = Sandwich, 3 = Jugo natural): ");
                tipo_prod = sc.nextInt();
            }
            System.out.println("Ingrese la cantidad de productos que desea comprar: ");
            cantidad_prod = sc.nextInt();
            switch (tipo_prod) {
                case 1:
                    total_venta += cantidad_prod * cafe;
                    System.out.println(nombre_cliente + " el valor a pagar por " + cantidad_prod + " Cafe(s) es: $"
                            + (cantidad_prod * cafe));
                    break;
                case 2:
                    total_venta += cantidad_prod * sandwich;
                    System.out.println(nombre_cliente + " el valor a pagar por " + cantidad_prod + " Sandwich(es) es: $"
                            + (cantidad_prod * sandwich));
                    break;
                case 3:
                    total_venta += cantidad_prod * jugo_natural;
                    System.out.println(nombre_cliente + " el valor a pagar por " + cantidad_prod
                            + " Jugo(s) natural(es) es: $" + (cantidad_prod * jugo_natural));
                    break;
            }
        }
        System.out.println("El total de todas las ventas es: $" + total_venta);
        sc.close();
    }
}
