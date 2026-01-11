package Week_10;


/**
 * Write a description of class ManagementStudent here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ManagementStudent extends Student
{
    public ManagementStudent(int rollNo, String name, int marks)
    {
        super(rollNo, name, marks);
    }
    
    @Override
    public String calcResult()
    {
        if (super.getMarks()>35)
        {
            return "Pass";
        }
        else
        {
            return "Fail";
        }
    }
}