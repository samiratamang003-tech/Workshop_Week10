package Week_10;


/**
 * Write a description of class CarDelivery here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CarDelivery extends DeliveryPartner
{
    public CarDelivery(int partnerID, String name, double basePay)
    {
        super(partnerID, name, basePay);
    }
    
    @Override
    public double calcPayment()
    {
        return super.calcPayment() + 5000;
    }
}