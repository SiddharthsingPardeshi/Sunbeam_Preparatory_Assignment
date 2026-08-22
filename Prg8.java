import java.util.Scanner;

class Student {
    String name;
    String rollNo;
    int marks;

    void accept() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        name = sc.nextLine();

        System.out.print("Enter roll number: ");
        rollNo = sc.nextLine();

        System.out.print("Enter total marks: ");
        marks = sc.nextInt();
    }

    void display() {
        System.out.println("\nStudent Details:");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Total Marks: " + marks);
    }
}
    class Main {
    public static void main(String[] args) {
        Student s = new Student();

        s.accept();
        s.display();
    }
}