# Báo cáo rà soát dự án

Ngày: 14/12/2026. Phạm vi: đối chiếu mã, tài liệu yêu cầu và kiểm thử tự động; chưa chạy ứng dụng trên thiết bị. Các đường dẫn mã dưới đây có gốc `app/src/main/`.

## Tóm tắt

- `gradlew.bat assembleDebug testDebugUnitTest lintDebug`: **BUILD SUCCESSFUL**; 140 unit test, 0 lỗi, 0 bỏ qua (16 bộ; tác vụ test UP-TO-DATE, số lấy từ XML); lint **0 Error, 220 Warning**. Không chạy lại toàn bộ test từ trạng thái sạch.
- Lint đáng quan tâm: thiếu `contentDescription` tại một số hình, ô ngày có `clickable` nhưng thiếu `focusable`; nhiều chuỗi hard-code/`SetTextI18n`; `notifyDataSetChanged` cập nhật toàn bộ danh sách. Không liệt kê cảnh báo thẩm mỹ hoặc phiên bản thư viện.
- Rủi ro chính: key nằm trong APK; nâng cấp từ CSDL phiên bản 1 không có migration; tìm bằng tủ lạnh không trả kết quả; độ khó hiển thị dữ liệu mẫu cố định; chưa có bằng chứng nghiệm thu UI trên máy.
- Kiểm tra chuỗi chỉ dấu key trong file tracked và `git log --all -S` không thấy kết quả; đây không phải quét toàn bộ dạng bí mật hay tất cả lịch sử ngoài các nhánh hiện có. `local.properties` được ignore. Không thấy `.idea`, `build`, `spoonacular_pack` được track; `Docs/Source_Code.md` được track, không đánh giá nội dung/kích thước. Log HTTP release tắt, log debug che header key.

## NGHIÊM TRỌNG

| ID | Nhóm | Mô tả ngắn | Bằng chứng | Tác động | Đề xuất sửa | Công sức |
|---|---|---|---|---|---|---|
| R-01 | a | Hai key được biên dịch vào ứng dụng qua BuildConfig, kể cả release | `app/build.gradle.kts:21`; `java/com/ute/cuuhotulanh/data/remote/gemini/GeminiClient.kt:17` | Người có APK có thể trích xuất key và dùng quota; ignore Git không bảo vệ APK | Đưa gọi API qua backend có kiểm soát, giới hạn/đổi key đã phân phối | L |
| R-02 | d | Chỉ đăng ký migration 2→3; lịch sử có DB version 1 | `java/com/ute/cuuhotulanh/data/local/AppDatabase.kt:12`, `:20`, `:49`; `git show 41de13c:app/src/main/java/com/ute/cuuhotulanh/data/local/AppDatabase.kt` | Người nâng cấp trực tiếp từ v1 không mở được Room, chặn dữ liệu và có thể crash | Thêm migration 1→2 đúng schema cũ và test nâng cấp 1→3 | M |
| R-03 | g | Không nhập chip nhưng tủ có nguyên liệu: Home cho chuyển màn, danh sách lại trả rỗng ngay | `java/com/ute/cuuhotulanh/ui/home/HomeViewModel.kt:168`; `java/com/ute/cuuhotulanh/ui/RecipeListViewModel.kt:38` | Không tìm được món từ tủ lạnh, sai luồng chính F04 | Truyền nguyên liệu tủ hoặc đọc Room khi danh sách chip rỗng; thêm test | M |
| R-04 | g | Độ khó chi tiết luôn lấy chữ mẫu “Khó”, không được bind theo món | `res/layout/fragment_recipe_detail.xml:212`; `java/com/ute/cuuhotulanh/ui/RecipeDetailFragment.kt:104` | Thông tin sai cho mọi món không phải mức này; không đạt F07 | Hiển thị “Chưa rõ” hoặc dữ liệu độ khó có nguồn đáng tin | S |

## KHÁ

| ID | Nhóm | Mô tả ngắn | Bằng chứng | Tác động | Đề xuất sửa | Công sức |
|---|---|---|---|---|---|---|
| R-05 | g | Danh sách tủ ưu tiên hạn dùng, không phải mới nhất lên đầu | `java/com/ute/cuuhotulanh/ui/fridge/FridgeFragment.kt:172`; `Docs/project_background.md:456`; `Docs/Task.txt:185` | Không đạt BR-12/TC-F09-05; hai tài liệu mâu thuẫn về thứ tự | Thống nhất tiêu chí nghiệm thu rồi thực hiện và test thứ tự | S |
| R-06 | b | Cache không lưu kết quả rỗng; nhiều lệnh cùng key đang chạy không được gộp | `java/com/ute/cuuhotulanh/data/repository/RecipeRepository.kt:35`, `:39`, `:42` | Tìm lại kết quả rỗng hoặc tìm đồng thời có thể tiêu quota lặp | Cache rỗng có TTL và gộp yêu cầu cùng key đang chạy | M |
| R-07 | b | HTTP 401 được báo lỗi máy chủ; 429 bị coi là hết lượt cả ngày; lỗi JSON có thể lộ thông điệp kỹ thuật | `java/com/ute/cuuhotulanh/data/remote/ApiResult.kt:34` | Khó xử lý sai key, giới hạn tốc độ hoặc lỗi dữ liệu khi demo | Phân loại 401, 402, 429, 5xx và lỗi parse; thông báo phù hợp | S |
| R-08 | c | Chip Home chỉ ở LiveData của ViewModel, không có SavedStateHandle | `java/com/ute/cuuhotulanh/ui/home/HomeViewModel.kt:93` | Hệ thống hủy process có thể làm mất danh sách nguyên liệu đang nhập | Lưu/khôi phục state qua SavedStateHandle | S |
| R-09 | b | Camera giải mã và xoay ảnh gốc trên main thread trước khi thu nhỏ | `java/com/ute/cuuhotulanh/ui/camera/CameraScanController.kt:71`, `:77` | Ảnh độ phân giải cao có thể gây giật/ANR hoặc áp lực bộ nhớ | Decode lấy mẫu và xử lý ảnh trên dispatcher nền | M |
| R-10 | d | Ngày hết hạn lưu chuỗi; ngày sai bị bỏ qua và chuẩn hóa thành rỗng | `java/com/ute/cuuhotulanh/data/local/IngredientDao.kt:156`; `java/com/ute/cuuhotulanh/ui/fridge/FridgeFragment.kt:203` | Dữ liệu sai hoặc không có hạn không được cảnh báo sắp hết hạn | Validate tại ranh giới lưu; chuyển sang kiểu ngày chuẩn và migration | M |
| R-11 | d | Lưu nhanh từ camera cho phép hạn rỗng | `java/com/ute/cuuhotulanh/ui/fridge/FridgeViewModel.kt:59` | Nguyên liệu không có hạn không được cảnh báo, khác BR-14/F11 | Cho người dùng xác nhận hạn trước khi lưu hoặc quy định rõ ngoại lệ | M |
| R-12 | g | Bấm tìm khi không chip và tủ rỗng bị chặn thay vì mở màn kết quả | `java/com/ute/cuuhotulanh/ui/home/HomeViewModel.kt:168`; `Docs/project_background.md:567` | Không đạt TC-F04-02 theo đặc tả hiện tại | Thống nhất đặc tả và thực hiện đúng hành vi được duyệt | S |
| R-13 | g | `RecipeListFragment` tự lọc thay vì dùng `RecipeFilters`; không thấy chip lọc dùng nguyên liệu sắp hết hạn | `java/com/ute/cuuhotulanh/ui/RecipeListFragment.kt:97`; `res/layout/fragment_recipe_list.xml:121`; `Docs/Task.txt:230` | Thiếu tiêu chí Sprint 2, test util không bảo đảm UI dùng cùng logic | Nối bộ lọc chung vào màn và bổ sung chip được yêu cầu | M |
| R-14 | g | Lỗi đọc tủ ở chi tiết bị thay bằng danh sách rỗng | `java/com/ute/cuuhotulanh/ui/RecipeDetailViewModel.kt:41` | Khi Room lỗi, mọi nguyên liệu bị báo là thiếu thay vì thông báo lỗi | Hiển thị lỗi đọc tủ và cho thử lại | S |
| R-15 | i | Chưa có test UI/nghiệm thu thực chất hoặc migration test | `app/src/androidTest/java/com/ute/cuuhotulanh/ExampleInstrumentedTest.kt:18`; `java/com/ute/cuuhotulanh/data/local/AppDatabase.kt:13`; kết quả 140 unit test | Không chứng minh luồng F01–F18, nâng cấp dữ liệu và lỗi lifecycle | Thêm instrumented test luồng chính và Room MigrationTest | L |
| R-16 | h | Thiếu nhãn truy cập cho một số ảnh; ô ngày clickable không focusable; nhiều chuỗi UI hard-code | `res/layout/fragment_fridge.xml:41`; `res/layout/fragment_add_ingredient.xml:286`; `app/build/reports/lint-results-debug.txt` | TalkBack/bàn phím khó sử dụng, khó quản lý bản dịch | Bổ sung nhãn/focus phù hợp, đánh dấu ảnh trang trí và đưa chuỗi vào resource | M |
| R-17 | e | Backup được bật với quy tắc mẫu không giới hạn nội dung | `AndroidManifest.xml:10`; `res/xml/backup_rules.xml:8`; `res/xml/data_extraction_rules.xml:6` | Dữ liệu tủ và yêu thích có thể được sao lưu/chuyển thiết bị ngoài dự kiến | Xác định chính sách dữ liệu rồi loại trừ hoặc tắt backup phù hợp | S |
| R-18 | f | WorkManager tính 08:00 chỉ khi tạo lịch, sau đó lặp mỗi 24 giờ và KEEP | `java/com/ute/cuuhotulanh/worker/ExpiryScheduler.kt:33`, `:53`, `:80` | Đổi múi giờ/DST hoặc hệ điều hành trì hoãn có thể làm lệch giờ thông báo | Đặt lại lịch theo giờ địa phương khi đổi múi giờ; tài liệu hóa độ trễ | M |
| R-19 | i | README còn mô tả món giả ở Yêu thích và bỏ trống chi phí endpoint | `README.md:146`, `:170`; `Docs/Task.txt:47` | Dễ hiểu sai trạng thái triển khai và chưa chứng minh quota thực tế | Cập nhật hướng dẫn, đo quota thực tế và ghi giới hạn | S |

## Yêu cầu chưa đạt/chưa xác minh

- **Không đạt theo mã:** BR-12/F09/TC-F09-05: R-05; F04/TC-F04-02: R-03, R-12; F07/TC-F07-01: R-04. Task Sprint 2 về bộ lọc/chip hết hạn: R-13. Task yêu cầu ngày thật: R-10; dữ liệu lưu nhanh không có hạn: R-11. Điều kiện không lộ key cần phân biệt Git với APK: R-01.
- **Chưa xác minh bằng nghiệm thu thực thi:** BR-01–BR-11, BR-13–BR-22; F01–F03, F05–F06, F08, F10–F18 và các phần còn lại của F04, F07, F09. Chưa chạy bộ TC-F01-01–06, TC-F02-01–05, TC-F03-01–02, TC-F04-01–03, TC-F05-01–04, TC-F06-01–05, TC-F07-01–04, TC-F08-01–04, TC-F09-01–05, TC-F10-01–03, TC-F11-01–08, TC-F12-01–05, TC-F13-01–04, TC-F14-01–04, TC-F15-01–02, TC-F16-01–05, TC-F17-01–03, TC-F18-01–04 trên thiết bị; các lỗi mã nêu trên không đồng nghĩa đã chạy và chấm FAIL từng TC.
- **Chưa có bằng chứng:** kết quả Phần B, test tay trường hợp biên, video 6 màn, slide và báo cáo cuối kỳ theo `Docs/Task.txt:310`, `:336`; không suy luận chúng không tồn tại ngoài repo.
- **Mâu thuẫn phạm vi:** `Docs/project_background.md:90`, `:230` xem camera là trong phạm vi, còn `Docs/Task.txt:252` ghi không bắt buộc; Task bỏ WorkManager (`:254`) dù mã có triển khai. Không coi thông báo F19 là yêu cầu bắt buộc trong hai tài liệu này.

## Chỉ kiểm tra được trên máy thật

- [ ] Demo Home → tìm món → chi tiết → yêu thích; thử tủ rỗng/có dữ liệu, lọc, offline, key sai và hết quota.
- [ ] Camera: cấp/từ chối/không hỏi lại, chụp ảnh lớn, fallback khi Gemini lỗi, xoay màn và rời màn khi đang xử lý.
- [ ] Cài bản cũ có dữ liệu rồi nâng cấp; xoay màn, đưa app nền và khôi phục sau process death.
- [ ] Kiểm tra TalkBack, bàn phím, chữ lớn và tên món dài trên các màn.
- [ ] Thông báo: Android 13+ từ chối/cấp quyền, Doze, đổi múi giờ, chống lặp và chạm mở đúng tab tủ lạnh.
