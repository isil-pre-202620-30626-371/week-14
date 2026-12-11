/**
 * Order
 */
public class Order {
    private Shipment shipment;

    public Order(Shipment shipment) {
        this.shipment = shipment;
    }

    public Shipment getShipment() {
        return shipment;
    }

    public void setShipment(Shipment shipment) {
        this.shipment = shipment;
    }

    public double calculateCost() {
        return shipment.calculateCost();
    }

    public double calculateCost(double discount) {
        return shipment.calculateCost() * (1 - discount);
    }

}