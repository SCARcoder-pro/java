import java.util.Scanner;

public class array2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter the size of the array: ");
        n = sc.nextInt();

        int[] arr = new int[n];
        int[] inverse = new int[n];

        System.out.println("Enter the elements of the array: ");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            inverse[arr[i]] = i;
        }

        System.out.println("The inverse of the array is: ");
        for (int i = 0; i < n; i++) {
            System.out.print(inverse[i] + " ");
        }
        sc.close();
    }
}