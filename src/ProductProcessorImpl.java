import java.util.List;

public class ProductProcessorImpl implements ProductProcessor {

    @Override
    public double calculateTotalValue(List<Product> products) {
        if (products == null || products.isEmpty()) return 0.0;

        // Sử dụng Stream API: map dữ liệu sang DoubleStream và gọi sum()
        return products.stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }
}