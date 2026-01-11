package Week_10;


/**
 * Write a description of class OfflineCourse here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class OfflineCourse extends Course
{
    private double labFee;
    
    public OfflineCourse(int courseID, String courseName, double baseFee, double labFee)
    {
        super(courseID, courseName, baseFee);
        this.labFee=labFee;
    }
    
    @Override
    public double calcFee()
    {
        return super.baseFee + labFee;
    }
}