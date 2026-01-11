package Week_10;


/**
 * Write a description of class BikeDelivery here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class BikeDelivery extends DeliveryPartner
{
    public BikeDelivery(int partnerID, String name, double basePay)
    {
        super(partnerID, name, basePay);
    }
    
    @Override
    public double calcPayment()
    {
        return super.calcPayment() + 2000;
    }
}