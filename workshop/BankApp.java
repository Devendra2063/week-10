package workshop;


public class BankApp
{
    public static void main(String[] args)
    {
        CurrentAccount ca1=new CurrentAccount(101,"Aayush",1000);
        System.out.println(ca1);
        SavingsAccount sa1=new SavingsAccount(102,"Aron",2000);
        System.out.println(sa1);
    }
}
