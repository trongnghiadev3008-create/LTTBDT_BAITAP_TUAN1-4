# BÁO CÁO CHI TIẾT BÀI TẬP TUẦN 02

## 1. Bài thực hành 03: Máy tính mini (Calculator)
- **Mục tiêu:** Xử lý nhập liệu từ `OutlinedTextField`, quản lý trạng thái (`State`), tương tác chọn phép toán và hiển thị kết quả ngay lập tức.
- **Giải thích các hàm chính:**
  - `Practice3Screen()`: Quản lý trạng thái (`number1`, `number2`, `resultText`) bằng `remember { mutableStateOf("") }`.
  - `calculate(operator)`: Ép kiểu chuỗi sang số bằng `toDoubleOrNull()`, dùng `when` tính toán (+, -, *, /) và bắt lỗi chia cho 0.
  - `CalculatorButton()`: Nút bấm tái sử dụng nhận sự kiện qua `onClick: () -> Unit`.
- **Kết quả (Output):**


![Kết quả Thực hành 03](output_bai3.1.png)

---

## 2. Bài 1: Vòng lặp for và kiểu Nullable
- **Mục tiêu:** Quản lý dữ liệu sinh viên có trường rỗng (`null`), áp dụng toán tử Elvis `?:` và vòng lặp `for`.
- **Giải thích các hàm chính:**
  - `data class Student`: Khai báo `email: String?` và `phone: String?` cho phép nhận giá trị `null`.
  - Vòng lặp `for`: Duyệt danh sách để vẽ thẻ sinh viên và đếm số lượng sinh viên thiếu email (`if (s.email == null)`).
  - Toán tử Elvis `?:`: Thay thế giá trị `null` bằng chuỗi `"Chưa cập nhật"`.
- **Kết quả (Output):**


![Kết quả Bài 1](output_bai3.2.png)

---

## 3. Bài 2: Câu lệnh if / else - Xếp loại học lực
- **Mục tiêu:** Xếp loại học lực từ điểm số và đổi màu giao diện động bằng `if-else`.
- **Giải thích các hàm chính:**
  - `getRankName(score)`: Kiểm tra điều kiện điểm số bằng chuỗi `if - else if - else` để trả về xếp loại (Giỏi, Khá, TB, Yếu, Không hợp lệ).
  - `getRankTextColor(score)` & `getRankBgColor(score)`: Lựa chọn màu sắc chữ và màu nền tương ứng bằng `if`.
- **Kết quả (Output):**


![Kết quả Bài 2](output_bai3.3.png)

---

## 4. Bài 3: Tổng hợp (for + if + nullable) - Bảng điểm lớp
- **Mục tiêu:** Tổng hợp thuật toán tính điểm trung bình (bỏ qua sinh viên chưa có điểm), đếm sinh viên giỏi, sinh viên chưa có điểm và tìm điểm cao nhất.
- **Giải thích các hàm chính:**
  - Vòng lặp `for + if`: Duyệt danh sách, chỉ cộng dồn điểm và tăng biến đếm khi `score != null`.
  - `String.format("%.2f", avgScore)`: Làm tròn điểm trung bình lớp 2 chữ số thập phân (`6.63`).
  - Tái sử dụng hàm xếp loại của Bài 2.
- **Kết quả (Output):**


![Kết quả Bài 3](output_bai3.4.png)