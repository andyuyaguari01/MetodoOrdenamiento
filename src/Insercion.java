public class Insercion {
    public static void insercion(int[] arreglo, boolean ascendente) {
        int comparaciones = 0;
        int intercambios = 0;

        System.out.println("\nMetodo Insercion");
        App.mostrar(arreglo);

        for (int i = 1; i < arreglo.length; i++) {
            for (int j = i; j > 0; j--) {
                comparaciones++;

                boolean condicion = ascendente
                        ? (arreglo[j - 1] > arreglo[j])
                        : (arreglo[j - 1] < arreglo[j]);

                if (condicion) {
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j - 1];
                    arreglo[j - 1] = temp;
                    intercambios++;
                } else {
                    break;
                }

                App.mostrar(arreglo);
            }
        }

        System.out.println("Resultado final:");
        App.mostrar(arreglo);
        System.out.println("Comparaciones: " + comparaciones + " | Intercambios: " + intercambios);
    }
}
