package Week_10;


/**
 * Write a description of class OnlineCourse here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class OnlineCourse extends Course
{
    private double platFormFee;
    
    public OnlineCourse(int courseID, String courseName, double baseFee, double platFormFee)
    {
        super(courseID, courseName, baseFee);
        this.platFormFee=platFormFee;
    }
    
    @Override
    public double calcFee()
    {
        return super.baseFee + platFormFee;
    }
}