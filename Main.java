import java.util.*;
import java.util.stream.*;

class Employee {
    String name;
    int age;
    double salary;

    Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " (Age: " + age + ", Salary: " + salary + ")";
    }
}

class Student {
    String name;
    double marks;

    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " - " + marks;
    }
}

class Product {
    String name;
    double price;
    String category;

    Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    @Override
    public String toString() {
        return name + " (" + category + ") - ₹" + price;
    }
}

public class Main {
    public static void main(String[] args) {
        // ------------------ Part A ------------------
        System.out.println("=== Part A: Sorting Employee Objects ===");
        List<Employee> employees = Arrays.asList(
            new Employee("Rohan", 25, 50000),
            new Employee("Aman", 30, 70000),
            new Employee("Priya", 22, 60000),
            new Employee("Neha", 28, 55000)
        );

        System.out.println("\nSort by Name:");
        employees.stream()
                 .sorted((e1, e2) -> e1.name.compareTo(e2.name))
                 .forEach(System.out::println);

        System.out.println("\nSort by Age:");
        employees.stream()
                 .sorted(Comparator.comparingInt(e -> e.age))
                 .forEach(System.out::println);

        System.out.println("\nSort by Salary (Descending):");
        employees.stream()
                 .sorted((e1, e2) -> Double.compare(e2.salary, e1.salary))
                 .forEach(System.out::println);

        // ------------------ Part B ------------------
        System.out.println("\n=== Part B: Filtering & Sorting Students ===");
        List<Student> students = Arrays.asList(
            new Student("Riya", 85),
            new Student("Karan", 72),
            new Student("Anjali", 90),
            new Student("Rahul", 65),
            new Student("Sneha", 78)
        );

        System.out.println("\nStudents scoring above 75% (sorted by marks):");
        students.stream()
                .filter(s -> s.marks > 75)
                .sorted(Comparator.comparingDouble(s -> s.marks))
                .map(s -> s.name + " - " + s.marks)
                .forEach(System.out::println);

        // ------------------ Part C ------------------
        System.out.println("\n=== Part C: Stream Operations on Products ===");
        List<Product> products = Arrays.asList(
            new Product("Laptop", 85000, "Electronics"),
            new Product("Mobile", 45000, "Electronics"),
            new Product("Shirt", 1500, "Clothing"),
            new Product("Jeans", 2500, "Clothing"),
            new Product("Book", 600, "Stationery"),
            new Product("Pen", 50, "Stationery")
        );

        System.out.println("\nGroup by Category:");
        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));
        grouped.forEach((cat, list) -> {
            System.out.println(cat + " → " + list);
        });

        System.out.println("\nMost Expensive Product in Each Category:");
        Map<String, Optional<Product>> maxByCategory = products.stream()
                .collect(Collectors.groupingBy(p -> p.category,
                        Collectors.maxBy(Comparator.comparingDouble(p -> p.price))));
        maxByCategory.forEach((cat, prod) -> 
            System.out.println(cat + " → " + prod.get())
        );

        double avgPrice = products.stream()
                .collect(Collectors.averagingDouble(p -> p.price));
        System.out.println("\nAverage Price of All Products: ₹" + avgPrice);
    }
}
