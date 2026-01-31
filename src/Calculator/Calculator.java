package Calculator;
import java.util.Objects;
import java.util.Scanner;

public class Calculator {
    public static double RESULT = 0.0;
    public Calculator(double result){
        Calculator.RESULT = result;
        System.out.println("Calculator is on.");
        System.out.println("result = 0.0");
    }

    public void add(double number){
        double updated = RESULT+number;
        System.out.println("result + " + number + " = " + (RESULT+number));
        System.out.println("updated result = " + updated);
        RESULT += number;
    }

    public void subtract(double number){
        double updated = RESULT-number;
        System.out.println("result - " + number + " = " + (RESULT-number));
        System.out.println("updated result = " + updated);
        RESULT -= number;
    }

    public void multiply(double number){
        double updated = RESULT*number;
        System.out.println("result * " + number + " = " + (RESULT*number));
        System.out.println("updated result = " + updated);
        RESULT *= number;
    }

    public void divide(double number){
        double updated = RESULT/number;
        System.out.println("result / " + number + " = " + (RESULT/number));
        System.out.println("updated result = " + updated);
        RESULT /= number;
    }

    public void finalResult(){
        System.out.println("Final result = " + RESULT);
        System.out.println("Again? (y/n)");
    }
    public void calcReset(){
        RESULT = 0.0;
    }
}

class Main{
    public static void main(String[] args) {

        double result = 0.0;
        Calculator calculator = new Calculator(result);


        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();

        while (line!=null){

            String[] line_split = line.split("\\s+");

            if (Objects.equals(line, "r") || Objects.equals(line, "R")) {
                calculator.finalResult();
                String again = sc.nextLine().trim();

                if (again.equalsIgnoreCase("n") || again.equalsIgnoreCase("no")) {
                    System.out.println("End of Program");
                    break;
                } else {
                    calculator.calcReset();
                    line = sc.nextLine();
                }
            }

            else if (Objects.equals(line_split[0], "/")){
                calculator.divide(Double.parseDouble(line_split[1]));
                line = sc.nextLine();
            }
            else if (Objects.equals(line_split[0], "+")){
                calculator.add(Double.parseDouble(line_split[1]));
                line = sc.nextLine();
            }
            else if (Objects.equals(line_split[0], "*")){
                calculator.multiply(Double.parseDouble(line_split[1]));
                line = sc.nextLine();
            }
            else if (Objects.equals(line_split[0], "-")){
                calculator.subtract(Double.parseDouble(line_split[1]));
                line = sc.nextLine();
            }
            else{
                System.out.println(line_split[0] + " is an unknown operation.");
                System.out.println("Reenter your last line:");
                line = sc.nextLine();
            }

        }

    }
}
