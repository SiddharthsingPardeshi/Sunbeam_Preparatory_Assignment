import java.util.Arrays;
import java.util.Scanner;

class StudentNames {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students (max 10): ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] names = new String[n];

        // Accept names
        for (int i = 0; i < n; i++) {
            System.out.print("Enter student name: ");
            names[i] = sc.nextLine();
        }

        // Sort names alphabetically
        Arrays.sort(names);

        // Display sorted names
        System.out.println("\nNames in alphabetical order:");
        for (String name : names) {
            System.out.println(name);
        }

        sc.close();
    }
}