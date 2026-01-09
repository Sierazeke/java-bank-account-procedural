import java.util.Scanner;

public class Account 
{
    double balance;
    Scanner sc = new Scanner(System.in);

    public Account(double balance)
    {
        this.balance = balance;
    }
    public void Deposit() 
    {
        double dep = Double.parseDouble(sc.nextLine());
        if (dep < 0) {
            System.out.println("\nSummai jābūt pozitīvai");
        } else {
            balance += dep;
        }
    }
    public void Remove() 
    {
        double wit = Double.parseDouble(sc.nextLine());
        if (wit < 0) {
            System.out.println("\nSummai jābūt pozitīvai");
        } else if (wit > balance) {
            System.out.println("\nNepietiekami līdzekļi");
        } else {
            balance -= wit;
        }        
    }
}