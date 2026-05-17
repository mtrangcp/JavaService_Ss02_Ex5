Phần 1 - Thiết kế Hệ thống & Phân tích logic
1. Thiết kế các Endpoint "Điều ước" và HTTP Methods
Điều ước 1 (POST /api/v1/genie/wishes/career): Khởi tạo một cơ hội sự nghiệp mới (Tạo tài nguyên - POST).

Điều ước 2 (PUT /api/v1/genie/wishes/health): Cải thiện chỉ số sức khỏe hiện tại của bản thân (Cập nhật tài nguyên - PUT).

Điều ước 3 (GET /api/v1/genie/wishes/wisdom): Nhận một lời khuyên thông thái ngẫu nhiên từ Thần đèn (Lấy dữ liệu - GET).

2. Lựa chọn HTTP Status Codes cho các kịch bản nghiệp vụ
   Thành công (200 OK / 201 Created): Trả về 201 Created cho điều ước tạo sự nghiệp mới, 
200 OK cho điều ước cập nhật sức khỏe hoặc nhận lời khuyên.

Hết lượt ước hoặc Ước điều cấm (403 Forbidden): Luật của Thần đèn là tuyệt đối. Khi người dùng cố tình ước điều thứ 4, 
hoặc ước những điều vi phạm quy tắc (như ước có thêm lượt), Server sẽ trả về mã 403 Forbidden vì Client không có quyền thực hiện hành động này.

Dữ liệu không hợp lệ (400 Bad Request): Nếu người dùng gửi một điều ước thiếu thông tin bắt buộc 
(ví dụ: muốn có sự nghiệp nhưng không điền tên công việc mong muốn), Server trả về 400 Bad Request.

3. Lưu trữ và truy xuất lịch sử điều ước
   Sử dụng một cấu trúc dữ liệu List<WishLog> lưu trong bộ nhớ tạm thời (In-Memory). Mỗi lần có request gọi tới bất kỳ 
endpoint nào (dù thành công hay thất bại), hệ thống sẽ ghi nhận lại các thông tin: Thời gian, Tên điều ước, Trạng thái 
(Thành công/Bị từ chối), và Phản hồi của Thần đèn. Lịch sử này được truy xuất qua endpoint: GET /api/v1/genie/history.



