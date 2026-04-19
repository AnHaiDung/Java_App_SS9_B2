1. Tại sao if (guestName == null) bị vô dụng:
- Xảy ra do cơ chế mặc định của annotation @CookieValue:
Nếu trình duyệt của khách hàng không gửi kèm Cookie guest_name trường hợp khách truy cập lần đầu, Spring Boot sẽ thực hiện việc kiểm tra trước khi gọi hàm homePage. Vì không tìm thấy Cookie, nó ngắt quãng ngay lập tức để báo lỗi MissingRequestCookieException dẫn đến lỗi 400.