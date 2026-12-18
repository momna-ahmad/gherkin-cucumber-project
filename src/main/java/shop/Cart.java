package shop;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {
    public static final int MAX_QUANTITY_PER_ITEM = 10;
    private static final Map<String, Double> CATALOGUE = Map.of(
            "Pen", 2.0,
            "Notebook", 5.0,
            "Backpack", 40.0,
            "Headphones", 60.0
    );

    private final Map<String, Integer> items = new LinkedHashMap<>();
    private String appliedDiscountCode;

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
            throw new IllegalArgumentException(
                    "Cannot exceed maximum quantity of " + MAX_QUANTITY_PER_ITEM + " for " + itemName
            );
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

    public Map<String, Integer> getItems() {
        return Collections.unmodifiableMap(items);
    }

    public void applyDiscountCode(String code) {
        double subtotal = getSubtotal();
        if ("SAVE10".equals(code)) {
            appliedDiscountCode = code;
        } else if ("SAVE20".equals(code)) {
            if (subtotal < 100.0) {
                throw new IllegalArgumentException("SAVE20 requires a subtotal of $100 or more");
            }
            appliedDiscountCode = code;
        } else {
            throw new IllegalArgumentException("Invalid code");
        }
    }

    public double getSubtotal() {
        double total = 0.0;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            double price = CATALOGUE.get(entry.getKey());
            total += price * entry.getValue();
        }
        return roundTwoDecimals(total);
    }

    public double getDiscountedSubtotal() {
        double subtotal = getSubtotal();
        if ("SAVE10".equals(appliedDiscountCode)) {
            return roundTwoDecimals(subtotal * 0.90);
        }
        if ("SAVE20".equals(appliedDiscountCode)) {
            return roundTwoDecimals(subtotal * 0.80);
        }
        return subtotal;
    }

    public double getShippingCost() {
        if (items.isEmpty()) {
            return 0.0;
        }
        return getDiscountedSubtotal() >= 50.0 ? 0.0 : 5.0;
    }

    public double getTotal() {
        if (items.isEmpty()) {
            return 0.0;
        }
        return roundTwoDecimals(getDiscountedSubtotal() + getShippingCost());
    }

    private double roundTwoDecimals(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}