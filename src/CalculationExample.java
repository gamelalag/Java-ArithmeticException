import java.util.Scanner;

public class CalculationExample {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter x :");
        int x = scanner.nextInt();
        System.out.println("Enter y :");
        int y = scanner.nextInt();
        CalculationExample calc = new CalculationExample();
        calc.calculate(x,y);
    }
    private void calculate(int x,int y){
        try {
            int a = x+y;
            int b = x-y;
            int c = x*y;
            int d = x/y;
            System.out.println("Total :"+a);
            System.out.println("Sub :"+b);
            System.out.println("Multi :"+c);
            System.out.println("divi :"+d);
        }catch (ArithmeticException e){
            System.err.println("Error divi /0" + e.getMessage());
        }catch (Exception e){
            System.err.println("Error" + e.getMessage());

        }
    }
}
