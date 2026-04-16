package com.Ss8.Ex2;

public class PhanTich {
//    Đây là phân tích và giải pháp để khắc phục trải nghiệm người dùng cho bộ phận HR, giúp hệ thống hoạt động đúng theo luồng xử lý lỗi của Spring MVC và Thymeleaf.
//    Phần 1: Phân tích lỗi
//    Lý do hệ thống quăng lỗi 400 Bad Request và hiển thị trang trắng thay vì quay lại form là do thứ tự các tham số trong phương thức saveEmployee.
//    Trong Spring MVC, đối tượng BindingResult phải được đặt ngay lập tức (ngay phía sau) đối tượng mà nó kiểm tra validation (trong trường hợp này là EmployeeDto).
//    Lỗi trong code của bạn: Bạn đang đặt Model model xen giữa EmployeeDto và BindingResult.
//    Hậu quả: Spring không thể liên kết kết quả validation của employee vào bindingResult. Khi quá trình validation thất bại, Spring sẽ không tìm thấy chỗ để chứa lỗi, mặc định nó sẽ ném ra ngoại lệ MethodArgumentNotValidException (hoặc BindException), dẫn đến trình duyệt nhận về lỗi 400 và hiển thị trang trắng mặc định của server.
//    Vì bạn đặt Model model xen giữa, Spring sẽ không thể kết nối kết quả validate của employee vào bindingResult.
//    Khi Spring thấy có lỗi validation mà không tìm thấy BindingResult nằm ngay kế sau để "hứng" lỗi,
//    nó sẽ mặc định ném ra một ngoại lệ (thường là BindException hoặc MethodArgumentNotValidException).
//    Kết quả là Spring tự trả về lỗi HTTP 400 (Bad Request)
//    trước khi kịp chạy vào dòng code if (bindingResult.hasErrors()) của bạn.
}
