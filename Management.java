
import java.util.*;

// Interface
interface EmployeeInfo
{
    void display();
    double getSalary();
}

// Parent class
class Details
{
    String name;

    void getName()
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee Name: ");
        name = sc.next();
    }
}

// Child class using inheritance
class Employee extends Details implements EmployeeInfo
{
    int epyId;
    double salary;

    // Method to take employee details
    void getDetails()
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee ID: ");
        epyId = sc.nextInt();

        getName();

        System.out.print("Enter Salary: ");
        salary = sc.nextDouble();
    }

    // Method to display details
    public void display()
    {
        System.out.println("Employee ID: " + epyId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    // Method to get salary
    public double getSalary()
    {
        return salary;
    }
}

// Main class
public class Management
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        Employee epy[] = new Employee[n];

        // Taking employee details
        for(int i = 0; i < n; i++)
        {
            epy[i] = new Employee();

            System.out.println("\nEnter details of Employee " + (i+1));
            epy[i].getDetails();
        }

        double total = 0;

        // Displaying employee details
        System.out.println("\n--- Employee Details ---");

        for(int i = 0; i < n; i++)
        {
            epy[i].display();
            total = total + epy[i].getSalary();
            System.out.println();
        }

        // Calculating average salary
        double average = total / n;

        System.out.println("Total Salary: " + total);
        System.out.println("Average Salary: " + average);

    }
}
