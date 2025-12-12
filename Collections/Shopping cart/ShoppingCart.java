import java.util.*;

public class ShoppingCart {
    public static void main(String[] args) {

        // 1. Store product prices in HashMap
        Map<String, Integer> productPrices = new HashMap<>();
        productPrices.put("Apple", 50);
        productPrices.put("Banana", 20);
        productPrices.put("Orange", 30);

        System.out.println("Product Prices (HashMap): " + productPrices);

        // 2. Maintain order of items added using LinkedHashMap
        Map<String, Integer> cart = new LinkedHashMap<>();
        cart.put("Banana", productPrices.get("Banana"));
        cart.put("Apple", productPrices.get("Apple"));
        cart.put("Orange", productPrices.get("Orange"));
        System.out.println("Shopping Cart (LinkedHashMap): " + cart);

        // 3. Display items sorted by price using TreeMap
        // TreeMap sorts by key by default; we need a custom comparator for values
        TreeMap<String, Integer> sortedByPrice = new TreeMap<>(Comparator.comparingInt(cart::get));
        sortedByPrice.putAll(cart);
        System.out.println("Items Sorted by Price (TreeMap): " + sortedByPrice);
    }
}
