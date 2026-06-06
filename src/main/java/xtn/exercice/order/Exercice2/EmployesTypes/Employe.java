package xtn.exercice.order.Exercice2.EmployesTypes;
import java.util.ArrayList;
import java.util.List;

import java.util.Date;

/**
 * @author macbook
 **/
abstract public class Employe {
    private String name;
    private String LastName;
    private Gender gender;
    private TypeEmployee  type;
    private String startDate;
    private int Salary;
    public final List<Invoice>  invoices;

    public Employe(String name, String LastName,Gender gender, String startDate, int Salary, TypeEmployee  type) {
        this.name = name;
        this.LastName = LastName;
        this.gender = gender;
        this.type = type;
        this.startDate = startDate;
        this.Salary = Salary;
        this.invoices = new ArrayList<>();
    }

    public abstract double calculateSalary();

    public int getSalary() {
        return Salary;
    }

    public void setSalary(int salary) {
        Salary = salary;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getLastName() {
        return LastName;
    }

    public void setLastName(String lastName) {
        LastName = lastName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public void addInvoice(Invoice invoice) {
        this.invoices.add(invoice);
    }

    public String toString(){
        return ( type == TypeEmployee.FREELANCER ? "freeLancer" :  "Employe" )+ " Name: " + name + " Last Name: " + LastName + " Gender: " + gender;
    }
}
