package umg.tarea.structure_data_task_1;

import java.util.ArrayList;
import java.util.Arrays;

public class ArreglosInvestigacion {

    /*
     * 4.1 ¿Cómo se declara un arreglo en Java?
     * - Forma A: con tamaño fijo (valores por defecto)
     *      int[] numeros = new int[5];
     * - Forma B: inicialización directa con valores
     *      int[] valores = {1, 2, 3, 4, 5};
     * - Forma C: usando new con valores
     *      String[] nombres = new String[] {"Ana", "Luis"};
     *
     * 4.2 Métodos y utilidades (java.util.Arrays)
     * - Arrays.sort(arr)
     * - Arrays.binarySearch(arr, x)
     * - Arrays.copyOf(arr, n)
     * - Arrays.fill(arr, x)
     * - Arrays.equals(a, b)
     * Extras: Arrays.toString(arr), Arrays.stream(arr)
     *
     * 4.3 Recorridos
     * - for tradicional
     * - for-each
     * - streams
     *
     * 4.4 Arrays vs ArrayList
     * - Array: tamaño fijo, puede usar primitivos, más directo/rápido
     * - ArrayList: tamaño dinámico, usa wrappers (Integer), métodos add/remove/size
     */

    public static void main(String[] args) {

        // 4.1 Declaración e inicialización
        int[] numeros = new int[5];
        int[] valores = {5, 1, 4, 2, 3};
        String[] nombres = {"Ana", "Luis"};

        System.out.println("numeros (default): " + Arrays.toString(numeros));
        System.out.println("valores (original): " + Arrays.toString(valores));
        System.out.println("nombres: " + Arrays.toString(nombres));

        // 4.2 Métodos de Arrays
        Arrays.sort(valores);
        System.out.println("\nArrays.sort(valores): " + Arrays.toString(valores));

        int index4 = Arrays.binarySearch(valores, 4);
        System.out.println("Arrays.binarySearch(valores, 4): " + index4);

        int[] copiaMasGrande = Arrays.copyOf(valores, 7);
        System.out.println("Arrays.copyOf(valores, 7): " + Arrays.toString(copiaMasGrande));

        Arrays.fill(numeros, 9);
        System.out.println("Arrays.fill(numeros, 9): " + Arrays.toString(numeros));

        boolean iguales = Arrays.equals(valores, copiaMasGrande);
        System.out.println("Arrays.equals(valores, copiaMasGrande): " + iguales);

        System.out.print("Arrays.stream(valores): ");
        Arrays.stream(valores).forEach(v -> System.out.print(v + " "));
        System.out.println();

        // 4.3 Recorridos,
        System.out.println("\nFor tradicional:");
        for (int i = 0; i < valores.length; i++) {
            System.out.println("i=" + i + " -> " + valores[i]);
        }

        System.out.println("\nFor-each:");
        for (int v : valores) {
            System.out.println(v);
        }

        System.out.println("\nStream:");
        Arrays.stream(valores).forEach(System.out::println);

        // 4.4 ArrayList vs Array
        ArrayList<Integer> lista = new ArrayList<>();
        lista.add(10);
        lista.add(20);
        lista.add(30);
        lista.remove(1); // elimina el 20

        System.out.println("\nArrayList: " + lista + " size=" + lista.size());
    }
}
