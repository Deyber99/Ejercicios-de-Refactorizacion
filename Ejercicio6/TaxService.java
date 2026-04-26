public class TaxService {

    public double calculateTax(double amount, double threshold, double lowerRate, double higherRate) {
        if (amount < threshold) {
            return amount * lowerRate;
        } else {
            return amount * higherRate;
        }
    }

    public double calculateLocalTax(double amount) {
        // Aplica un 8% para compras inferiores a 500
        // y un 12% para compras superiores a 500
        return calculateTax(amount, 500, 0.08, 0.12);
    }

    public double calculateFederalTax(double amount) {
        // Aplica un 10% para compras inferiores a 1000
        // y un 15% para compras superiores a 1000
        return calculateTax(amount, 1000, 0.10, 0.15);
    }
}