package workshop;
public class SavingsAccount extends Account
{
    public SavingsAccount(int accountNumber,String holderName,double balance)
    {
       super(accountNumber,holderName,balance); 
    }
    @Override
    public double calculateInterest()
    {
        return super.getBalance()*2*2;// Setting T and R =2 as default
    }
    public double calculateInterest(double rate)
    {
        return super.getBalance()*2*rate*0.01;//Time = 2 years 
    }
    @Override
    public String toString()
    {
    double interest=this.calculateInterest(3);//Rate=3%
    return super.toString()+"Interest= "+interest;
    }
}
