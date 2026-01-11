package Week_10;


/**
 * Write a description of class SavingAccount here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SavingAccount extends Account
{
    public SavingAccount(int accNum, String holderName, double balance)
    {
        super(accNum, holderName, balance);
    }
    @Override
    public double calcInterest()
    {
         return super.calcInterest();
    }
}