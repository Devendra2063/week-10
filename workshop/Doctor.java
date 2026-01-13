package workshop;

public class Doctor extends person
{
    private String specialization;
    private double consultationFee;
    
    //constructor 
    public Doctor (int id, String name , String specialization , double consulatationFee)
    {
        super(id,name);
        this.specialization=specialization;
        this.consultationFee=consulatationFee;
    }
    
    //getters and setters for sepcialization
    public void setsepcialization (String newspecialization)
    {
        this.specialization=newspecialization;
    }
    
    public String specialization()
    {
        return specialization;
    }
    
    public void setconsultationFee(double newconsultationFee)
    {
        this.consultationFee=newconsultationFee;
    }

    public double getconsultationFee()
    {
        return consultationFee;
    }
    
    @Override
    public double calculateSalary()
    {
        //System.out.println("Consulatation fee = 200");
        return this.consultationFee * 30 + super.calculateSalary();
    }
    
    public double calculateSalary(int emergencyCases)
    {
        //System.out.println("Emergency fee = 500");
        return super.calculateSalary() + 500 * emergencyCases;
    }
    
    @Override
    public String toString()
    {
        return "ID : " + getId() + " Name :" + getname() +" specialization : "+ this.specialization() + " Salary : " + this.calculateSalary();
    }
}