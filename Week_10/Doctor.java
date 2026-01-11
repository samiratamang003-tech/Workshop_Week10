package Week_10;


/**
 * Write a description of class Doctor here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Doctor extends Person
{
    private String specialization;
    private int consultationFee;
    
    public Doctor(int id, String name, String specialization, int consultationFee)
    {
        super(id, name);
        this.specialization=specialization;
        this.consultationFee=consultationFee;
    }
    
    @Override
    public double calcSalary()
    {
        double totalSalary = super.calcSalary() + this.consultationFee;
        return totalSalary;
    }
    
    public double calcSalary(int emergencyCases )
    {
        int emergencyCaseFee= 500;
        double totalSalary = this.calcSalary() + (emergencyCases*emergencyCaseFee);
        return totalSalary;
    }
}