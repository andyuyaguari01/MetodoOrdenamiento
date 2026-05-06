import java.util.Arrays;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int[] numeros = {12, -7, 25, 0, -15, 33, 19, -22, 5, 48, -3};
        int opcionMenu = 0;

        while (opcionMenu != 2) {
            System.out.println("\n1. Ordenar arreglo");
            System.out.println("2. Salir");
            System.out.print("Seleccione una opcion: ");

            while (!entrada.hasNextInt()) {
                entrada.next();
                System.out.print("Ingrese un numero valido: ");
            }
            opcionMenu = entrada.nextInt();

            if (opcionMenu == 1) {
                System.out.print("Insercion ascendente (true) o descendente (false): ");
                boolean ordenInsercion = leerBooleano(entrada);

                System.out.print("Shell ascendente (true) o descendente (false): ");
                boolean ordenShell = leerBooleano(entrada);

                Insercion.insercion(numeros.clone(), ordenInsercion);
                Shell.shell(numeros.clone(), ordenShell);

            } else if (opcionMenu != 2) {
                System.out.println("Opcion invalida");
            }
        }

        entrada.close();
    }

    public static boolean leerBooleano(Scanner entrada) {
        while (!entrada.hasNextBoolean()) {
            entrada.next();
            System.out.print("Ingrese solo true o false: ");
        }
        return entrada.nextBoolean();
    }

    public static void mostrar(int[] arreglo) {
        System.out.println(Arrays.toString(arreglo));
    }
}