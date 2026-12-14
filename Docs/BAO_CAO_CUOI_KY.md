# ĐẠI HỌC ĐÀ NẴNG
# TRƯỜNG ĐẠI HỌC SƯ PHẠM KỸ THUẬT
# KHOA CÔNG NGHỆ SỐ

# BÁO CÁO CUỐI KỲ
## MÔN LẬP TRÌNH TRÊN ĐIỆN THOẠI DI ĐỘNG

**Đề tài:** Cứu hộ tủ lạnh (Leftover Recipe Finder)

| | |
| :--- | :--- |
| Giảng viên hướng dẫn | ThS. Đỗ Phú Huy |
| Lớp học phần | 126LTTD03 |
| Nhóm | 07 |

**Nhóm sinh viên thực hiện**

| Họ và tên | MSSV |
| :--- | :--- |
| Nguyễn Bá Phát | 2415053122228 |
| Trần Đức Tài | 2415053122241 |
| Phạm Nhật Khoa | 2415053122221 |

---

## MỤC LỤC

- [CHƯƠNG 1. MÔ TẢ NỘI DUNG XÂY DỰNG ĐỀ TÀI](#chương-1-mô-tả-nội-dung-xây-dựng-đề-tài)
- [CHƯƠNG 2. THIẾT KẾ GIAO DIỆN VÀ CÁC THAO TÁC CỦA NGƯỜI DÙNG](#chương-2-thiết-kế-giao-diện-và-các-thao-tác-của-người-dùng)
- [CHƯƠNG 3. KIẾN TRÚC ỨNG DỤNG](#chương-3-kiến-trúc-ứng-dụng)
- [CHƯƠNG 4. CƠ SỞ DỮ LIỆU VÀ XỬ LÝ DỮ LIỆU](#chương-4-cơ-sở-dữ-liệu-và-xử-lý-dữ-liệu)
- [CHƯƠNG 5. CÀI ĐẶT CÁC TÍNH NĂNG](#chương-5-cài-đặt-các-tính-năng)
- [CHƯƠNG 6. KIỂM THỬ](#chương-6-kiểm-thử)
- [CHƯƠNG 7. TỔ CHỨC NHÓM VÀ QUY TRÌNH THỰC HIỆN](#chương-7-tổ-chức-nhóm-và-quy-trình-thực-hiện)
- [CHƯƠNG 8. KẾT LUẬN](#chương-8-kết-luận)
- [PHỤ LỤC. DANH SÁCH ẢNH CẦN CHÈN](#phụ-lục-danh-sách-ảnh-cần-chèn)

---

# CHƯƠNG 1. MÔ TẢ NỘI DUNG XÂY DỰNG ĐỀ TÀI

## 1.1. Giới thiệu đề tài

**Cứu Hộ Tủ Lạnh** (Leftover Recipe Finder) là ứng dụng Android hỗ trợ người dùng lựa chọn và chuẩn bị món ăn dựa trên nguyên liệu sẵn có. Người dùng nhập hoặc quét các nguyên liệu đang có; ứng dụng trả về danh sách món phù hợp kèm tên, hình ảnh, thời gian nấu, số nguyên liệu đã có / còn thiếu và công thức chế biến.

Đề tài xuất phát từ thực tế nhiều người — đặc biệt sinh viên, người đi làm, người sống một mình hoặc ở trọ — thường có thực phẩm lẻ trong tủ lạnh nhưng không biết kết hợp thành món. Các ứng dụng nấu ăn phổ biến thường đi theo chiều ngược: phải biết tên món rồi mới tra nguyên liệu. Điều này không phù hợp với tình huống “có gì trong tủ thì nấu món đó”.

Ứng dụng được xây dựng theo hướng đơn giản, giao diện tiếng Việt, thao tác một tay, nhằm tận dụng nguyên liệu sẵn có, giảm lãng phí thực phẩm và rút ngắn thời gian lên thực đơn.

## 1.2. Mục tiêu đề tài

**Mục tiêu chung:** xây dựng ứng dụng Android native giúp người dùng tận dụng nguyên liệu trong tủ lạnh để nấu ăn.

**Mục tiêu cụ thể đã thực hiện:**

1. Cho phép nhập nguyên liệu bằng gõ tay (chip, AutoComplete từ từ điển Việt–Anh) hoặc quét camera (CameraX + Gemini, dự phòng ML Kit).
2. Gọi Spoonacular API (`complexSearch`) để nhận danh sách món theo nguyên liệu tiếng Anh đã dịch; hiển thị ảnh, tên, thời gian, số nguyên liệu có/thiếu.
3. Lọc và sắp xếp kết quả: **Nấu nhanh** (≤ 15 phút) và **Ít nguyên liệu thiếu nhất**.
4. Xem chi tiết công thức: ảnh, mô tả, thời gian, khẩu phần, nguyên liệu đang có / còn thiếu (đối chiếu tủ lạnh), các bước nấu; dịch nội dung sang tiếng Việt bằng Gemini.
5. Quản lý tủ lạnh số trên Room: thêm / xem / sửa / xóa, cộng dồn khi trùng tên–đơn vị, lọc theo danh mục, sắp xếp theo hạn dùng, nhãn **Nên dùng sớm** (còn ≤ 3 ngày hoặc đã quá hạn).
6. Lưu / bỏ lưu món yêu thích trên Room; đồng bộ icon tim trên danh sách, chi tiết và tab Yêu thích.
7. Thông báo hết hạn hàng ngày bằng WorkManager (khoảng 08:00), mở thẳng tab Tủ lạnh khi chạm thông báo.
8. Áp dụng kỹ thuật Android đã học: Single-Activity + Multi-Fragment, ViewBinding, RecyclerView + Adapter, Extension Functions, Scope Functions, ViewModel + LiveData/Flow, bốn trạng thái UI (loading / empty / error / content), vòng đời Activity/Fragment.

## 1.3. Đối tượng và phạm vi sử dụng

**Đối tượng:** sinh viên, người đi làm, người sống một mình hoặc ở trọ; ưu tiên thao tác nhanh, hình ảnh minh họa, thông tin ngắn gọn.

**Trong phạm vi đã triển khai:**

- Android native, Kotlin, XML Layout (không dùng Jetpack Compose).
- Nhập nguyên liệu: gõ tay và quét camera.
- Tìm món theo nguyên liệu qua Spoonacular.
- Bộ lọc / sắp xếp kết quả; chi tiết công thức; dịch công thức tiếng Việt.
- Tủ lạnh số (CRUD, hạn dùng, cảnh báo); món yêu thích.
- Bottom Navigation 3 tab: Trang chủ / Tủ lạnh / Yêu thích.
- Quản lý trạng thái UI; dữ liệu cục bộ trên máy (không đăng nhập).

**Ngoài phạm vi:**

- Không xây dựng mạng xã hội, đánh giá món, chia sẻ công thức, livestream.
- Không tự xây dựng CSDL công thức toàn cục; món ăn lấy từ API bên thứ ba.
- Không lập kế hoạch bữa ăn theo tuần/tháng; không mua sắm / đặt hàng thực phẩm.
- Không hỗ trợ iOS / Web / Desktop.
- Không có tài khoản người dùng trên máy chủ.

## 1.4. Mô tả chức năng chính

Ứng dụng hoàn thành các nhóm chức năng nghiệp vụ F01–F18 và bổ sung F19 (thông báo hết hạn), dịch công thức, gợi ý hôm nay từ tủ lạnh.

| STT | Chức năng | Mô tả thực tế trong sản phẩm |
| :--- | :--- | :--- |
| 1 | Nhập nguyên liệu thủ công | Ô AutoComplete trên Trang chủ; thêm chip bằng nút “+” hoặc phím Done; chống trùng (không phân biệt hoa/thường, đã chuẩn hóa); tối đa 15 chip; xóa bằng nút X trên chip |
| 2 | Quét nguyên liệu | CameraX xin quyền CAMERA; gửi ảnh tới Gemini để nhận diện; dự phòng ML Kit Image Labeling; chọn nhãn thêm chip hoặc lưu tủ |
| 3 | Thêm nguyên liệu vào tủ từ Trang chủ | Liên kết mở màn Thêm nguyên liệu |
| 4 | Tìm món ăn | Nút “Tìm món ăn” truyền danh sách chip (hoặc dùng tủ khi có dữ liệu) sang màn kết quả |
| 5 | Danh sách món gợi ý | RecyclerView: ảnh (Glide), tên, thời gian, Có X / Thiếu Y, icon tim |
| 6 | Lọc & sắp xếp | Chip “Nấu nhanh” (1–15 phút), “Ít nguyên liệu thiếu nhất” (`sortedBy` số thiếu) |
| 7 | Chi tiết công thức | API `/recipes/{id}/information`; so Có/Thiếu với tủ + từ khóa tìm; strip HTML; dịch Gemini |
| 8 | Toggle yêu thích | Room `favorite_recipes`; không tạo bản ghi trùng (`OnConflict IGNORE` + toggle) |
| 9 | Tủ lạnh | Tổng số NL, số món nên dùng sớm, danh sách, FAB thêm |
| 10 | Lọc danh mục | Chip: Tất cả, Rau củ, Thịt, Nước, Trứng, Trái cây, Cá, Đồ khô, Khác (single-selection) |
| 11 | Thêm nguyên liệu | Form + DatePicker + validation Regex/lambda; lưu Room; cộng dồn khi trùng |
| 12 | Sửa / xóa | Mở form prefill; xác nhận trước khi xóa |
| 13 | Cảnh báo hạn dùng | Nhãn cam khi còn ≤ 3 ngày hoặc quá hạn; WorkManager nhắc mỗi ngày |
| 14–15 | Yêu thích | Danh sách từ Room, trạng thái rỗng, bỏ tim tại chỗ |
| 16 | Trạng thái UI | `StateLayout`: CONTENT / LOADING / EMPTY / ERROR + Thử lại |
| 17 | Bottom Navigation | 3 tab; mặc định Trang chủ; giữ chip/gợi ý khi đổi tab (ViewModel scope Activity) |
| 18 | Điều hướng & Back | `replace` + back stack; Back giao diện và phím hệ thống |
| 19 | Thông báo hết hạn | `ExpiryCheckWorker`, kênh `expiry_channel`, quyền POST_NOTIFICATIONS (Android 13+) |

## 1.5. Công nghệ và công cụ sử dụng

Nội dung dưới đây phản ánh **stack đã dùng trong mã nguồn**, không còn ở mức “dự kiến”.

| Thành phần | Công nghệ |
| :--- | :--- |
| Ngôn ngữ | Kotlin |
| Giao diện | XML Layout (ConstraintLayout, LinearLayout, MaterialCardView), ViewBinding |
| Điều hướng | Single-Activity (`MainActivity`) + Fragment, BottomNavigationView |
| Danh sách | RecyclerView, ListAdapter + DiffUtil (món trên Home), Adapter tủ lạnh / kết quả / yêu thích |
| Kiến trúc dữ liệu | Fragment → ViewModel → Repository → Room / Retrofit |
| Bất đồng bộ | Kotlin Coroutines, Flow, LiveData |
| CSDL cục bộ | Room 2.8.5 (`cuu_ho_tu_lanh.db`, version 3) |
| Mạng | Retrofit 2.11, Gson, OkHttp logging (debug BASIC, che header key) |
| API món ăn | Spoonacular Food API — `GET /recipes/complexSearch`, `GET /recipes/{id}/information` |
| Nhận diện & dịch | Google Gemini REST (`gemini-3.8-flash`); ML Kit Image Labeling / Translate làm dự phòng |
| Ảnh | Glide 4.16; CameraX 1.4.1 |
| Nền | WorkManager 2.10 (`ExpiryCheckWorker`) |
| Build | Android Studio, Gradle Kotlin DSL, AGP 9.4.1, KSP (Room) |
| SDK | minSdk 24, targetSdk / compileSdk 37, Java 11 |
| Package | `com.ute.cuuhotulanh` |
| Kiểm thử | JUnit 4 (unit test), Espresso (instrumented khung) |

Khóa API đọc từ `local.properties` vào `BuildConfig` (`SPOONACULAR_KEY`, `GEMINI_KEY`); file này nằm trong `.gitignore`.

[ẢNH CẦN CHÈN / TẠO MỚI: Logo/icon ứng dụng ic_launcher — minh họa nhận diện sản phẩm]

---

# CHƯƠNG 2. THIẾT KẾ GIAO DIỆN VÀ CÁC THAO TÁC CỦA NGƯỜI DÙNG

## 2.1. Tổng quan về thiết kế giao diện

Giao diện được thiết kế theo hướng đơn giản, gần gũi không gian bếp. Hệ màu trong `res/values/colors.xml`:

| Token | Mã màu | Vai trò |
| :--- | :--- | :--- |
| `green_dark` | `#52794A` | Chủ đạo, text nhấn, icon |
| `green_light` / `banner_green` | `#EAF2E8` / `#EAF1E6` | Nền khối, tab đang chọn |
| `cream_bg` | `#F3F7F0` | Nền tổng thể |
| `orange` | `#F89F3A` | Thiếu nguyên liệu, Nên dùng sớm |
| `gray_dark` / `text_secondary` | `#555555` / `#6B6B6B` | Chữ chính / phụ |
| `red` | `#E53935` | Tim yêu thích |

**Bố cục:** thẻ bo góc, padding 16–24dp, Bottom Navigation 3 tab. **Typography:** tiêu đề lớn đậm, thân 13–14sp. **Ngôn ngữ UI:** tiếng Việt (“Hôm nay ăn gì?”, “Cho chúng tôi biết trong tủ lạnh có gì”).

So với báo cáo bài tập lần 2, sản phẩm đã triển khai đủ: tủ lạnh số, yêu thích, camera, gợi ý hôm nay từ dữ liệu API thật, dịch công thức, thông báo hết hạn.

## 2.2. Danh sách màn hình

Ứng dụng gồm **6 màn chính** và **1 màn phụ (camera)**.

| STT | Tên màn | Layout / Fragment | Mục đích | Cách truy cập |
| :--- | :--- | :--- | :--- | :--- |
| 1 | Trang chủ | `fragment_home.xml` / `HomeFragment` | Nhập chip, quét, gợi ý hôm nay, tìm món | Tab Trang chủ (mặc định) |
| 2 | Gợi ý tìm món | `fragment_recipe_list.xml` / `RecipeListFragment` | Kết quả API + lọc | Nút “Tìm món ăn” |
| 3 | Chi tiết công thức | `fragment_recipe_detail.xml` / `RecipeDetailFragment` | Công thức đầy đủ, dịch VI | Chọn một món |
| 4 | Tủ lạnh | `fragment_fridge.xml` / `FridgeFragment` | Quản lý NL, hạn dùng | Tab Tủ lạnh |
| 5 | Thêm / sửa nguyên liệu | `fragment_add_ingredient.xml` / `AddIngredientFragment` | Form CRUD | FAB hoặc từ Trang chủ; bấm item để sửa |
| 6 | Món yêu thích | `fragment_favorites.xml` / `FavoritesFragment` | Danh sách đã lưu | Tab Yêu thích |
| 7 | Quét camera | `fragment_camera_scan.xml` / `CameraScanFragment` | Nhận diện NL | Nút “Quét nguyên liệu” |

Khung chứa: `activity_main.xml` (`fragment_container` + `bottomNav`).

### 2.2.1. Trang chủ

[ẢNH CẦN CHÈN / TẠO MỚI: Screenshot Trang chủ — chip nguyên liệu, AutoComplete, nút Quét / Tìm món, khối Gợi ý hôm nay]

**Thao tác:**

1. Gõ tên nguyên liệu (gợi ý AutoComplete từ `ingredients_vi_en.json`) rồi nhấn **+** hoặc Done → tạo Chip.
2. Nhấn **×** trên Chip để xóa (BR-03).
3. Nhấn **Quét nguyên liệu** → màn camera (xin quyền CAMERA nếu chưa có).
4. Nhấn **+ Thêm nguyên liệu vào tủ** → `AddIngredientFragment`.
5. Nhấn **Tìm món ăn** → `RecipeListFragment` (nếu không có chip và tủ trống, hiển thị cảnh báo, không điều hướng).
6. Khối **Gợi ý hôm nay**: lấy tối đa 4 món từ Spoonacular theo nguyên liệu trong tủ (`number=4`); nhấn thẻ để mở chi tiết; trạng thái loading / rỗng / lỗi / hướng dẫn khi tủ trống.

Chip được giữ trong `HomeViewModel` (scope Activity) khi đổi tab hoặc xoay màn.

### 2.2.2. Gợi ý tìm món ăn

[ẢNH CẦN CHÈN / TẠO MỚI: Screenshot danh sách món — thẻ món, chip lọc Nấu nhanh / Ít nguyên liệu, dòng đếm kết quả]

**Thao tác:**

1. Xem dòng tóm tắt nguyên liệu (BR-05).
2. Cuộn danh sách thẻ: ảnh, tên, thời gian, Có X nguyên liệu, Thiếu Y, tim.
3. Bật **Nấu nhanh** → chỉ món `time` từ 1 đến 15 phút.
4. Bật **Ít nguyên liệu thiếu nhất** → sắp xếp `ingredientMiss` tăng dần.
5. Hai chip độc lập, có thể bật đồng thời; dòng “Tìm thấy X món phù hợp” cập nhật theo.
6. Nhấn tim để lưu/bỏ yêu thích; nhấn thẻ để mở chi tiết; Back về Trang chủ.
7. Loading / rỗng / lỗi mạng hoặc hết quota (HTTP 402/429) kèm nút **Thử lại** (bỏ qua cache).

### 2.2.3. Chi tiết công thức

[ẢNH CẦN CHÈN / TẠO MỚI: Screenshot chi tiết món — ảnh lớn, meta thời gian/khẩu phần, khối Có/Thiếu, bước nấu tiếng Việt]

**Thao tác:**

1. Cuộn xem ảnh, tên, mô tả, thời gian, khẩu phần, danh sách nguyên liệu đang có (check xanh) / còn thiếu (cộng cam), các bước đánh số.
2. Nội dung được dịch sang tiếng Việt (Gemini, cache RAM theo `recipeId`); nếu dịch lỗi giữ bản gốc; có nút **Dịch lại**.
3. Nhấn tim để toggle yêu thích; Back về màn trước.

Có/Thiếu được tính bằng `FridgeMatcher`: so tên nguyên liệu API với chip đang tìm **và** `apiName` trong tủ (chuẩn hóa chữ thường, bỏ ký tự, xử lý số nhiều).

### 2.2.4. Tủ lạnh của tôi

[ẢNH CẦN CHÈN / TẠO MỚI: Screenshot Tủ lạnh — thẻ tổng quan, chip danh mục, item NL kèm nhãn Nên dùng sớm, FAB]

**Thao tác:**

1. Xem tổng số nguyên liệu và số mục “nên dùng sớm”.
2. Lọc chip danh mục (một chip tại một thời điểm).
3. Danh sách sắp xếp hạn dùng gần nhất lên trước, cùng hạn thì `updatedAt` mới hơn lên trước.
4. Nhấn item → sửa; xóa có hộp thoại xác nhận.
5. FAB **Thêm nguyên liệu**; có thể tìm món từ nguyên liệu trong tủ.

### 2.2.5. Thêm / sửa nguyên liệu

[ẢNH CẦN CHÈN / TẠO MỚI: Screenshot form Thêm nguyên liệu — tên, số lượng, đơn vị, DatePicker, danh mục, ghi chú, nút Lưu]

**Thao tác:**

1. Nhập tên (2–50 ký tự chữ và khoảng trắng), số lượng nguyên dương, đơn vị.
2. Chọn hạn dùng `dd/MM/yyyy` (DatePicker); thêm mới không chấp nhận ngày quá khứ; sửa được giữ ngày cũ.
3. Chọn danh mục (8 nhóm, highlight).
4. Ghi chú bảo quản tùy chọn.
5. **Lưu** → `TextInputLayout.error` theo từng ô nếu sai; thành công thì Room `addOrIncreaseIngredient` (cộng dồn khi cùng nguyên liệu–đơn vị) và quay về Tủ lạnh.

Hỗ trợ nhập nhanh kiểu `"3 quả trứng"`, `"350g thịt gà"` qua `IngredientParser` (Regex).

### 2.2.6. Món yêu thích

[ẢNH CẦN CHÈN / TẠO MỚI: Screenshot Yêu thích — banner, danh sách tim đỏ; thêm 1 ảnh trạng thái rỗng]

**Thao tác:** cuộn danh sách đã lưu (theo `saved_at` giảm dần); nhấn món → chi tiết; nhấn tim đỏ → bỏ lưu. Khi trống: “Chưa có món yêu thích” kèm hướng dẫn bấm tim.

### 2.2.7. Quét nguyên liệu

[ẢNH CẦN CHÈN / TẠO MỚI: Screenshot CameraScan — preview CameraX, nút chụp, chip kết quả nhận diện]

**Thao tác:** cấp quyền camera; chụp; chờ nhận diện; chọn nhãn thêm chip Trang chủ hoặc lưu tủ (hạn đọc được từ bao bì thì gắn vào, không rõ thì để trống). Từ chối quyền: thông báo, không mở camera.

## 2.3. Các trạng thái xử lý trên giao diện

| Trạng thái | Khi nào | Cách hiển thị |
| :--- | :--- | :--- |
| Loading | Đang gọi Spoonacular / Gemini / tải gợi ý | `layoutLoading`, ẩn list |
| Không có kết quả | API trả danh sách rỗng hoặc lọc hết món | Empty + gợi ý thử nguyên liệu khác |
| Lỗi mạng / quota | IOException, HTTP 402/429, lỗi khác | Error + **Thử lại** |
| Danh sách trống | Tủ chưa có NL / chưa có yêu thích | Hướng dẫn thêm NL / khám phá món |
| Dữ liệu form không hợp lệ | Tên rỗng, SL ≤ 0, ngày sai | `TextInputLayout.error` |
| Nên dùng sớm | Hạn ≤ 3 ngày hoặc quá hạn | Nhãn cam |
| Hướng dẫn Home | Tủ trống, chưa có gợi ý | `HomeSuggestionState.Guide` |

`StateLayout` bảo đảm **một** trạng thái hiển thị tại một thời điểm (BR-20).

[ẢNH CẦN CHÈN / TẠO MỚI: Bộ 4 ảnh StateLayout loading / empty / error / content trên màn danh sách món]

---

# CHƯƠNG 3. KIẾN TRÚC ỨNG DỤNG

## 3.1. Mô hình tổng thể

Kiến trúc **Single-Activity, Multi-Fragment**, tách lớp:

```
UI (Fragment + XML + Adapter)
        ↓
ViewModel (LiveData / Flow, viewModelScope)
        ↓
Repository
   ↙              ↘
Room (tủ, yêu thích)    Retrofit (Spoonacular, Gemini)
```

[ẢNH CẦN CHÈN / TẠO MỚI: Sơ đồ kiến trúc phân lớp UI–ViewModel–Repository–Room/API]

`MainActivity` giữ Bottom Navigation, back stack, xin quyền thông báo, nhận `open_tab=fridge` từ PendingIntent. `CuuHoTuLanhApp` nạp từ điển nguyên liệu lúc `onCreate` và khởi tạo lịch WorkManager.

## 3.2. Cấu trúc mã nguồn

Package gốc: `com.ute.cuuhotulanh`.

| Thư mục | Vai trò |
| :--- | :--- |
| `ui/home` | `HomeFragment`, `HomeViewModel`, `RecipeAdapter` |
| `ui/fridge` | Tủ lạnh, thêm NL, `FridgeViewModel`, `IngredientAdapter` |
| `ui/camera` | `CameraScanFragment`, `CameraScanController` |
| `ui/` | `RecipeList*`, `RecipeDetail*`, `Favorites*`, `FavoriteViewModel` |
| `data/local` | Entity, DAO, `AppDatabase` |
| `data/remote` | `SpoonacularApi`, `RetrofitClient`, DTO, `ApiResult` |
| `data/remote/gemini` | `GeminiApi`, `GeminiClient`, prompt nhận diện |
| `data/repository` | Recipe, Ingredient, Favorite, RecipeTranslation |
| `data/mapper` | DTO/Entity → model UI |
| `model` | `Recipe`, `RecipeDetail`, `Ingredient` |
| `util` | Extensions, StateLayout, Validators, Parser, Translator, Filters, FridgeMatcher, HtmlUtils, ExpiryNotifier |
| `worker` | `ExpiryCheckWorker`, `ExpiryScheduler` |
| `assets` | `ingredients_vi_en.json`, `ingredients.json` |

## 3.3. Luồng điều hướng

[ẢNH CẦN CHÈN / TẠO MỚI: Sơ đồ luồng màn hình — 3 tab, RecipeList, Detail, AddIngredient, Camera]

- Tab: `showFragment` Trang chủ / Tủ lạnh / Yêu thích; reselect tab đưa về màn gốc.
- Màn con: `replace(R.id.fragment_container)` + `addToBackStack`.
- Camera trả kết quả về Home qua Fragment result.

## 3.4. Kỹ thuật Android đã áp dụng

- **ViewBinding** trên Activity/Fragment/item.
- **Extension:** `show()`, `gone()`, `toast()` trong `Extensions.kt`.
- **Scope functions** khi bind View và xử lý null.
- **ViewModel** giữ chip, gợi ý, danh sách API, trạng thái chi tiết.
- **Lifecycle:** hủy Job coroutine khi hủy ViewModel; `onDestroyView` gỡ adapter và binding.
- **RecyclerView** cho mọi danh sách; Glide tải ảnh URL.

---

# CHƯƠNG 4. CƠ SỞ DỮ LIỆU VÀ XỬ LÝ DỮ LIỆU

## 4.1. Room — CSDL cục bộ

Tên file: `cuu_ho_tu_lanh.db`. Version **3**. Entity: `fridge_ingredients`, `favorite_recipes`. Migration `2 → 3` tạo bảng yêu thích; bản phát triển v1 dùng `fallbackToDestructiveMigrationFrom(1)`.

[ẢNH CẦN CHÈN / TẠO MỚI: Sơ đồ ERD hai bảng fridge_ingredients và favorite_recipes]

### 4.1.1. Bảng `fridge_ingredients` (`IngredientEntity`)

| Cột | Kiểu | Ý nghĩa |
| :--- | :--- | :--- |
| `id` | Long PK auto | Khóa nội bộ |
| `ingredient_id` | String | Khóa chuẩn hóa (từ điển) |
| `name_vi` | String | Tên hiển thị tiếng Việt |
| `api_name` | String | Tên tiếng Anh gửi Spoonacular |
| `category` | String | Rau củ, Thịt, Nước, Trứng, Trái cây, Cá, Đồ khô, Khác |
| `quantity` | Double | Số lượng > 0 |
| `unit` | String | Đơn vị |
| `expiry_date` | String? | `dd/MM/yyyy` |
| `note` | String? | Ghi chú |
| `created_at` / `updated_at` | Long | Mốc thời gian |

Chỉ mục unique `(ingredient_id, unit, expiry_date)`. `IngredientDao.addOrIncreaseIngredient` cộng dồn số lượng khi trùng nguyên liệu–đơn vị, chọn hạn sớm nhất hợp lệ.

### 4.1.2. Bảng `favorite_recipes` (`FavoriteRecipeEntity`)

| Cột | Kiểu | Ý nghĩa |
| :--- | :--- | :--- |
| `recipe_id` | Int PK | ID Spoonacular |
| `title` | String | Tên món |
| `image_url` | String? | Ảnh |
| `ready_in_minutes` | Int | Thời gian nấu |
| `ingredient_enough` / `ingredient_miss` | Int | Số có / thiếu lúc lưu |
| `saved_at` | Long | Thời điểm lưu |

`toggleFavorite`: đã có thì xóa, chưa có thì insert (`IGNORE` trùng).

## 4.2. Model nghiệp vụ trên UI

- `Recipe`: id, name, imageUrl, time, ingredientEnough, ingredientMiss, used/missed names, servings, steps.
- `RecipeDetail`: thêm description, haveIngredients, missingIngredients.
- `Ingredient` (UI): name, quantity, unit, expiry, shouldUseSoon, icon danh mục.

## 4.3. Spoonacular

**Phương án chính:** `GET /recipes/complexSearch` với `includeIngredients`, `fillIngredients=true`, `addRecipeInformation=true`, `sort=max-used-ingredients`, `number=10` (gợi ý Home: 4).

Một lần gọi đủ: `usedIngredientCount`, `missedIngredientCount`, used/missed, `readyInMinutes`, `servings`, `analyzedInstructions`. Chi phí đo thực tế khoảng **1.6 điểm / 10 món** (gói Free 50 điểm/ngày).

**Chi tiết món:** `GET /recipes/{id}/information`.

**Dự phòng trong interface (không dùng trên luồng chính):** `findByIngredients` + `informationBulk`.

`RecipeRepository` cache RAM theo bộ nguyên liệu đã chuẩn hóa và theo id chi tiết; Thử lại dùng `forceRefresh`.

Phân loại lỗi `RecipeError`: Network (IOException), Quota (402/429), Other.

Key gắn header qua interceptor Retrofit; không commit `local.properties`.

## 4.4. Từ điển Việt–Anh

File `app/src/main/assets/ingredients_vi_en.json` (> 190 mục). `IngredientTranslator.normalize`: bỏ dấu (đ→d), chữ thường, gom khoảng trắng, bỏ từ đơn vị. `translate` / `toVietnamese` / `suggest` (tối đa 5 gợi ý AutoComplete). Nạp một lần trong `IngredientDictionaryProvider`.

Trước khi gọi API, chip tiếng Việt được dịch sang `apiName`.

## 4.5. Gemini

- **Quét ảnh:** prompt JSON `{items:[{name_en, name_vi, expiry}]}` , tối đa 8 mục; `ScanParser` / `ScanMapper` / `LabelMapper`.
- **Dịch công thức:** một request JSON (name, description, ingredients, steps); `TranslationParser` đối chiếu số phần tử; retry 1 lần sau 2 giây (`TranslationRetry`); timeout đọc 60 giây; cache theo recipeId.

Khi thiếu key hoặc lỗi: giữ tiếng Anh; camera có thể fallback ML Kit.

## 4.6. Validation và parser

`Validators` (lambda `(String) -> String?`):

- Tên: `^[\p{L}][\p{L} ]{1,49}$`
- Số lượng: số nguyên > 0
- Ngày: `dd/MM/yyyy` tồn tại (năm nhuận), mode ADD ≥ hôm nay, EDIT giữ ngày cũ

`IngredientParser`: `"3 quả trứng"` → (3, quả, trứng); `"350g thịt gà"` → (350, g, thịt gà).

## 4.7. Đối chiếu Có / Thiếu

`FridgeMatcher.matchesAnyName` + `adjustRecipesForFridge`: chuẩn hóa, so khớp bằng hoặc chứa nhau (từ ≥ 3 ký tự). Danh sách và chi tiết dùng cùng logic với chip tìm kiếm và tủ lạnh.

---

# CHƯƠNG 5. CÀI ĐẶT CÁC TÍNH NĂNG

## 5.1. Trang chủ và tìm món (F01–F06)

`HomeViewModel.addChip`: validate tên, chống trùng `normalize`, tối đa 15 chip, ngoài từ điển vẫn thêm kèm cảnh báo. `resolveSearchAction`: 0 chip và tủ rỗng → cảnh báo; có chip hoặc có tủ → điều hướng.

`RecipeListViewModel` dịch tên → `RecipeRepository.findRecipes`. `RecipeListFragment.applyFilters` lọc thời gian 1–15 và `sortedBy { ingredientMiss }`. `RecipeFilters` cung cấp lambda `quick`, `enoughIngredients`, `usesExpiring`, `apply` (dùng cho unit test và các bộ lọc dạng hàm).

## 5.2. Chi tiết và dịch (F07)

`RecipeDetailViewModel` gọi information + đọc tủ; map Have/Miss; `RecipeTranslationRepository.translate`; UI có loading/error/content và Dịch lại.

`HtmlUtils.stripHtml` dùng Regex loại thẻ và giải mã entity trong mô tả/bước nấu.

## 5.3. Yêu thích (F08, F14, F15)

`FavoriteRepository` + `FavoriteViewModel` (có thể share giữa list/detail/favorites). Icon tim phản ánh `observeIsFavorite`. Favorites đọc Flow `getAllFavorites()`.

## 5.4. Tủ lạnh (F09–F13)

`FridgeViewModel` + `IngredientRepository`. `FridgeFragment.sortIngredients`: hạn gần trước, không hạn sau, rồi `updatedAt` giảm dần. `daysUntilExpiry` ≤ 3 → `shouldUseSoon`. Chip danh mục single-selection. Sửa/xóa: form prefill, dialog xác nhận.

## 5.5. Camera (F02)

`CameraScanController` + CameraX Preview/ImageCapture. Gemini trước, ML Kit sau. Kết quả chip chọn được đẩy về Home hoặc `FridgeViewModel` lưu nhanh.

## 5.6. Thông báo hết hạn (F19)

`ExpiryScheduler.scheduleDailyCheck`: `PeriodicWorkRequest` 24h, `KEEP`, `initialDelay` hướng 08:00. Worker lọc `daysLeft ≤ 3`, chống lặp `lastNotifiedDay` (SharedPreferences), tối đa 3 tên trong nội dung, không gửi khi danh sách rỗng. `ExpiryNotifier` tạo channel, kiểm tra POST_NOTIFICATIONS, PendingIntent `open_tab=fridge`. `MainActivity` xử lý extra ở `onCreate` và `onNewIntent`.

## 5.7. Gợi ý hôm nay

`pickSuggestionIngredients` chọn NL từ tủ; `findRecipes(..., number=4)`. Cache repository + khóa ViewModel tránh gọi lại khi nguyên liệu không đổi.

---

# CHƯƠNG 6. KIỂM THỬ

## 6.1. Unit test

Chạy: `gradlew.bat testDebugUnitTest`. Theo rà soát dự án (14/12/2026): **BUILD SUCCESSFUL**, **140** test, 0 lỗi.

| Nhóm test | File | Nội dung phủ |
| :--- | :--- | :--- |
| Parser / validation | `IngredientParserTest`, `ValidatorsTest` | Chuỗi nhập nhanh, ngày nhuận, SL, tên |
| Từ điển | `IngredientTranslatorTest` | Có dấu, không dấu, hoa, khoảng trắng |
| Bộ lọc | `RecipeFiltersTest` | Nấu nhanh, thiếu ít, sắp hết hạn |
| HTML | `HtmlUtilsTest` | Strip thẻ, entity |
| API lỗi | `ApiResultTest` | Network / Quota / Other |
| Tủ & yêu thích | `IngredientRepositoryTest`, `FavoriteRepositoryTest`, `FridgeFragmentHelperTest` | Cộng dồn, toggle, sort, hạn |
| Home | `HomeViewModelTest` | Chip, trùng, limit, search action |
| Camera scan | `ScanParserTest`, `ScanMapperTest`, `LabelMapperTest` | JSON Gemini, nhãn ML Kit |
| Dịch | `TranslationParserTest`, `TranslationRetryTest` | JSON lệch số phần tử, retry |
| Matcher | `FridgeMatcherTest`, `FridgeSearchNamesTest` | Có/Thiếu |
| Gợi ý | `SuggestionIngredientsTest` | Chọn NL từ tủ |
| Thông báo | `ExpiryNotificationTest` | Nội dung, chống lặp, delay 08:00 |

## 6.2. Nghiệm thu nghiệp vụ (bộ TC Phần A)

Bộ ~75 test case TC-F01 … TC-F18 (và F19) mô tả Given–When–Then trong `Docs/project_background.md`. Các nhóm chính:

- F01 chip thủ công; F02 camera và quyền; F03 lối tắt thêm tủ; F04–F06 tìm và lọc; F07 chi tiết; F08/F14/F15 yêu thích; F09–F13 tủ và hạn; F16 StateLayout; F17–F18 tab và back.

Kịch bản điều hướng bổ sung (B3): đổi tab từ màn con về gốc tab, giữ chip khi đổi tab, Back hai lần từ Chi tiết, xoay màn hình.

[ẢNH CẦN CHÈN / TẠO MỚI: Ảnh Logcat/Android Studio chạy testDebugUnitTest PASSED]

## 6.3. Kiểm thử trên thiết bị (kịch bản demo)

Luồng demo đề nghị ghi hình:

1. Mở app → tab Trang chủ.
2. Thêm chip Trứng, Cà chua → Tìm món → lọc Nấu nhanh → mở chi tiết → tim.
3. Tab Yêu thích thấy món vừa lưu.
4. Tab Tủ lạnh thêm NL hạn gần → nhãn Nên dùng sớm → sửa/xóa.
5. Quét camera một nguyên liệu → chip xuất hiện.
6. Chi tiết: nội dung tiếng Việt / Dịch lại.

[ẢNH CẦN CHÈN / TẠO MỚI: Ảnh thiết bị thật chạy luồng demo 6 bước]

---

# CHƯƠNG 7. TỔ CHỨC NHÓM VÀ QUY TRÌNH THỰC HIỆN

## 7.1. Phân công

| Thành viên | Mảng chính (Sprint 1 → 2 và phần hoàn thiện) |
| :--- | :--- |
| Trần Đức Tài | Spoonacular (Retrofit, DTO, Repository), màn danh sách món, màn chi tiết, dịch Gemini, cache quota |
| Phạm Nhật Khoa | Room, model, CRUD tủ lạnh, yêu thích, WorkManager thông báo hết hạn, điều hướng Activity |
| Nguyễn Bá Phát | Regex/Validators/Parser, từ điển Việt–Anh, AutoComplete Home, RecipeFilters, gợi ý chip |

Nguyên tắc: mỗi người một nhánh `feature/...`, merge khi card đạt Definition of Done (chạy được, test chính, unit test nếu yêu cầu, ghi README, không hard-code luồng chính).

## 7.2. Sprint

- **Sprint 1:** API chạy Logcat; Room thay fake data; validation form.
- **Sprint 2:** List/Detail thật; CRUD + Favorite; từ điển + bộ lọc.
- **Hoàn thiện:** Camera + Gemini, dịch công thức, gợi ý hôm nay, thông báo hạn, thống nhất Có/Thiếu, sort `max-used-ingredients`, unit test mở rộng, báo cáo cuối kỳ.

API key không commit; dependency Room/Retrofit/Glide/WorkManager/CameraX thống nhất trên `app/build.gradle.kts`.

---

# CHƯƠNG 8. KẾT LUẬN

Nhóm đã hoàn thành ứng dụng Android **Cứu Hộ Tủ Lạnh**: tìm món từ nguyên liệu sẵn có (Spoonacular), quản lý tủ lạnh và yêu thích (Room), nhập tay và quét camera, dịch công thức tiếng Việt, cảnh báo hạn dùng trên UI và bằng thông báo. Sản phẩm bám các kỹ thuật môn học (Fragment, RecyclerView, ViewBinding, ViewModel, trạng thái UI, lifecycle) và mở rộng hợp lý bằng Coroutines, Retrofit, Room, CameraX, WorkManager.

Ứng dụng phục vụ đúng nhu cầu “tủ có gì → nấu món đó”, giao diện tiếng Việt, thao tác một tay, dữ liệu công thức lấy từ API chuyên ngành và dữ liệu cá nhân lưu cục bộ trên máy.

**Hướng phát triển có thể tiếp tục (ngoài phạm vi đồ án):** đồng bộ đám mây khi có tài khoản; đo thêm quota gợi ý hôm nay trên thiết bị; mở rộng từ điển nguyên liệu theo vùng miền.

---

## TÀI LIỆU THAM KHẢO

1. Tài liệu đặc tả nghiệp vụ: `Docs/project_background.md`
2. Phân task Sprint: `Docs/task.txt`
3. Báo cáo bài tập lần 2: `Docs/NHÓM 7 - 126LTTD03.docx`
4. README dự án (cấu hình key, endpoint, quota)
5. Spoonacular Food API: https://spoonacular.com/food-api
6. Android Fragment: https://developer.android.com/guide/fragments
7. Android Room: https://developer.android.com/training/data-storage/room
8. Retrofit: https://square.github.io/retrofit/
9. CameraX: https://developer.android.com/training/camerax
10. WorkManager: https://developer.android.com/topic/libraries/architecture/workmanager
11. Google Gemini API: https://ai.google.dev/

---

# PHỤ LỤC. DANH SÁCH ẢNH CẦN CHÈN

Dùng khi chuyển sang Word. Placeholder trong bài đã đánh dấu `[ẢNH CẦN CHÈN / TẠO MỚI: ...]`.

| Mã | Mô tả ảnh | Mục đích | Gợi ý nguồn |
| :--- | :--- | :--- | :--- |
| H1 | Icon / splash app | Nhận diện đề tài | `mipmap/ic_launcher` |
| H2 | Sơ đồ kiến trúc 4 lớp | Chương 3 | Vẽ lại (draw.io) |
| H3 | Sơ đồ điều hướng màn hình | Chương 3 | Vẽ lại |
| H4 | ERD Room 2 bảng | Chương 4 | Vẽ lại theo Entity |
| H5 | Screenshot Trang chủ | Chương 2 | Máy thật / emulator |
| H6 | Screenshot danh sách món + chip lọc | Chương 2 | Máy thật |
| H7 | Screenshot chi tiết (đã dịch VI) | Chương 2 | Máy thật |
| H8 | Screenshot Tủ lạnh + Nên dùng sớm | Chương 2 | Máy thật |
| H9 | Screenshot form Thêm nguyên liệu | Chương 2 | Máy thật |
| H10 | Screenshot Yêu thích (có dữ liệu) | Chương 2 | Máy thật |
| H11 | Screenshot Yêu thích rỗng | Chương 2 | Máy thật |
| H12 | Screenshot camera quét | Chương 2 | Máy thật (CameraX) |
| H13 | Bộ 4 trạng thái StateLayout | Chương 2 | Máy thật |
| H14 | Thông báo hết hạn trên status bar | Chương 5 | Máy thật Android 13+ |
| H15 | Ảnh unit test PASSED | Chương 6 | Android Studio |
| H16 | (Tuỳ chọn) Figma design gốc nếu còn dùng | Chương 2 | Export Figma |

**Ghi chú chuyển Word:** giữ heading 1–2 để tạo mục lục tự động; chèn ảnh ngay dưới mỗi placeholder rồi xóa dòng `[ẢNH CẦN CHÈN ...]`; căn giữa ảnh, chú thích “Hình x.y: …”.
