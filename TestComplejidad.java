import java.util.Arrays;

public class TestComplejidad {
    public static void main(String[] args) {
        int[] array = {5, 2, 8, 1, 9, 3};
        int objetivo = 8;

        long inicio, fin;

        inicio = System.nanoTime();
        int suma = ComplejidadTemporal.sumaLineal(array);
        fin = System.nanoTime();
        System.out.println("Suma lineal: " + suma + " - Tiempo: " + (fin - inicio) + " ns");

        inicio = System.nanoTime();
        int indiceBinario = ComplejidadTemporal.busquedaBinaria(Arrays.copyOf(array, array.length), objetivo);
        fin = System.nanoTime();
        System.out.println("Búsqueda binaria: " + indiceBinario + " - Tiempo: " + (fin - inicio) + " ns");

        int n = 10;

        inicio = System.nanoTime();
        int fibIter = EficienciaAlgoritmos.Fibonacci.fibIterativo(n);
        fin = System.nanoTime();
        System.out.println("Fibonacci iterativo: " + fibIter + " - Tiempo: " + (fin - inicio) + " ns");

        inicio = System.nanoTime();
        int fibMemo = EficienciaAlgoritmos.Fibonacci.fibMemoization(n);
        fin = System.nanoTime();
        System.out.println("Fibonacci memoization: " + fibMemo + " - Tiempo: " + (fin - inicio) + " ns");

        if (n <= 10) {
            inicio = System.nanoTime();
            int fibExp = EficienciaAlgoritmos.Fibonacci.fibExponencial(n);
            fin = System.nanoTime();
            System.out.println("Fibonacci exponencial: " + fibExp + " - Tiempo: " + (fin - inicio) + " ns");
        }

        EficienciaAlgoritmos.AnalisisCasos.algoritmoAdaptativo(array);
    }
}