import java.util.Arrays;
public class BinarySearch {

        public static Product binarySearch(Product[] products, String productName) {

            Arrays.sort(products);

            int left = 0, right = products.length - 1;

            while (left <= right) {
                int mid = (left + right) / 2;
                int compareResult = products[mid].productName.compareToIgnoreCase(productName);

                if (compareResult == 0) {
                    return products[mid];
                } else if (compareResult < 0) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

            return null;
        }
}


