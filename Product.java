public class Product {

    private int id;
    private String name;
    private String category;
    private double price;
    private String sellerName;
    private String contactNumber;

    public Product(int id, String name, String category,
                   double price, String sellerName,
                   String contactNumber) {

        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.sellerName = sellerName;
        this.contactNumber = contactNumber;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public String getSellerName() {
        return sellerName;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    @Override
    public String toString() {

        return "ID : " + id +
                "\nProduct : " + name +
                "\nCategory : " + category +
                "\nPrice : ₹" + price +
                "\nSeller : " + sellerName +
                "\nContact : " + contactNumber +
                "\n---------------------------";
    }
}