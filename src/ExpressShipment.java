/**
 * ExpressShipment
 */
public class ExpressShipment extends Shipment {
    private double surchagePercentage;

    public ExpressShipment(int id, double weight, double rate, String recipientName) {
        super(id, weight, rate, recipientName);
    }

    public double getSurchagePercentage() {
        return surchagePercentage;
    }

    public void setSurchagePercentage(double surchagePercentage) {
        this.surchagePercentage = surchagePercentage;
    }

    @Override
    public double calculateCost() {

        return super.calculateCost() * (1 + surchagePercentage);
    }

}
