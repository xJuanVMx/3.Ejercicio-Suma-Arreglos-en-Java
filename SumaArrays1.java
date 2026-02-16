import java.util.Scanner;

public class SumaArrays1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el tamaño de los arreglos: ");
        int n = scanner.nextInt();

        int[] a = new int[n];
        int[] b = new int[n];
        int[] c = new int[n];

        System.out.println("\nIngrese los valores del arreglo A:");
        for (int i = 0; i < a.length; i++) {
            System.out.print("A[" + i + "]: ");
            a[i] = scanner.nextInt();
        }

        System.out.println("\nIngrese los valores del arreglo B:");
        for (int i = 0; i < b.length; i++) {
            System.out.print("B[" + i + "]: ");
            b[i] = scanner.nextInt();
        }
        
        for (int i = 0; i < c.length; i++) {
            c[i] = a[i] + b[i];
        }


        System.out.println("\nResultado de la suma de los arreglos:");
        for (int i = 0; i < c.length; i++) {
            System.out.println("C[" + i + "] = " + c[i]);
        }

        scanner.close();
    }
}
