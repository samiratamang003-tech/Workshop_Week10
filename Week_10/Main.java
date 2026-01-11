package Week_10;


/**
 * Write a description of class Main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Main
{
    public static void main(String[]args)
    {
        OnlineCourse OC1 = new OnlineCourse(111, "Programming", 1000, 500);
        OfflineCourse OF1 = new OfflineCourse(101, "Programming", 1000, 300);
        
        OC1.displayCourse();
        OF1.displayCourse();
        
        System.out.println("Without Discount= " +OC1.calcFee());
        System.out.println("With Discount= " + OC1.calcFee(500));
        
    }
}