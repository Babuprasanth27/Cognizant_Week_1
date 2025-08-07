import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Total Number of Products to be added : ");
        int numberOfProducts = sc.nextInt();
        sc.nextLine();

        Product[] products = new Product[numberOfProducts];

        for (int i = 0; i < numberOfProducts; i++) {
            System.out.println("\nEnter details for product " + (i + 1) + " : ");

            System.out.print("Product ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Product Name: ");
            String name = sc.nextLine();

            System.out.print("Category: ");
            String category = sc.nextLine();

            products[i] = new Product(id, name, category);
        }

        System.out.print("\nEnter the Product Name to be searched: ");
        String searchName = sc.nextLine();

        System.out.println("\nLinear Search : ");
        Product linearSearchResult = LinearSearch.linearSearch(products, searchName);
        if (linearSearchResult != null) {
            System.out.println("Product found: ");
            System.out.println(linearSearchResult.printProduct());
        } else {
            System.out.println("Product not found.");
        }

        System.out.println("\nBinary Search : ");
        Product binarySearchResult = BinarySearch.binarySearch(products, searchName);
        if (binarySearchResult != null) {
            System.out.println("Product found: ");
            System.out.println(binarySearchResult.printProduct());
        } else {
            System.out.println("Product not found.");
        }


    }
}
