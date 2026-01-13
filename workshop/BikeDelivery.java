package workshop;
public class BikeDelivery extends DeliveryPartner
{
    public BikeDelivery(int partnerID,String name,double basePay)
    {
    super(partnerID,name,basePay);
    }
    @Override
    public double calculatePayment()
    {
    return super.calculatePayment()+500+super.getBasePay();
    }
    public double calculatePayment(int extraOrders)
    {
    System.out.println("Extra payment for each order=30");
    return this.calculatePayment()+extraOrders*30;
    }
    @Override
    public String toString()
    {
        return "ID= "+super.getPartnerID()+" Name= "+super.getName()+" TotalPayment= "+this.calculatePayment();
    }
}
