package workshop;
public class Student
{
    private int rollNo,marks;
    private String name;
    public Student(int rollNo,String name,int marks)
    {
        this.rollNo=rollNo;
        this.name=name;
        this.marks=marks;
    }
    //getters and setters for rollNo
    public void setRollNo(int rollNo)
    {
        this.rollNo=rollNo;
    }
    public int getRollNo()
    {
        return this.rollNo;
    }
     //getters and setters for Name
    public void setName(String name)
    {
        this.name=name;
    }
    public String getName()
    {
        return this.name;
    }
     //getters and setters for makrs
    public void setMarks(int marks)
    {
        this.marks=marks;
    }
    public int getMarks()
    {
        return this.marks;
    }
    public String toString()
    {
        return "ID= "+this.getRollNo()+" Name= "+this.getName()+" Marks= "+this.getMarks();
    }
    public String calculateResult()
    {
        return null;
    }
}
