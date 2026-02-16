import java.util.Scanner;

public class SumaArrays3 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] a = new int[3];
        int[] b = new int[3];
        int sumaTotal = 0;

        System.out.println("Ingrese los valores del arreglo A:");
        for (int i = 0; i < 3; i++) {
            a[i] = scanner.nextInt();
        }

        System.out.println("Ingrese los valores del arreglo B:");
        for (int i = 0; i < 3; i++) {
            b[i] = scanner.nextInt();
        }

        for (int i = 0; i < 3; i++) {
            sumaTotal += a[i] + b[i];
        }

        System.out.println("\nSuma total de ambos arreglos: " + sumaTotal);

        scanner.close();
    }
}
