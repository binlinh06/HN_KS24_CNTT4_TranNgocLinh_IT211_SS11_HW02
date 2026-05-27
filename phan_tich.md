# Vận dụng cơ bản - Kiểm thử nghiệp vụ quản lý tồn kho sản phẩm

# 1. Phân tích logic lỗi

## 1.1. Yêu cầu nghiệp vụ

Hệ thống quản lý tồn kho phải đảm bảo:

- Không cho phép tồn kho âm
- Sản phẩm phải tồn tại trước khi cập nhật
- Mọi thay đổi tồn kho phải được lưu vào database

---

# 2. Phân tích lỗi trong phương thức updateStock

## Mã nguồn hiện tại

```java
public int updateStock(String productId, int quantityChange) {

    Optional<Product> productOpt = productRepository.findById(productId);

    if (productOpt.isEmpty()) {
        throw new IllegalArgumentException(
                "Product not found with ID: " + productId);
    }

    Product product = productOpt.get();

    int currentStock = product.getStockQuantity();

    int newStock = currentStock + quantityChange;

    if (newStock < 0) {

        throw new IllegalStateException(
                "Resulting stock would be negative");
    }

    product.setStockQuantity(newStock);

    // productRepository.save(product);

    return newStock;
}