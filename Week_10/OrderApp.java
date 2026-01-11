package Week_10;


/**
 * Write a description of class OrderApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class OrderApp
{
    public static void main(String[]args)
    {
        NormalOrders N1=new NormalOrders(111, "Doma", 1000);
        PremiumOrders P1=new PremiumOrders(101, "Sam", 7000);
        System.out.println(N1);
        System.out.println(P1);
        System.out.println("Total amount of Normal Order = " +N1.calcFinalAmount());
        System.out.println("Total amount of Premium Order = " +P1.calcFinalAmount(500));
    }
}