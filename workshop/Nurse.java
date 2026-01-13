package workshop;

public class Nurse extends person
{
    private String shift;
    private double Allowances;
    
    public Nurse (int Id , String name , String shift , double Allowances)
    {
        super(Id,name);
        this.shift=shift;
        this.Allowances=Allowances;
    }
    
    @Override
    public double calculateSalary()
    {
        return super.calculateSalary()+this.Allowances;
    }
    
    @Override
    public String toString()
    {
        return "ID : " + getId() + " Name :" + getname() +" Shift : "+ this.shift+ " Salary : " + this.calculateSalary();
    }
}