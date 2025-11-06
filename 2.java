import java.io.*;
import java.util.*;

// Serializable Student class (Part b)
class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    int studentID;
    String name;
    String grade;

    Student(int studentID, String name, String grade) {
        this.studentID = studentID;
        this.name = name;
        this.grade = grade;
    }

    void display() {
        System.out.println("Student ID: " + studentID);
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
    }
}

// Serializable Employee class (Part c)
class Employee implements Serializable {
    private static final long serialVersionUID = 1L;
    int id;
    String name;
    String designation;
    double salary;

    Employee(int id, String name, String designation, double salary) {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Designation: " + designation + ", Salary: " + salary;
    }
}

public class MainProgram {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\n==============================");
            System.out.println(" JAVA PROGRAM MENU ");
            System.out.println("==============================");
            System.out.println("1. Sum of Integers Using Autoboxing/Unboxing");
            System.out.println("2. Serialize and Deserialize Student Object");
            System.out.println("3. Employee Management System (File Handling)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    sumUsingAutoboxing(sc);
                    break;
                case 2:
                    handleStudentSerialization(sc);
                    break;
                case 3:
                    employeeManagementSystem(sc);
                    break;
                case 4:
                    exit = true;
                    System.out.println("Exiting program... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }

    // Part (a) — Autoboxing and Unboxing
    private static void sumUsingAutoboxing(Scanner sc) {
        ArrayList<Integer> numbers = new ArrayList<>();
        System.out.println("Enter integers separated by spaces:");
        String input = sc.nextLine();
        String[] parts = input.split("\\s+");

        for (String s : parts) {
            Integer num = Integer.parseInt(s); // autoboxing
            numbers.add(num);
        }

        int sum = 0;
        for (Integer i : numbers) {
            sum += i; // unboxing
        }

        System.out.println("Sum of integers: " + sum);
    }

    // Part (b) — Serialization and Deserialization
    private static void handleStudentSerialization(Scanner sc) {
        try {
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Student Grade: ");
            String grade = sc.nextLine();

            Student student = new Student(id, name, grade);

            // Serialization
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student.dat"));
            oos.writeObject(student);
            oos.close();
            System.out.println("Student object serialized to 'student.dat'");

            // Deserialization
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream("student.dat"));
            Student deserializedStudent = (Student) ois.readObject();
            ois.close();

            System.out.println("\nDeserialized Student Data:");
            deserializedStudent.display();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Part (c) — Employee Management System
    private static void employeeManagementSystem(Scanner sc) {
        String fileName = "employees.dat";
        boolean back = false;

        while (!back) {
            System.out.println("\n--- Employee Management Menu ---");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Back to Main Menu");
            System.out.print("Enter your choice: ");
            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    addEmployee(sc, fileName);
                    break;
                case 2:
                    displayEmployees(fileName);
                    break;
                case 3:
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void addEmployee(Scanner sc, String fileName) {
        try {
            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Designation: ");
            String designation = sc.nextLine();
            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();

            Employee emp = new Employee(id, name, designation, salary);

            ArrayList<Employee> employees = new ArrayList<>();
            File file = new File(fileName);
            if (file.exists()) {
                try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                    employees = (ArrayList<Employee>) ois.readObject();
                } catch (EOFException ignored) {}
            }

            employees.add(emp);

            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
                oos.writeObject(employees);
            }

            System.out.println("Employee added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void displayEmployees(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("No employee records found.");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            ArrayList<Employee> employees = (ArrayList<Employee>) ois.readObject();
            System.out.println("\n--- Employee Records ---");
            for (Employee e : employees) {
                System.out.println(e);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
