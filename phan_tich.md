Phần 1 - Phân tích logic: Phân tích đoạn code TokenService được cung cấp. Xác định và mô tả chính xác tại sao người
dùng lại phải đăng nhập lại chỉ sau 30 giây, trong khi yêu cầu nghiệp vụ ban đầu là Access Token phải có thời hạn 15
phút (như đã nêu trong tài liệu Lesson 01).

Trả lời:
vì trong đoạn code đang viết : private final long ACCESS_TOKEN_EXPIRATION_MS =
TimeUnit.SECONDS.t
oMillis(30);

-> tức là nó có 30*1000 = 30000 ms -> 30s
-> sai với yêu cầu nghiệp vụ ban đàu là Access Token phải có thời hạn 15 phút
Date expiryDate =
new Date(now.getTime()

+ ACCESS_TOKEN_EXPIRATION_MS);
  Token sẽ hết hạn sau 30 giây kể từ thời điểm tạo.
  Trong phương thức:
  public boolean validateToken(String token)
  hệ thống sẽ kiểm tra thời gian hết hạn của token. Sau 30 giây, token không còn hợp lệ và phương thức trả về falseDo đó
  người dùng liên tục bị hết phiên đăng nhập và phải đăng nhập lại sau khoảng 30 giây sử dụng hệ thống.