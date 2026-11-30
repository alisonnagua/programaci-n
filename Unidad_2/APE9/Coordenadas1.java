import java.util.Scanner;

public class Coordenadas1 {

    public float trasformarTextoNumero(String coordenada) {
        String num = "";

        for (int j = 0; j < coordenada.length(); j++) {
            if (Character.isDigit(coordenada.charAt(j)) || coordenada.charAt(j) == '.' || coordenada.charAt(j) == '-')
                num = num + coordenada.charAt(j);
        }
        return Float.parseFloat(num);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Coordenadas1 cp = new Coordenadas1();
        Double PI = 3.14159265359;

        while (true) {
            System.out.print("Ingrese (x, y) si desea cancelar escriba salir: ");
            String coordenada = sc.nextLine();

            if (coordenada.equals("salir"))
                break;

            float x = 0.0f;
            float y = 0.0f;
            String aux = "";

            for (int i = 0; i < coordenada.length(); i++) {
                if (coordenada.charAt(i) == ',') {
                    x = cp.trasformarTextoNumero(aux);
                    aux = "";
                } else {
                    aux = aux + coordenada.charAt(i);
                }
            }
            y = cp.trasformarTextoNumero(aux);

            // Tamaño
            double tam = Math.sqrt((x * x) + (y * y));

            // Rumbo
            double rumbo = Math.atan2(x < 0 ? -x : x, y < 0 ? -y : y) * (180.0 / PI);
            String ns = (y >= 0) ? "Norte" : "Sur";
            String eo = (x >= 0) ? "Este" : "Oeste";

            // Angulo polar
            double polar = Math.atan2(y, x) * (180.0 / PI);
            if (polar < 0)
                polar += 360;

            System.out.println("Cordenadas: (" + x + ", " + y + ")");
            System.out.printf("Tamaño: %.2f%n", tam);
            System.out.printf("Rumbo: %s-%.2f-%s%n", ns, rumbo, eo);
            System.out.printf("Angulo polar: %.2f%n", polar);
        }
        sc.close();
    }
}