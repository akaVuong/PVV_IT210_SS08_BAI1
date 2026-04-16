Phần 1 -- Phân tích logic

1.  Lọt khoảng trắng vào Database

- Trong AddressDto, bạn đang dùng @NotNull. Annotation này chỉ kiểm tra biến có phải null hay không.

- Nếu người dùng nhập \" \" (toàn khoảng trắng), giá trị không phải null → vẫn hợp lệ. Kết quả là chuỗi trắng tinh được lưu xuống Database.

2.  Không chặn được request từ Postman gây lỗi 500

- Khi hacker gửi request thiếu trường hoặc sai định dạng JSON, Spring cố gắng bind dữ liệu vào AddressDto.

- Vì chỉ có @NotNull, nên nếu field không tồn tại hoặc kiểu dữ liệu không khớp, quá trình binding có thể ném ra lỗi runtime (ví dụ HttpMessageNotReadableException) → hệ thống trả về 500 Internal Server Error thay vì thông báo validation rõ ràng.

- Nguyên nhân: chưa kích hoạt Bean Validation đúng chuẩn (@Valid) trong Controller, nên Spring không thực hiện kiểm tra dữ liệu trước khi vào logic.
