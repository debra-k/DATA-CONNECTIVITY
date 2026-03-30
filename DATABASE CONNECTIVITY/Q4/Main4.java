public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("P001", "Laptop", 950.00, 12);
        Product p2 = new Product("P002", "Smartphone", 550.00, 8);
        Product p3 = new Product("P003", "Headphones", 45.00, 20);
        Product p4 = new Product("P004", "Keyboard", 30.00, 5);

        Store store = new Store(10);
        store.addProduct(p1);
        store.addProduct(p2);
        store.addProduct(p3);
        store.addProduct(p4);

        store.sellProduct("P001", 3);
        store.sellProduct("P002", 4);
        store.sellProduct("P004", 2);

        p3.restock(5);
        p4.restock(10);

        store.listLowStock();
    }
}
