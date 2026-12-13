# B3 — Kiểm thử điều hướng và vòng đời

Không tìm thấy tài liệu ProjectBackground trong repository; các kịch bản dưới đây theo yêu cầu card K4. Kết quả thực tế và đánh giá để trống cho đến khi kiểm thử trên thiết bị.

| Mã/Kịch bản | Bước | Kết quả mong đợi | Kết quả thực tế | Đạt/Không |
|---|---|---|---|---|
| TC-F17-04 | Từ Trang chủ mở Chi tiết, bấm Tủ lạnh, bấm Back | Mở gốc Tủ lạnh, tab sáng; Back không quay lại Chi tiết | | |
| TC-F17-05 | Ở màn con, bấm tab đang sáng | Trở về màn gốc của tab | | |
| BR-22 | Thêm chip, đổi tab rồi quay lại | Chip và gợi ý được giữ | | |
| Back | Mở Danh sách món → Chi tiết, bấm Back hai lần | Tab Trang chủ sáng ở mọi bước | | |
| Vòng đời | Xoay ở từng tab và màn danh sách, chi tiết, camera, thêm nguyên liệu | Không crash, không mất dữ liệu quan trọng | | |
| Giao diện | Kiểm tra chữ trên các màn | Nội dung không đổi | | |

Unit test: `./gradlew.bat testDebugUnitTest` — BUILD SUCCESSFUL. Chưa chạy trên thiết bị.
