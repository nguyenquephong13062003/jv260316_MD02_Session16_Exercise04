import java.util.List;
import java.util.function.Predicate;

@FunctionalInterface
public interface ProductProcessor {

    // 1. Phương thức abstract (Chỉ có 1 phương thức abstract nên thoả mãn Functional Interface)
    double calculateTotalValue(List<Product> products);

    // 2. Phương thức static (Java 8) in danh sách sản phẩm bằng forEach và Method Reference
    static void printProductList(List<Product> products) {
        if (products != null) {
            products.forEach(System.out::println);
        }
    }

    // 3. Phương thức default (Java 8) kiểm tra có sản phẩm đắt tiền không
    default boolean hasExpensiveProduct(List<Product> products) {
        if (products == null || products.isEmpty()) return false;

        // Sử dụng Predicate để định nghĩa điều kiện lọc (Giá > 100)
        Predicate<Product> isExpensive = product -> product.getPrice() > 100;

        // Sử dụng Stream API và anyMatch để kiểm tra nhanh
        return products.stream().anyMatch(isExpensive);
    }
}