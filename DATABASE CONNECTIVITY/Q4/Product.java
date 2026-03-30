public class Product {
    private String productId;
    private String name;
    private double price;
    private int quantityInStock;

    public Product(String productId, String name, double price, int quantityInStock) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantityInStock = quantityInStock;
    }

    public void updatePrice(double newPrice) {
        if (newPrice >= 0) {
            this.price = newPrice;
        }
    }

    public void sell(int quantity) {
        if (quantity > 0 && quantity <= quantityInStock) {
            quantityInStock -= quantity;
            System.out.println(quantity + " unit(s) sold from " + name + " (ID: " + productId + ").");
        } else {
            System.out.println("Cannot sell " + quantity + " unit(s) of " + name + ". Insufficient stock.");
        }
    }

    public void restock(int quantity) {
        if (quantity > 0) {
            quantityInStock += quantity;
            System.out.println(quantity + " unit(s) restocked for " + name + " (ID: " + productId + ").");
        }
    }

    public void displayProduct() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: $" + String.format("%.2f", price));
        System.out.println("Quantity in stock: " + quantityInStock);
        System.out.println("-----------------------------");
    }

    public String getProductId() {
        return productId;
    }

    public int getQuantityInStock() {
        return quantityInStock;
    }
}
