package workshop;
public class DeliveryPartner
{
    private int partnerID;
    private String name;
    private double basePay;
    public DeliveryPartner(int partnerID,String name,double basePay)
    {
        this.partnerID=partnerID;
        this.name=name;
        this.basePay=basePay;
    }
    //getters and setters for ID
    public void setPartnerId(int partnerID)
    {
        this.partnerID=partnerID;
    }
    public int getPartnerID()
    {
        return this.partnerID;
    }
    //getters and setters for name
    public void setName(String name)
    {
        this.name=name;
    }
    public String  getName()
    {
        return this.name;
    }
    //getters and setters for basePay
    public void setBasePay(double basePay)
    {
        this.basePay=basePay;
    }
    public double getBasePay()
    {
        return this.basePay;
    }
    public String toString()
    {
    return "ID= "+this.getPartnerID()+" Name= "+this.getName()+" BasePay= "+this.getBasePay();
    }
    double calculatePayment()
    {
        return 0.0;
    }
}
