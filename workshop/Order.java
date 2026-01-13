package workshop;
public class Order
{
    private int orderID;
    private String customerName;
    private double amount;
    public Order(int orderID,String customerName,double amount)
    {
        this.orderID=orderID;
        this.customerName=customerName;
        this.amount=amount;
    }
    //getter and setter for orderID
    public void setOrderID(int orderID)
    {
        this.orderID=orderID;
    }
    public int getOrderID()
    {
        return this.orderID;
    }
    //getter and setter for customerName
    public void setCustomerName(String customerName)
    {
        this.customerName=customerName;
    }
    public String getCustomerName()
    {
        return this.customerName;
    }
 //getter and setter for amount
    public void setAmount(double amount)
    {
        this.amount=amount;
    }
    public double getAmount()
    {
        return this.amount;
    }
    public String toString()
    {
       return "OrderID="+this.getOrderID()+"\nCustomerName="+this.getCustomerName()+"\nAmount="+this.getAmount();
    }
    public double calculateFinalAmount()
    {
    return this.amount;
    }
}
