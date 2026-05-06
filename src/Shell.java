public class Shell {
    public static void shell(int[] arreglo, boolean ascendente) {
        int comparaciones = 0;
        int intercambios = 0;

        System.out.println("\nMetodo Shell");
        App.mostrar(arreglo);

        for (int salto = arreglo.length / 2; salto > 0; salto /= 2) {
            for (int i = salto; i < arreglo.length; i++) {
                for (int j = i; j >= salto; j -= salto) {
                    comparaciones++;

                    boolean condicion = ascendente
                            ? (arreglo[j - salto] > arreglo[j])
                            : (arreglo[j - salto] < arreglo[j]);

                    if (condicion) {
                        int temp = arreglo[j];
                        arreglo[j] = arreglo[j - salto];
                        arreglo[j - salto] = temp;
                        intercambios++;
                    } else {
                        break;
                    }

                    App.mostrar(arreglo);
                }
            }
        }

        System.out.println("Resultado final:");
        App.mostrar(arreglo);
        System.out.println("Comparaciones: " + comparaciones + " | Intercambios: " + intercambios);
    }
}
