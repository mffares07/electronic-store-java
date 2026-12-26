import java.util.ArrayList;

public class Cart {
    private ArrayList<Product> products;
    private ArrayList<Integer> quantities;

    public Cart() {
        products = new ArrayList<>();
        quantities = new ArrayList<>();
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }

    public int getItemCount() {
        return products.size();
    }

    public Product getProduct(int index) {
        if (index < 0 || index >= products.size()) {
            return null;
        }
        return products.get(index);
    }

    public int getQuantity(int index) {
        if (index < 0 || index >= quantities.size()) {
            return 0;
        }
        return quantities.get(index);
    }

    public double getTotalValue() {
        double total = 0.0;
        for (int i = 0; i < products.size(); i++) {
            total += products.get(i).getPrice() * quantities.get(i);
        }
        return total;
    }

    public void addProduct(Product product) {
        int index = products.indexOf(product);

        if (index >= 0) {
            quantities.set(index, quantities.get(index) + 1);
        } else {
            products.add(product);
            quantities.add(1);
        }
    }

    public Product removeOneUnit(int index) {
        if (index < 0 || index >= products.size()) {
            return null;
        }

        Product removed = products.get(index);
        int quantity = quantities.get(index);

        if (quantity == 1) {
            products.remove(index);
            quantities.remove(index);
        } else {
            quantities.set(index, quantity - 1);
        }

        return removed;
    }

    public void clear() {
        products.clear();
        quantities.clear();
    }
}