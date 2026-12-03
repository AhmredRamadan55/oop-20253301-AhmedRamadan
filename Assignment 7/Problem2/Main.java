import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    System.out.print("Number of employees: ");
    int n = in.nextInt();
    in.nextLine();
    if (n <= 0) {
      System.out.println("The number must be positive.");
      return;
    }
    Employee[] employees = new Employee[n];
    for (int i = 0; i < n; i++) {
      System.out.println("Employee " + i);
      System.out.print("Name: ");
      String name = in.nextLine();
      System.out.print("ID: ");
      String id = in.nextLine();
      System.out.print("Salary: ");
      double salary = in.nextDouble();
      in.nextLine();
      employees[i] = new Employee(name, id, salary);
    }
    System.out.print("Employee index (0 to " + (n - 1) + "): ");
    int index = in.nextInt();
    if (index < 0 || index >= n) {
      System.out.println("Invalid index.");
      return;
    }
    System.out.print("Increase percentage: ");
    double percentage = in.nextDouble();
    if (percentage < 0) {
      System.out.println("The percentage must not be negative.");
      return;
    }
    employees[index].increaseSalary(percentage);
    for (int i = 0; i < n; i++) {
      System.out.println("Name: " + employees[i].getEmployeeName()
          + ", ID: " + employees[i].getEmployeeID()
          + ", Salary: " + employees[i].getSalary()
          + ", High salary: " + employees[i].isHighSalary());
    }
  }
}
