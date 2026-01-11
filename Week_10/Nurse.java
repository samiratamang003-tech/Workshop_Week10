package Week_10;


/**
 * Write a description of class Nurse here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Nurse extends Person
{
    private int shiftNum;
    private int extraAllowance;
    
    public Nurse(int id, String name, int shiftNum, int extraAllowance)
    {
        super(id, name);
        this.shiftNum=shiftNum;
        this.extraAllowance=extraAllowance;
    }
    
    @Override
    public double calcSalary()
    {
        double totalSalary= super.calcSalary() + (shiftNum*extraAllowance);
        return totalSalary;
    }
}