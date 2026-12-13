class Employee {
private double salary;

public void setSalary(double salary) {
    if (salary > 0) {
        this.salary = salary;
    }
}

public double getSalary() {
    return salary;
}
}

public class Question48 {
public static void main(String[] args) {
Employee employee = new Employee();

    employee.setSalary(3000);

    System.out.println("Salary = " + employee.getSalary());
}
}