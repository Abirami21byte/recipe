import java.util.Scanner;
import java.util.Arrays;

public class ArrayProject {

    static int sum(int[] a) {
        int total = 0;
        for (int n : a)
            total += n;
        return total;
    }

    static double average(int[] a) {
        return (double) sum(a) / a.length;
    }

    static int largest(int[] a) {
        int max = a[0];
        for (int n : a)
            if (n > max)
                max = n;
        return max;
    }

    static int smallest(int[] a) {
        int min = a[0];
        for (int n : a)
            if (n < min)
                min = n;
        return min;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int size = sc.nextInt();

        if (size <= 0) {
            System.out.println("Empty list");
            return;
        }

        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter number: ");
            numbers[i] = sc.nextInt();
        }

        System.out.printf("%-15s %s%n", "Calculation", "Result");
        System.out.printf("%-15s %d%n", "Sum", sum(numbers));
        System.out.printf("%-15s %.2f%n", "Average", average(numbers));
        System.out.printf("%-15s %d%n", "Largest", largest(numbers));
        System.out.printf("%-15s %d%n", "Smallest", smallest(numbers));

        Arrays.sort(numbers);
        System.out.printf("%-15s %s%n", "Sorted", Arrays.toString(numbers));

        sc.close();
    }
}
