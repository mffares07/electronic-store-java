public abstract class Product {
    private double price;
    private int stockQuantity;
    private int soldQuantity;

    public Product(double initPrice, int initQuantity) {
        price = initPrice;
        stockQuantity = initQuantity;
        soldQuantity = 0;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public int getSoldQuantity() {
        return soldQuantity;
    }

    public double getPrice() {
        return price;
    }

    public boolean hasStock() {
        return stockQuantity > 0;
    }

    public boolean removeOneFromStock() {
        if (stockQuantity <= 0) {
            return false;
        }
        stockQuantity--;
        return true;
    }

    public void addOneToStock() {
        stockQuantity++;
    }

    public void recordSale(int amount) {
        if (amount > 0) {
            soldQuantity += amount;
        }
    }

    public double getRevenueForAmount(int amount) {
        if (amount <= 0) {
            return 0.0;
        }
        return price * amount;
    }

    public double sellUnits(int amount) {
        if (amount > 0 && stockQuantity >= amount) {
            stockQuantity -= amount;
            soldQuantity += amount;
            return price * amount;
        }
        return 0.0;
    }
}