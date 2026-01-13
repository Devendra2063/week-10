package workshop;

public class NormalOrder extends Order
{
    public NormalOrder(int orderID,String customerName,double amount)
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
    {  System.out.println("For Normal Oder");
        double finalPrice=this.calculateFinalAmount(100);
    return super.toString()+"\nAmountAfterDiscount="+finalPrice;
    }
}
