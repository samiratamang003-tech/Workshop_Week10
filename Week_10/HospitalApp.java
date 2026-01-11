package Week_10;


/**
 * Write a description of class StudentApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class HospitalApp
{
    public static void main (String[]args)
    {
        Doctor D1=new Doctor(111, "Doma", "Cardiovascular", 1000);
        Nurse N1=new Nurse(101, "Suchana", 5, 300);
        
        System.out.println(D1);
        System.out.println(N1);
        System.out.println("Salary of " +D1 + " is " + D1.calcSalary());
        System.out.println(N1.calcSalary());
        System.out.println(D1.calcSalary(5));
    }
}