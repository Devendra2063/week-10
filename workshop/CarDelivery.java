package workshop;
public class CarDelivery extends DeliveryPartner
{
     public CarDelivery(int partnerID,String name,double basePay)
    {
    super(partnerID,name,basePay);
    }
    @Override
    public double calculatePayment()
    {
    return super.calculatePayment()+1000+super.getBasePay();
    }
    public double calculatePayment(int extraOrders)
    {
    System.out.println("Extra payment for each order=100");
    return this.calculatePayment()+extraOrders*100;
    }
    @Override
    public String toString()
    {   
        return "ID= "+super.getPartnerID()+" Name= "+super.getName()+" TotalPayment= "+this.calculatePayment();
    }
}
