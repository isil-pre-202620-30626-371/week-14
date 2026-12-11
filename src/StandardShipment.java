/**
 * StandardShipment
 */
public class StandardShipment extends Shipment {
    private double handlingFee;

    public StandardShipment(int id, double weight, double rate, String recipientName) {
        super(id, weight, rate, recipientName);
    }

    public double getHandlingFee() {
        return handlingFee;
    }

    public void setHandlingFee(double handlingFee) {
        this.handlingFee = handlingFee;
    }

    @Override
    public double calculateCost() {
        return super.calculateCost() + handlingFee;
    }

}