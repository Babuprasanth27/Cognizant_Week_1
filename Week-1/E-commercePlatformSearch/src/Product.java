public class Product implements Comparable<Product> {
    int productId;
    String productName;
    String category;

    public Product(int id, String name, String category)
    {
        this.productId = id;
        this.productName = name;
        this.category = category;
    }

    public String printProduct()
    {
        return "Product ID : " + productId + ", Name : " + productName + ", Category : " + category;
    }

    @Override
    public int compareTo(@org.jetbrains.annotations.NotNull Product other) {
        return this.productName.compareToIgnoreCase(other.productName);
    }
}
