package shop;

import java.util.HashMap;
import java.util.Map;

public class Cart {

    private final Map<String, Integer> prices = Map.of(
        "Pen", 2,
        "Notebook", 5,
        "Backpack", 40,
        "Headphones", 60
    );

    private final Map<String, Integer> items = new HashMap<>();
    private String discountCode = "";

    public void addItem(String item, int quantity) {

        if (quantity < 1) {
            throw new IllegalArgumentException(
                "Quantity must be at least 1"
            );
        }

        int newQuantity = getQuantity(item) + quantity;

        if (newQuantity > 10) {
            throw new IllegalArgumentException(
                "Maximum quantity is 10"
            );
        }

        items.put(item, newQuantity);
    }

    public void removeItem(String item) {
        items.remove(item);
    }

    public int getQuantity(String item) {
        return items.getOrDefault(item, 0);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public double getSubtotal() {
        double subtotal = 0;

        for (String item : items.keySet()) {
            subtotal += prices.get(item) * items.get(item);
        }

        return subtotal;
    }

    public void applyDiscount(String code) {

        if (!code.equals("SAVE10") && !code.equals("SAVE20")) {
            throw new IllegalArgumentException("Invalid code");
        }

        discountCode = code;
    }

    public double getDiscountedSubtotal() {

        double subtotal = getSubtotal();

        if (discountCode.equals("SAVE10")) {
            return subtotal * 0.90;
        }

        if (discountCode.equals("SAVE20") && subtotal >= 100) {
            return subtotal * 0.80;
        }

        return subtotal;
    }

    public double getShipping() {

        if (isEmpty() || getDiscountedSubtotal() >= 50) {
            return 0;
        }

        return 5;
    }

    public double getTotal() {
        return getDiscountedSubtotal() + getShipping();
    }
}