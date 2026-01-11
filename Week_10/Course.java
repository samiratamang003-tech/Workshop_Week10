package Week_10;


/**
 * Write a description of class Course here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Course
{
    private int courseID;
    private String courseName;
    protected double baseFee;
    
    public Course(int courseID, String courseName, double baseFee)
    {
        this.courseID=courseID;
        this.courseName=courseName;
        this.baseFee=baseFee;
    }
    
    public int getCourseID()
    {
        return this.courseID;
    }
    
    public void setCourseID()
    {
        this.courseID=courseID;
    }
    
    public String getCourseName()
    {
        return this.courseName;
    }
    
    public void setCourseName()
    {
        this.courseName=courseName;
    }
    
    public void displayCourse()
    {
        System.out.println("Course ID = " +this.courseID);
        System.out.println("Course Name = " +this.courseName);
    }
    
    public double calcFee()
    {
        return this.baseFee;
    }
    // method overloading --> compile time polymorphism no need for Parent child
    public double calcFee(double discountAmt)
    {
        return this.baseFee - discountAmt;
    }
}
