package xtn.exercice.order.Exercice2.EmployesTypes;

import java.util.Date;

/**
 * @author macbook
 **/
public class WarehouseWorkerWithRisk extends Employe {

    public WarehouseWorkerWithRisk(String name, String LastName, Gender gender, String startDate, int Salary, TypeEmployee type ) {
        super(name, LastName, gender,  startDate, Salary,  type);
    }

    public double calculateSalary() {
        return ((getSalary() * 65) + 200) ;
    }
}
