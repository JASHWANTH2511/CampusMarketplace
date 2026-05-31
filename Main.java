import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MarketplaceManager manager =
                new MarketplaceManager();

        while (true) {

            System.out.println("\n==============================");
            System.out.println("     CAMPUS MARKETPLACE");
            System.out.println("==============================");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Category Report");
            System.out.println("6. Exit");

            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();

            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Product ID : ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Product Name : ");
                    String name = sc.nextLine();

                    System.out.print("Enter Category : ");
                    String category = sc.nextLine();

                    System.out.print("Enter Price : ");
                    double price = sc.nextDouble();

                    sc.nextLine();

                    System.out.print("Enter Seller Name : ");
                    String sellerName = sc.nextLine();

                    System.out.print("Enter Contact Number : ");
                    String contactNumber = sc.nextLine();

                    Product product =
                            new Product(
                                    id,
                                    name,
                                    category,
                                    price,
                                    sellerName,
                                    contactNumber
                            );

                    manager.addProduct(product);

                    break;

                case 2:

                    manager.viewProducts();
                    break;

                case 3:

                    System.out.print(
                            "Enter Product Name : ");

                    String searchName =
                            sc.nextLine();

                    manager.searchProduct(searchName);

                    break;

                case 4:

                    System.out.print(
                            "Enter Product ID : ");

                    int deleteId =
                            sc.nextInt();

                    manager.deleteProduct(deleteId);

                    break;

                case 5:

                    manager.categoryReport();
                    break;

                case 6:

                    System.out.println(
                            "Thank You!");

                    sc.close();
                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice!");
            }
        }
    }
}