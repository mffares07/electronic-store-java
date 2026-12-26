import java.util.ArrayList;
import java.util.Comparator;

public class ElectronicStore {
    public final int MAX_PRODUCTS = 10;

    private int curProducts;
    private String name;
    private Product[] stock;
    private double revenue;
    private int salesCount;

    public ElectronicStore(String initName) {
        revenue = 0.0;
        salesCount = 0;
        name = initName;
        stock = new Product[MAX_PRODUCTS];
        curProducts = 0;
    }

    public String getName() {
        return name;
    }

    public double getRevenue() {
        return revenue;
    }

    public int getSalesCount() {
        return salesCount;
    }

    public double getAverageDollarsPerSale() {
        if (salesCount == 0) {
            return 0.0;
        }
        return revenue / salesCount;
    }

    public boolean addProduct(Product newProduct) {
        if (curProducts < MAX_PRODUCTS) {
            stock[curProducts] = newProduct;
            curProducts++;
            return true;
        }
        return false;
    }

    public Product[] getVisibleProducts() {
        int count = 0;
        for (int i = 0; i < curProducts; i++) {
            if (stock[i].getStockQuantity() > 0) {
                count++;
            }
        }

        Product[] visible = new Product[count];
        int index = 0;
        for (int i = 0; i < curProducts; i++) {
            if (stock[i].getStockQuantity() > 0) {
                visible[index] = stock[i];
                index++;
            }
        }

        return visible;
    }

    public int getVisibleProductCount() {
        return getVisibleProducts().length;
    }

    public Product getVisibleProduct(int index) {
        Product[] visible = getVisibleProducts();
        if (index < 0 || index >= visible.length) {
            return null;
        }
        return visible[index];
    }

    public Product[] getMostPopularProducts() {
        ArrayList<Product> allProducts = new ArrayList<>();

        for (int i = 0; i < curProducts; i++) {
            allProducts.add(stock[i]);
        }

        allProducts.sort(new Comparator<Product>() {
            @Override
            public int compare(Product p1, Product p2) {
                return Integer.compare(p2.getSoldQuantity(), p1.getSoldQuantity());
            }
        });

        int resultSize = Math.min(3, allProducts.size());
        Product[] popular = new Product[resultSize];

        for (int i = 0; i < resultSize; i++) {
            popular[i] = allProducts.get(i);
        }

        return popular;
    }

    public void completeSale(Cart cart) {
        if (cart == null || cart.isEmpty()) {
            return;
        }

        double saleTotal = 0.0;

        for (int i = 0; i < cart.getItemCount(); i++) {
            Product product = cart.getProduct(i);
            int quantity = cart.getQuantity(i);

            product.recordSale(quantity);
            saleTotal += product.getRevenueForAmount(quantity);
        }

        revenue += saleTotal;
        salesCount++;
        cart.clear();
    }

    public static ElectronicStore createStore() {
        ElectronicStore store1 = new ElectronicStore("Watts Up Electronics");

        Desktop d1 = new Desktop(100, 2, 3.0, 16, false, 250, "Compact");
        Desktop d2 = new Desktop(200, 10, 4.0, 32, true, 500, "Server");
        Laptop l1 = new Laptop(150, 10, 2.5, 16, true, 250, 15);
        Laptop l2 = new Laptop(250, 10, 3.5, 24, true, 500, 16);

        store1.addProduct(d1);
        store1.addProduct(d2);
        store1.addProduct(l1);
        store1.addProduct(l2);

        return store1;
    }
}