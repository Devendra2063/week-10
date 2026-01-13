package workshop;
public class CurrentAccount extends Account
{
    public CurrentAccount(int accountNumber,String holderName,double balance)
    {
       super(accountNumber,holderName,balance); 
    }
    @Override
    public double calculateInterest()
    {
        return super.getBalance()*3*3;// Setting T and R =3 as default
    }
    public double calculateInterest(double rate)
    {
        return super.getBalance()*2*rate*0.01;//Time = 2 years 
    }
    @Override
    public String toString()
    {
    double interest=this.calculateInterest(4);//Rate=4%
    return super.toString()+"Interest= "+interest;
    }
}
