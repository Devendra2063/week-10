package workshop;
public class OrderApp
{
    public static void main(String[] args)
    {
        NormalOrder no1=new NormalOrder(1,"Aayush",1000);
        System.out.println(no1);
        
        PremiumOrder po1=new PremiumOrder(2,"Aron",2000);
        System.out.println(po1);
    }
}
