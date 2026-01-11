package Week_10;


/**
 * Write a description of class CurrentAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CurrentAccount extends Account
{
    public CurrentAccount(int accNum, String holderName, double balance)
    {
        super(accNum, holderName, balance);
    }
    @Override
    public double calcInterest()
    {
         return super.calcInterest();
    }
}