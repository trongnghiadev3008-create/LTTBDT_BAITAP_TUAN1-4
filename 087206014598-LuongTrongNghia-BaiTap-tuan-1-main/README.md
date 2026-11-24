# Bài tập Tuần 1 - Lập trình thiết bị di động

- **Họ và tên:** Lương Trọng Nghĩa
- **MSSV:** 087206014598


---

## Câu 1: Mong muốn và định hướng của bạn là gì sau khi học xong môn học?

Trở thành lập trình viên di động có thể tạo ra ứng dụng phục vụ lợi ích cộng đồng 

Về định hướng, em có những dự định như sau:

- **Ngắn hạn:** Hoàn thành tốt các bài tập và đồ án của môn học
- **Trung hạn:** Tự làm thêm một vài ứng dụng cá nhân  để xây dựng portfolio, đồng thời tìm hiểu thêm Kotlin và Jetpack Compose .
- **Dài hạn:** Em hướng tới việc trở thành lập trình viên di động (Mobile Developer), đi thực tập tại các công ty phần mềm khi còn là sinh viên, sau đó làm việc chuyên nghiệp trong lĩnh vực phát triển ứng dụng. Ngoài ra, em cũng muốn tìm hiểu thêm về các framework đa nền tảng như Flutter để mở rộng cơ hội nghề nghiệp.

---

## Câu 2: Theo bạn, trong tương lai gần (10 năm) lập trình di động có phát triển không? Giải thích tại sao?

Theo em, lập trình di động chắc chắn sẽ tiếp tục phát triển mạnh trong 10 - 20 năm  tới, vì các lý do sau:

1. Điện thoại thông minh đã trở thành vật dụng không thể thiếu. Hầu hết các hoạt động hằng ngày như nhắn tin, mua sắm, thanh toán, học tập, giải trí, di chuyển đều được thực hiện trên điện thoại. Nhu cầu về ứng dụng di động vì vậy luôn rất lớn và ngày càng đa dạng.

2. Hạ tầng công nghệ ngày càng tốt hơn.  phần cứng điện thoại mạnh hơn và pin tốt hơn cho phép tạo ra những ứng dụng phức tạp hơn như thực tế tăng cường (AR), game đồ họa cao, xử lý video và nhận diện hình ảnh ngay trên thiết bị.

3. Trí tuệ nhân tạo (AI) được tích hợp vào ứng dụng di động. Các ứng dụng đang dần có trợ lý ảo, dịch thuật, nhận diện giọng nói, gợi ý thông minh. Điều này tạo ra nhiều việc làm mới và đòi hỏi lập trình viên di động biết kết hợp với AI.

4. Mở rộng sang nhiều loại thiết bị. Ngoài điện thoại, kỹ năng lập trình di động còn dùng được cho đồng hồ thông minh, TV, ô tô thông minh, thiết bị IoT và máy tính bảng, nên phạm vi ứng dụng rộng hơn.

5. Nhiều lĩnh vực chuyển đổi số mạnh mẽ. Ngân hàng số, thương mại điện tử, y tế từ xa, giáo dục trực tuyến, giao thông thông minh đều ưu tiên phát triển trên di động, nhất là ở Việt Nam, nơi tỷ lệ người dùng smartphone cao và thói quen thanh toán không tiền mặt ngày càng phổ biến.

6. Công cụ phát triển ngày càng hiện đại.Sự ra đời của Kotlin, Jetpack Compose, Flutter, React Native giúp việc phát triển nhanh hơn, dễ bảo trì hơn và có thể chạy trên nhiều nền tảng cùng lúc.





## Câu 3: Ứng dụng Profile 

Ứng dụng hiển thị giao diện hồ sơ gồm: nút quay lại, nút chỉnh sửa, logo UTH, ảnh đại diện hình tròn, họ tên và mã số sinh viên.

**Ảnh chụp màn hình ứng dụng:**

![hoan-thanh.png](hoan-thanh.png)

**Công nghệ sử dụng:** Android Studio, ngôn ngữ Java, giao diện XML (ConstraintLayout, CardView).

**Cấu trúc chính:**

- `app/src/main/java/com/example/profileapp/MainActivity.java`: xử lý sự kiện hai nút
- `app/src/main/res/layout/activity_main.xml`: giao diện chính
- `app/src/main/res/drawable/`: ảnh đại diện, logo và các icon
