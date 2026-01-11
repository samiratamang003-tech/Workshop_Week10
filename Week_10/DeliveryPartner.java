package Week_10;


/**
 * Write a description of class DeliveryApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DeliveryPartner
{
    private int partnerID;
    private String name;
    private double basePay;
    
    public DeliveryPartner(int partnerID, String name, double basePay)
    {
        this.partnerID=partnerID;
        this.name=name;
        this.basePay=basePay;
    }
    
    public int getPartnerID()
    {
        return this.partnerID;
    }
    public void setPartnerID()
    {
        this.partnerID=partnerID;
    }
    
    public String getName()
    {
        return this.name;
    }
    public void setName()
    {
        this.name=name;
    }
    
    public double getBasePay()
    {
        return this.basePay;
    }
    public void setBasePay()
    {
        this.basePay=basePay;
    }
    
    @Override
    public String toString()
    {
        return "Delivery Partner Details--> Partner ID-> " +this.getPartnerID() + ", Name-> " +this.getName() + ", Base Pay -> " +this.getBasePay();
    }
    
    public double calcPayment()
    {
        return 0*0;
    }
    public double calcPayment(int extraOrders)
    {
        double extraOrderFee=500;
        double totalPayment= this.calcPayment() + (extraOrders*extraOrderFee);
        return totalPayment;
    }
}