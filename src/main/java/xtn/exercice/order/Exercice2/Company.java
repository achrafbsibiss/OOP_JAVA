package xtn.exercice.order.Exercice2;

import xtn.exercice.order.Exercice2.EmployesTypes.*;

/**
 * @author macbook
 **/
public class Company {
    public static void main(String[] args) {
        final Staff myEmployees = new Staff();

        myEmployees.add(new Seller("Pierre", "Business", Gender.Man, "1995", 30000, TypeEmployee.EMPLOYEE));
        myEmployees.add(new Representative("Léon", "Ventout", Gender.Woman, "2001", 20000, TypeEmployee.EMPLOYEE));
        myEmployees.add(new Producer("Yves", "Ahalouest", Gender.Man, "1998", 1000, TypeEmployee.EMPLOYEE));
        myEmployees.add(new WarehouseWorker("Jeanne", "Stoktout", Gender.Woman, "1998", 45, TypeEmployee.EMPLOYEE));
        myEmployees.add(new ProducerWithRisk("Jean", "Flippe", Gender.Woman, "2000", 1000, TypeEmployee.EMPLOYEE));
        myEmployees.add(new WarehouseWorkerWithRisk("Al", "Abordage", Gender.Woman, "2001", 45, TypeEmployee.FREELANCER));


        myEmployees.displaySalary();
        myEmployees.displayAverageSalary();
    }
}
