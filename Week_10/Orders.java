package Week_10;


/**
 * Write a description of class Orders here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Orders
{
    private int orderID;
    private String customerName;
    private double amount;
    
    public Orders(int orderID, String customerName, double amount)
    {
       this.orderID=orderID;
       this.customerName=customerName;
       this.amount=amount;
    }
    
    public int getOrderID()
    {
        return this.orderID;
    }
    public void setOrderID()
    {
        this.orderID=orderID;
    }
    
    public String getCustomerName()
    {
        return this.customerName;
    }
    public void setCustomerName()
    {
        this.customerName=customerName;
    }
    
    public double getAmount()
    {
        return this.amount;
    }
    public void setAmount()
    {
        this.amount=amount;
    }
    @Override
    public String toString()
    {
        return "Order ID = " +this.getOrderID() + ", Customer Name= " +this.getCustomerName() + ", Balance= " +this.getAmount();
    }
    public double calcFinalAmount()
    {
        return this.getAmount();
    }
    
    public double calcFinalAmount(double discountAmount)
    {
        double totalAmount=this.calcFinalAmount()-discountAmount;
        return totalAmount;
    }
}