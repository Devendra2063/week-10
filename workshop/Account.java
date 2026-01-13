package workshop;

public class Account
{
    private int accountNumber;
    private String holderName;
    private double balance;
    public Account(int accountNumber,String holderName,double balance)
    {
       this.accountNumber=accountNumber;
       this.holderName=holderName;
       this.balance=balance;
    }
    //getters and setters for accountNumber
    public void setAccountNumber(int accountNumber)
    {
        this.accountNumber=accountNumber;
    }
    public int getAccountNumber()
    {
        return this.accountNumber;
    }
     //getters and setters for holderName
    public void setHolderName(String holderName)
    {
        this.holderName=holderName;
    }
    public String getHolderName()
    {
        return this.holderName;
    }
    //getters and setters for balance
    public void setBalance(double balance)
    {
        this.balance=balance;
    }
    public double getBalance()
    {
        return this.balance;
    }
    public String toString()
    {
        return "AccountNumber="+this.getAccountNumber()+" HolderName="+this.getHolderName()+" Balance="+this.getBalance();
    }
    public double calculateInterest()
    {
        return 0.0;
    }
    
}
