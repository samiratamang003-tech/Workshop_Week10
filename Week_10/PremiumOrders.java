package Week_10;


/**
 * Write a description of class PremiumOrder here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class PremiumOrders extends Orders
{
    int customizationFee;
    public PremiumOrders(int orderID, String customerName, double amount)
    {
        super(orderID, customerName, amount);
        this.customizationFee=customizationFee;
    }
    
    @Override
    public double calcFinalAmount()
    {
        return super.calcFinalAmount()+this.customizationFee;
    }
}
