import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Enter the Amount : ");
            Double amt = sc.nextDouble();

            System.out.println("Enter the growth rate : ");
            Double rate = sc.nextDouble();

            System.out.println("Enter the total number of years : ");
            int year = sc.nextInt();

            double totalAmount = FinancialRecord.futureAmount(amt, rate, year);
            System.out.printf("The Future Amount is : " + totalAmount);
        }
}
