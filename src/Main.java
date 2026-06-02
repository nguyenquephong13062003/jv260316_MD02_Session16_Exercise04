import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Tạo danh sách sản phẩm mẫu
        List<Product> products = Arrays.asList(
                new Product("Chuột máy tính", 25.5),
                new Product("Bàn phím cơ", 80.0),
                new Product("Màn hình", 150.0),
                new Product("Tai nghe", 45.0)
        );

        // Khởi tạo đối tượng xử lý
        ProductProcessor processor = new ProductProcessorImpl();

        // 1. In toàn bộ danh sách bằng phương thức static
        System.out.println("--- DANH SÁCH SẢN PHẨM ---");
        ProductProcessor.printProductList(products);

        // 2. Kiểm tra có sản phẩm > 100 hay không
        System.out.println("\n--- KIỂM TRA SẢN PHẨM ĐẮT TIỀN ---");
        if (processor.hasExpensiveProduct(products)) {
            System.out.println("Có sản phẩm đắt tiền (giá > 100) trong cửa hàng.");

            // Bổ sung thêm tính năng: In ra các sản phẩm đắt tiền bằng Stream filter (Tuỳ chọn thêm)
            products.stream()
                    .filter(p -> p.getPrice() > 100)
                    .forEach(p -> System.out.println(" -> " + p.getName() + " ($" + p.getPrice() + ")"));
        } else {
            System.out.println("Không có sản phẩm đắt tiền.");
        }

        // 3. Tính tổng giá trị sản phẩm
        System.out.println("\n--- TỔNG GIÁ TRỊ ---");
        double totalValue = processor.calculateTotalValue(products);
        System.out.println("Tổng giá trị các sản phẩm: $" + totalValue);
    }
}