/**
 * Shipment
 */
public class Shipment {
    private int id;
    private double weight;
    private double rate;
    private String recipientName;

    public Shipment(int id, double weight, double rate, String recipientName) {
        this.id = id;
        this.weight = weight;
        this.rate = rate;
        this.recipientName = recipientName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public void setRecipientName(String recipientName) {
        this.recipientName = recipientName;
    }

    public double calculateCost() {
        return weight * rate;
    }
    
}