package Week_10;


/**
 * Write a description of class Person here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Person
{
    private int id;
    private String name;
    
    public Person(int id, String name)
    {
        this.id=id;
        this.name=name;
    }
    
    public int getId()
    {
        return this.id;
    }
    
    public void setId()
    {
        this.id=id;
    }
    
    public String getName()
    {
        return this.name;
    }
    
    public void setName()
    {
       this.name=name;
    }
    
    @Override
    public String toString()
    {
        return "Person details--> ID = " +this.getId() + ",name = " +this.getName();
    }
    
    public double calcSalary()
    {
        return 0 * 0;
    }
}