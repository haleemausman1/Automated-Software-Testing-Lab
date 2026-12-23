package shop;

import java.util.HashMap;
import java.util.Map;

public class Cart {

    private static final Map<String, Double> CATALOGUE = Map.of(
            "Pen", 2.00,
            "Notebook", 5.00,
            "Backpack", 40.00,
            "Headphones", 60.00
    );

    private static final int MAX_QUANTITY_PER_ITEM = 10;
    private static final double SHIPPING_FEE = 5.00;
    private static final double FREE_SHIPPING_THRESHOLD = 50.00;

    private final Map<String, Integer> items = new HashMap<>();
    private String appliedDiscountCode = null;

    public void addItem(String itemName, int quantity) {
        if (!CATALOGUE.containsKey(itemName)) {
            throw new IllegalArgumentException("Unknown item: " + itemName);
        }
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }

        int currentQty = items.getOrDefault(itemName, 0);
        int newQty = currentQty + quantity;

        if (newQty > MAX_QUANTITY_PER_ITEM) {
            throw new IllegalArgumentException("Maximum 10 of any one item in the cart");
        }

        items.put(itemName, newQty);
    }

    public void removeItem(String itemName) {
        items.remove(itemName);
    }

    public boolean containsItem(String itemName) {
        return items.containsKey(itemName);
    }

    public int getQuantity(String itemName) {
        return items.getOrDefault(itemName, 0);
    }

    public int getTotalItemCount() {
        return items.values().stream().mapToInt(Integer::intValue).sum();
    }

    public void applyDiscountCode(String code) {
        if ("SAVE10".equals(code)) {
            this.appliedDiscountCode = code;
        } else if ("SAVE20".equals(code)) {
            if (getSubtotal() < 100.00) {
                throw new IllegalArgumentException("SAVE20 requires a subtotal of $100 or more");
            }
            this.appliedDiscountCode = code;
        } else {
            throw new IllegalArgumentException("Invalid code");
        }
    }

    public double getSubtotal() {
        double subtotal = 0.0;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            subtotal += CATALOGUE.get(entry.getKey()) * entry.getValue();
        }
        return round(subtotal);
    }

    public double getDiscountedSubtotal() {
        double subtotal = getSubtotal();
        if ("SAVE10".equals(appliedDiscountCode)) {
            subtotal *= 0.90;
        } else if ("SAVE20".equals(appliedDiscountCode) && subtotal >= 100.00) {
            subtotal *= 0.80;
        }
        return round(subtotal);
    }

    public double getShippingCost() {
        double discounted = getDiscountedSubtotal();
        if (discounted == 0.0) {
            return 0.0;
        }
        return discounted >= FREE_SHIPPING_THRESHOLD ? 0.0 : SHIPPING_FEE;
    }

    public double getTotal() {
        return round(getDiscountedSubtotal() + getShippingCost());
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}