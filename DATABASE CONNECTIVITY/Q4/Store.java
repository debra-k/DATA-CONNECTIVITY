public class Store {
    private Product[] inventory;
    private int productCount;

    public Store(int capacity) {
        inventory = new Product[capacity];
        productCount = 0;
    }

    public void addProduct(Product p) {
        if (productCount < inventory.length) {
            inventory[productCount++] = p;
            System.out.println("Added product: " + p.getProductId());
        } else {
            System.out.println("Store inventory is full. Cannot add " + p.getProductId());
        }
    }

    public void sellProduct(String productId, int quantity) {
        Product p = findProduct(productId);
        if (p != null) {
            p.sell(quantity);
        } else {
            System.out.println("Product with ID " + productId + " not found.");
        }
    }

    public void listLowStock() {
        System.out.println("Low-stock products (quantity < 10):");
        boolean found = false;
        for (int i = 0; i < productCount; i++) {
            if (inventory[i].getQuantityInStock() < 10) {
                inventory[i].displayProduct();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No low-stock products found.");
        }
    }

    private Product findProduct(String productId) {
        for (int i = 0; i < productCount; i++) {
            if (inventory[i].getProductId().equals(productId)) {
                return inventory[i];
            }
        }
        return null;
    }
}
