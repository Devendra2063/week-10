package workshop;


public class PremiumOrder extends Order
{
     public PremiumOrder(int orderID,String customerName,double amount)
    {
       super(orderID,customerName,amount);
    }
    @Override
    public double calculateFinalAmount()
    {
    return super.calculateFinalAmount();
    }
    
    double calculateFinalAmount(double discountAmount)
    {
      return super.calculateFinalAmount()-discountAmount;  
    }
    @Override
     public String toString()
    {
        System.out.println("ForPremium Oder");
        double finalPrice=this.calculateFinalAmount(50);
    return super.toString()+"\nAmountAfterDiscount="+finalPrice;
    }
}
