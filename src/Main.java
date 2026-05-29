import java.util.*;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Enter the number of Employees: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Employee> employees = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.println("Enter the details of the Employee " + (i + 1));
            long id = 0;

            while (true) {
                try {
                    System.out.print("Enter Employee Id: ");
                    id = sc.nextLong();
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid input. Please enter a number.");
                    sc.nextLine(); // clear wrong input
                }
            }

            String name;

            while (true) {

                System.out.print("Enter Name: ");
                name = sc.next();

                if (name.trim().isEmpty()) {
                    System.out.println("Name cannot be empty. Please try again.");
                } else if (!name.matches("[a-zA-Z]+")) {
                    System.out.println("Name should contain only alphabets. Please try again.");
                } else {
                    break;
                }
            }
            String dept;
            while (true) {

                System.out.print("Enter Department: ");
                dept = sc.next();

                if (dept.trim().isEmpty()) {
                    System.out.println("Department cannot be empty. Please try again.");
                } else if (!dept.matches("[a-zA-Z]+")) {
                    System.out.println("Department should contain only alphabets. Please try again.");
                } else {
                    break;
                }
            }
            int salary = 0;

            while (true) {
                try {
                    System.out.print("Enter Salary: ");
                    salary = sc.nextInt();
                    break;
                } catch (Exception e) {
                    System.out.println("Invalid salary. Please enter a number.");
                    sc.nextLine();
                }
            }
            Employee emp = new Employee(id, name, dept, salary);
            employees.add(emp);
        }
        System.out.println("Employee List:");

        for (Employee e : employees) {
            System.out.println(e);
        }
        Employee highest = employees.stream().max(Comparator.comparing(Employee::getSalary)).get();

        System.out.println("Employee with Highest Salary:");
        System.out.println(highest);

        Map<String, List<Employee>> groupedEmployees =
                employees.stream().collect(Collectors.groupingBy(Employee::getDept));

        groupedEmployees.forEach((dept, empList) -> {
            System.out.println(dept + " : " + empList);
        });
        Map<String, Double> avgSalary =
                employees.stream().collect(Collectors.groupingBy(
                        Employee::getDept,
                        Collectors.averagingInt(Employee::getSalary)
                ));

        avgSalary.forEach((dept, avg) ->
                System.out.println(dept + " Average Salary: " + avg));
    }
}