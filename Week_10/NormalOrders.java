package Week_10;


/**
 * Write a description of class FinalOrders here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class NormalOrders extends Orders
{
    public NormalOrders(int orderID, String customerName, double amount)
    {
        super(orderID, customerName, amount);
    }
    
    @Override
    public double calcFinalAmount()
    {
        return super.calcFinalAmount();
    }
}