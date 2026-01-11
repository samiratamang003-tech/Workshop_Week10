package Week_10;


/**
 * Write a description of class Student here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Student
{
    private int rollNo;
    private String name;
    private int marks;
    
    public Student(int rollNo, String name, int marks)
    {
        this.rollNo=rollNo;
        this.name=name;
        this.marks=marks;
    }
    
    public int getRollNo()
    {
        return this.rollNo;
    }
    public void setRollNo()
    {
        this.rollNo=rollNo;
    }
    
    public String getName()
    {
        return this.name;
    }
    public void setName()
    {
        this.name=name;
    }
    
    public int getMarks()
    {
        return this.marks;
    }
    public void setMarks()
    {
        this.marks=marks;
    }
    
    @Override
    public String toString()
    {
        return "Student Details= roll no: " +this.getRollNo() + ", name: " +this.getName() + ", marks:" + this.getMarks();
    }
    
    public String calcResult()
    {
        if(marks>40)
        {
            return "Pass";
        }
        else
        {
            return "Fail";
        }
    }
    public String calcResult(int graceMarks)
    {
        if(marks+ graceMarks>40)
        {
            return "Pass";
        }
        else
        {
            return "Fail";
        }
    }
}