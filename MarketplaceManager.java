import java.util.ArrayList;
import java.util.HashMap;

public class MarketplaceManager {

    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product) {

        products.add(product);
        System.out.println("Product Added Successfully!");
    }

    public void viewProducts() {

        if (products.isEmpty()) {

            System.out.println("No Products Available.");
            return;
        }

        System.out.println("\n===== Product List =====");

        for (Product product : products) {
            System.out.println(product);
        }
    }

    public void searchProduct(String productName) {

        boolean found = false;

        for (Product product : products) {

            if (product.getName()
                    .equalsIgnoreCase(productName)) {

                System.out.println(product);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Product Not Found.");
        }
    }

    public void deleteProduct(int id) {

        for (int i = 0; i < products.size(); i++) {

            if (products.get(i).getId() == id) {

                products.remove(i);
                System.out.println("Product Deleted Successfully!");
                return;
            }
        }

        System.out.println("Product Not Found.");
    }

    public void categoryReport() {

        HashMap<String, Integer> report =
                new HashMap<>();

        for (Product product : products) {

            String category =
                    product.getCategory();

            report.put(
                    category,
                    report.getOrDefault(category, 0) + 1
            );
        }

        System.out.println("\n===== Category Report =====");

        if (report.isEmpty()) {

            System.out.println("No Products Available.");
            return;
        }

        for (String category : report.keySet()) {

            System.out.println(
                    category + " : " +
                            report.get(category)
                            + " Product(s)"
            );
        }
    }
}