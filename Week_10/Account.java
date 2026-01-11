package Week_10;


/**
 * Write a description of class Account here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Account
{
    private int accNum;
    private String holderName;
    private double balance;
    
    public Account(int accNum, String holderName, double balance)
    {
        this.accNum=accNum;
        this.holderName=holderName;
        this.balance=balance;
    }
    
    public int getAccNum()
    {
        return this.accNum;
    }
    public void setAccNum()
    {
        this.accNum=accNum;
    }
    
    public String getHolderName()
    {
        return this.holderName;
    }
    public void setHolderName()
    {
        this.holderName=holderName;
    }
    
    public double getBalance()
    {
        return this.balance;
    }
    public void setBalance()
    {
        this.balance=balance;
    }
    
    @Override
    public String toString()
    {
        return "Account Number= " +this.getAccNum() + ", Holder Name= " +this.getHolderName() + ", Balance= " +this.getBalance();
    }
    
    public double calcInterest()
    {
         double totalInterest=0.1 * this.getBalance();
         return totalInterest;
    }
    public double calcInterest(double rate)
    {
         double totalInterest=(rate/100)* this.getBalance();
         return totalInterest;
    }
    
}
