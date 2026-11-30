
public class alReves {

    public static void mostrarArreglo(int[] numeros) {
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();
    }

    public static void invertirArreglo(int[] numeros) {
        int inicio = 0;
        int fin = numeros.length - 1;

        while (inicio < fin) {
            int auxiliar = numeros[inicio];
            numeros[inicio] = numeros[fin];
            numeros[fin] = auxiliar;

            inicio++;
            fin--;
        }
    }

    public static int buscarNumero(int[] numeros, int numero) {
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == numero) {
                return i + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {

        int[] numeros = {5, 12, 7, 20, 33, 8, 15, 27, 40, 3};

        System.out.println("Arreglo original:");
        mostrarArreglo(numeros);

        invertirArreglo(numeros);

        System.out.println("\nArreglo invertido:");
        mostrarArreglo(numeros);

        int resultado1 = buscarNumero(numeros, 20);
        int resultado2 = buscarNumero(numeros, 99);

        System.out.println("\nBusqueda del numero 20:");
        System.out.println("El 20 esta en la posicion: " + resultado1);

        System.out.println("\nBusqueda del numero 99:");
        System.out.println("El 99 no esta en el arreglo: " + resultado2);
    }
}
