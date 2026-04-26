public class OrderService {

    public double calculateFinalAmount(Order order) {
        if (getShippingCost(order) > 50) {
            // ... lógica
        }

        double total = order.getSubtotal() + getShippingCost(order);
        // ... más lógica
        return total;
    }

    private double getShippingCost(Order order) {

        // Cálculo complejo o basado en zonas, peso, etc.
        return 45.0; // valor ficticio
    }
}