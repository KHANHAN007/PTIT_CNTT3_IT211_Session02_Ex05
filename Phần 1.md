Phân tích logic

Thiết kế API:

POST /api/genie/wishes/item
POST /api/genie/wishes/status
GET  /api/genie/wishes/lucky-message
GET  /api/genie/history

Ý nghĩa:

POST /item: ước tạo một vật phẩm.
POST /status: ước đổi trạng thái.
GET /lucky-message: ước nhận một lời khuyên may mắn.
GET /history: xem lịch sử điều ước.

HTTP Status Code:

200 OK              Điều ước thành công
201 Created         Tạo item thành công
400 Bad Request     Dữ liệu gửi lên không hợp lệ
403 Forbidden       Hết lượt ước hoặc điều ước bị cấm

Ví dụ điều ước bị cấm:

"ước có thêm 100 điều ước"
"ước giàu ngay lập tức"

Lịch sử điều ước có thể lưu bằng List<WishHistory> trong memory. Mỗi lần request thành công hoặc bị từ chối thì thêm một dòng lịch sử.