import java.util.Scanner;

class Employee {
    String name;
    double basicSalary;

    Employee(String name, double basicSalary) {
        this.name = name;
        this.basicSalary = basicSalary;
    }
    double calculateSalary() {
        return basicSalary;
    }

    void displaySalary() {
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}

class Manager extends Employee {
    Manager(String name, double basicSalary) {
        super(name, basicSalary);
    }

    double calculateSalary() {
        return basicSalary + 10000;
    }
}

class Developer extends Employee {
    Developer(String name, double basicSalary) {
        super(name, basicSalary);
    }
    double calculateSalary() {
        return basicSalary + 5000;
    }
}

class Intern extends Employee {
    Intern(String name, double basicSalary) {
        super(name, basicSalary);
    }
    double calculateSalary() {
        return basicSalary + 2000;
    }
}

class EmployeeDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter employee name: ");
        String name = sc.nextLine();
        System.out.print("Enter basic salary: ");
        double salary = sc.nextDouble();

        System.out.println("\n1. Manager");
        System.out.println("2. Developer");
        System.out.println("3. Intern");

        System.out.print("Enter employee type: ");
        int choice = sc.nextInt();

        Employee emp;

        if (choice == 1) {
            emp = new Manager(name, salary);
        }
        else if (choice == 2) {
            emp = new Developer(name, salary);
        }
        else if (choice == 3) {
            emp = new Intern(name, salary);
        }
        else {
            System.out.println("Invalid employee type.");
            return;
        }
        System.out.println("\nEmployee Salary Details");
        emp.displaySalary();
    }
}