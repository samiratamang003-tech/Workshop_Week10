package Week_10;


/**
 * Write a description of class ExamApp here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ExamApp
{
    public static void main(String[]args)
    {
        ScienceStudent S1=new ScienceStudent(11, "Doma",80);
        ManagementStudent M1=new ManagementStudent(33, "Doms",20);
    
        System.out.println(S1);
        System.out.println(M1);
        System.out.println(S1.calcResult());
        System.out.println(M1.calcResult());
        System.out.println(S1.calcResult(10));
    }
}