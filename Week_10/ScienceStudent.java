package Week_10;


/**
 * Write a description of class ScienceStudent here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ScienceStudent extends Student
{
    public ScienceStudent(int rollNo, String name, int marks)
    {
        super(rollNo, name, marks);
    }
    
    @Override
    public String calcResult()
    {
        if(super.getMarks()>45)
        {
            return "Pass";
        }
        else
        {
            return "Fail";
        }
    }
}