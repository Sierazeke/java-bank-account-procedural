import java.util.Scanner;

public class Account 
{
    double balance;
    Scanner sc = new Scanner(System.in);

    public Account(double balance)
    {
        this.balance = balance;

        double dep = Double.parseDouble(sc.nextLine());
        if (dep < 0) {
            System.out.println("\nSummai jābūt pozitīvai");
        } else {
            balance += dep;
        }
    }
}