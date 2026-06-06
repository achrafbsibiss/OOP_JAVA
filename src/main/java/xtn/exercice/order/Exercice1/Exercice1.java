package xtn.exercice.order.Exercice1;


import java.util.Scanner;

/**
 * @author macbook
 **/
public class Exercice1 {
    public static final String EXIT_COMMAND = "yes";


    public void enter(){
        System.out.println("Enter number to we can check the number type");
    }

    public String scan(Scanner scanner){
        return  scanner.nextLine();
    }

    public void checkNumerType(int num){
        System.out.println( "The number you entered is " + checkPossitif(num) + " and " + checkDigit(num));
    }

    public String checkPossitif(int num){
        if (num == 0) {
            return "null";
        }

        return num > 0 ? "Positive" : "Negative";
    }

    public String checkDigit(int num){
        return  num % 2 == 0 ? "Even" : "Odd";
    }

    public void askToLeave(){
        System.out.println("if you wan to exite types 'yes'");
    }

    public boolean shouldExit(String input) {
        return EXIT_COMMAND.equalsIgnoreCase(input);
    }

    public void run(){
        String result;
        Scanner scanner = new Scanner(System.in);
        do{
             enter();
             int num = Integer.parseInt(scan(scanner));
             checkNumerType(num);
             askToLeave();
             result = scan(scanner);
             System.out.println(shouldExit(result) ? "Good Bye!" : "Retry");


        }while(!shouldExit(result));
    }



    public static void main(String[] args) {
        Exercice1 exercice1 = new Exercice1();
        exercice1.run();
    }
}
