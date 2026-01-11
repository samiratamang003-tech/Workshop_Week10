package Week_10;


/**
 * Write a description of class DeliveryApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DeliveryApp
{
    public static void main (String[]args)
    {
        CarDelivery C1=new CarDelivery(111, "Sam", 5000);
        BikeDelivery B1=new BikeDelivery(222, "Subekshya", 10000);
        
        System.out.println(C1);
        System.out.println(B1);
        System.out.println(C1.calcPayment());
        System.out.println(B1.calcPayment());
    }
}