// Clase movida al paquete correcto (Move Class)
package com.example.sales;

public class PriceCalculator {

public double calculateFinalPrice(Sale sale) {
double discount = DiscountPolicy.apply(sale.getBasePrice());
double discountedPrice = sale.getBasePrice() - discount;

return SalesTax.applyTax(discountedPrice);
}
}