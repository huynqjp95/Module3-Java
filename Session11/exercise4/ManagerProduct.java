package Session11.exercise4;

import java.util.HashMap;
import java.util.Map;

public class ManagerProduct {
    private HashMap<String,Product> manager;

    public ManagerProduct() {
        this.manager = new HashMap<>();
    }

    public HashMap<String, Product> getManager() {
        return manager;
    }

    public void setManager(HashMap<String, Product> manager) {
        this.manager = manager;
    }

    public boolean isEmpty () {
        return this.manager.isEmpty();
    }

    public boolean productIsExist(String id) {
        return this.manager.containsKey(id);
    }

    public void addProduct (String key,Product product) {
        this.manager.put(key,product);
    }

    public void editProduct(String key, String name, double price) {
        Product edit = this.manager.get(key);
        edit.setName(name);
        edit.setPrice(price);
    }

    public boolean deleteProduct (String key) {
        Product delete = this.manager.remove(key);
        return delete != null; // kiểm tra delete không bằng null thì true
    }

    public boolean displayProducts () {
        if (isEmpty()) {
            System.out.println("Chưa có sản phẩm !");
            return false;
        }
        for (Map.Entry<String, Product> e : this.manager.entrySet()) {
            System.out.println(e.getValue());
        }
        return true;
    }

    public void filterByPrice(double priceCompare){
        this.manager.values().stream()
                .filter(p -> p.getPrice() > priceCompare)
                .forEach(System.out::println);
    }

    public double calculateTotalAmount () {
        return this.manager.values().stream()
                .map(p -> p.getPrice())  // reference method -> Product::getPrice
                .reduce(0.0,(sum,price) -> sum + price);
    }

}
