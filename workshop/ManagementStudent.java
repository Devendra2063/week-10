package workshop;

public class ManagementStudent extends Student
{
    public ManagementStudent(int rollNo,String name,int marks)
    {
        super(rollNo,name,marks);
    }
    
    @Override
    public String calculateResult()
    {   String result="false";
        int marks=this.getMarks();
         if(marks > 40)
         {
        return "pass";
         }
         else
         {
             return "fail";
         }
    }
    @Override
    public String toString()
    {
        return "ID= "+super.getRollNo()+" Name= "+super.getName()+" Marks= "+super.getMarks()+" Result= "+this.calculateResult();
    }
}
