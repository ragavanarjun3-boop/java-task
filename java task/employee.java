import java.util.Scanner;
class Employee {
private final String name;
private final String id;
private final double basicSalary;
Employee(String name, String id, double salary) {
    this.name = name;
    this.id = id;
    this.basicSalary = salary;
}

String getName() {
    return name;
}

String getId() {
    return id;
}

double getBasicSalary() {
    return basicSalary;
}

double calculateSalary() {
    return basicSalary;
}

}
class Developer extends Employee {
protected final double allowance;
Developer(String name, String id, double salary, double allowance) {
    super(name, id, salary);
    this.allowance = allowance;
}

@Override
double calculateSalary() {
    return getBasicSalary() + allowance;
}

}
class JavaDeveloper extends Developer {
private final String skill;
private final double bonus;
JavaDeveloper(String name, String id, double salary, double allowance,
              String skill, double bonus) {
    super(name, id, salary, allowance);
    this.skill = skill;
    this.bonus = bonus;
}

void display() {
    System.out.println("Employee Name: " + getName());
    System.out.println("Employee ID: " + getId());
    System.out.println("Role: Java Developer");
    System.out.println("Basic Salary: " + (int) getBasicSalary());
    System.out.println("Technical Allowance: " + (int) allowance);
    System.out.println("Skill Level: " + skill);
    System.out.println("Java Bonus: " + (int) bonus);
    System.out.println("Total Salary: " + (int) (calculateSalary() + bonus));
}

}
class PythonDeveloper extends Developer {
private final double bonus;
PythonDeveloper(String name, String id, double salary, double allowance,
                double bonus) {
    super(name, id, salary, allowance);
    this.bonus = bonus;
}

void display() {
    System.out.println("Employee Name: " + getName());
    System.out.println("Employee ID: " + getId());
    System.out.println("Role: Python Developer");
    System.out.println("Basic Salary: " + (int) getBasicSalary());
    System.out.println("Technical Allowance: " + (int) allowance);
    System.out.println("Python Bonus: " + (int) bonus);
    System.out.println("Total Salary: " + (int) (calculateSalary() + bonus));
}

}
class Manager extends Employee {
private final double managementAllowance;
Manager(String name, String id, double salary, double allowance) {
    super(name, id, salary);
    this.managementAllowance = allowance;
}

void display() {
    System.out.println("Employee Name: " + getName());
    System.out.println("Employee ID: " + getId());
    System.out.println("Role: Manager");
    System.out.println("Basic Salary: " + (int) getBasicSalary());
    System.out.println("Management Allowance: " + (int) managementAllowance);
    System.out.println("Total Salary: "
            + (int) (getBasicSalary() + managementAllowance));
}

}
public class EmployeeSalary {
private static double readDouble(Scanner sc) {
return Double.parseDouble(sc.nextLine().trim());
}
public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
        String role = sc.nextLine().trim();

        if (role.equalsIgnoreCase("JavaDeveloper")) {
            String name = sc.nextLine().trim();
            String id = sc.nextLine().trim();
            double salary = readDouble(sc);
            double allowance = readDouble(sc);
            String skill = sc.nextLine().trim();
            double bonus = readDouble(sc);

            if (name.isEmpty() || id.isEmpty() || skill.isEmpty()
                    || salary < 10000 || salary > 500000
                    || allowance < 0 || bonus < 0 || bonus > 50000) {
                System.out.println("Invalid Input");
            } else {
                new JavaDeveloper(name, id, salary, allowance, skill, bonus)
                        .display();
            }

        } else if (role.equalsIgnoreCase("PythonDeveloper")) {
            String name = sc.nextLine().trim();
            String id = sc.nextLine().trim();
            double salary = readDouble(sc);
            double allowance = readDouble(sc);
            double bonus = readDouble(sc);

            if (name.isEmpty() || id.isEmpty()
                    || salary < 10000 || salary > 500000
                    || allowance < 0 || bonus < 0 || bonus > 50000) {
                System.out.println("Invalid Input");
            } else {
                new PythonDeveloper(name, id, salary, allowance, bonus)
                        .display();
            }

        } else if (role.equalsIgnoreCase("Manager")) {
            String name = sc.nextLine().trim();
            String id = sc.nextLine().trim();
            double salary = readDouble(sc);
            double allowance = readDouble(sc);

            if (name.isEmpty() || id.isEmpty()
                    || salary < 10000 || salary > 500000
                    || allowance < 0) {
                System.out.println("Invalid Input");
            } else {
                new Manager(name, id, salary, allowance).display();
            }

        } else {
            System.out.println("Invalid Role");
        }
    } catch (NumberFormatException | java.util.NoSuchElementException e) {
        System.out.println("Invalid Input");
    }
}

}