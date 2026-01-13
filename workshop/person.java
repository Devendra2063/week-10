package workshop;

public class person
{
    private int Id;
    private String name;
    
    //constructors
    public person (int Id , String name)
    {
        this.Id=Id;
        this.name=name;
    }
    
    //getters and settrs for id
    public void setId(int newId )
    {
        this.Id=newId;
    }
    
    public int getId()
    {
        return Id;
    }
    
    // setters and getters for string 
    public void setname(String newName)
    {
        this.name= newName;
    }
    
    public String getname()
    {
        return name;
    }
    
    public String toString()
    {
        return "ID : " +getId() + " Name :" +getname();
    }
    
    public double calculateSalary()
    {
        double salary;
        return salary=10000;
    }
}