import java.util.Scanner;

public class SumaArrays2 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

            System.out.println("Suma de 3 arreglos");
        int[] a = new int[3];
        int[] b = new int[3];
        int[] c = new int[3];

        System.out.println("Ingrese los valores del arreglo A:");
        for (int i = 0; i < 3; i++) {
            a[i] = scanner.nextInt();
        }

        System.out.println("Ingrese los valores del arreglo B:");
        for (int i = 0; i < 3; i++) {
            b[i] = scanner.nextInt();
        }

        for (int i = 0; i < 3; i++) {
            c[i] = a[i] + b[i];
        }

        System.out.println("\nResultado de la suma:");
        for (int i = 0; i < 3; i++) {
            System.out.println(c[i]);
        }

        scanner.close();
    }
}
