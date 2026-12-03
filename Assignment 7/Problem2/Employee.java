public class Employee {
  private String employeeName;
  private String employeeID;
  private double salary;

  public Employee() {
    this("Unknown", "000", 0);
  }

  public Employee(String employeeName, String employeeID, double salary) {
    this.employeeName = employeeName;
    this.employeeID = employeeID;
    this.salary = salary;
  }

  public String getEmployeeName() {
    return employeeName;
  }

  public String getEmployeeID() {
    return employeeID;
  }

  public double getSalary() {
    return salary;
  }

  public void increaseSalary(double percentage) {
    salary += salary * percentage / 100;
  }

  public boolean isHighSalary() {
    return salary > 10000;
  }
}
