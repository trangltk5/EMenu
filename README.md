# 🍽 EMenu - Ứng Dụng Thực Đơn Điện Tử (Android)

> Ứng dụng quản lý và hiển thị thực đơn nhà hàng trên Android được xây dựng bằng **Java**, sử dụng `RecyclerView`, thư viện tải ảnh **Glide** và hộp thoại thêm món tùy chỉnh.

## ✨ Tính năng chính

- **Hiển thị danh sách món ăn trực quan:** Mỗi món ăn (`MonAn`) gồm mã món, tên món, mô tả, giá tiền và hình ảnh minh họa.
- **Thêm món ăn mới qua Custom Dialog (`DialogThemMonAn`):** Nhấn nút `FloatingActionButton` để mở hộp thoại nhập thông tin món ăn mới.
- **Chọn ảnh từ thiết bị:** Tích hợp `ActivityResultContracts.StartActivityForResult` cho phép người dùng chọn ảnh trực tiếp từ thư viện/tệp tin trên máy.
- **Tối ưu hiển thị ảnh:** Sử dụng thư viện **Glide** trong `MonAnAdapter` để tải và cache hình ảnh mượt mà trên `RecyclerView`.

## 🛠 Công nghệ sử dụng

- **Ngôn ngữ:** Java
- **UI:** RecyclerView, Material Components (`FloatingActionButton`), Custom Dialog
- **Thư viện bên thứ 3:** Glide (`com.bumptech.glide:glide`)

## 📂 Cấu trúc chính

- `MainActivity.java`: Khởi tạo danh sách món ăn mẫu, xử lý launcher chọn ảnh từ thiết bị.
- `MonAn.java`: Model dữ liệu món ăn.
- `MonAnAdapter.java`: Adapter kết nối dữ liệu lên `RecyclerView` và load ảnh bằng Glide.
- `DialogThemMonAn.java`: Hộp thoại tùy chỉnh để thêm món mới và xem trước ảnh đã chọn.
