package xtn.exercice.order.Exercice2.EmployesTypes;

import java.util.ArrayList;
import java.util.List;

/**
 * @author macbook
 **/
public class Staff {
    public final List<Employe> employees;

    public Staff() {
        this.employees = new ArrayList<>();
    }

    public void add(Employe employee) {
        employees.add(employee);
    }

    public void displaySalary() {
        System.out.println("This all Staff in the Company");
        for (Employe employee : employees) {
            System.out.println(" " + employee.toString() + " Salary: " + employee.calculateSalary()+ "$");
        }
    }

    public void displayAverageSalary(){
        int totalSalary = 0;
        int salary = employees.size();
        for (Employe employee : employees) {
            totalSalary += employee.calculateSalary();
        }
        System.out.println("Total Salary: " + (totalSalary / salary));
    }
}
