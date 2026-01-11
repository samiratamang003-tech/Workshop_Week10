package Week_10;


/**
 * Write a description of class BankApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BankApp
{
    public static void main(String[]args)
    {
        CurrentAccount C1=new CurrentAccount(111, "Doma", 1000);
        SavingAccount S1=new SavingAccount(101, "Sam", 5000);
        
        System.out.println(C1);
        System.out.println(S1);
        System.out.println("Total interest amount of Current Account = " +C1.calcInterest());
        System.out.println("Total interest amount of Saving Account = " +S1.calcInterest(20));
    }
}