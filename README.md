# Cứu Hộ Tủ Lạnh

**Leftover Recipe Finder** — ứng dụng Android (`com.ute.cuuhotulanh`) giúp quản lý nguyên liệu trong tủ lạnh, cảnh báo sắp hết hạn, quét camera nhận diện thực phẩm và gợi ý công thức nấu ăn (có dịch tiếng Việt).

---

## 1. Giới thiệu

Ứng dụng hỗ trợ tình huống “tủ lạnh có gì thì nấu món đó”: nhập hoặc quét nguyên liệu, tìm món trên Spoonacular, đối chiếu nguyên liệu đang có / còn thiếu, lưu món yêu thích và theo dõi hạn dùng trên tủ lạnh số (Room). Giao diện tiếng Việt, điều hướng 3 tab: **Trang chủ**, **Tủ lạnh**, **Yêu thích**.

---

## 2. Cài đặt và chạy

### Yêu cầu môi trường

| Thành phần | Giá trị |
| :--- | :--- |
| IDE | Android Studio |
| JDK | 11 trở lên |
| minSdk | 24 |
| targetSdk / compileSdk | 37 |
| Thiết bị | Máy ảo hoặc máy thật — **nên dùng máy thật** cho CameraX và thông báo hết hạn |

### Các bước

1. Clone repository về máy, mở thư mục gốc bằng Android Studio.
2. Tạo (hoặc sửa) file **`local.properties`** ở thư mục gốc dự án, thêm đúng hai biến mà `app/build.gradle.kts` đọc vào `BuildConfig`:

   ```
   SPOONACULAR_KEY=key_spoonacular_của_bạn
   GEMINI_KEY=key_gemini_của_bạn
   ```

   - Spoonacular: https://spoonacular.com/food-api/console (tab Profile).
   - Gemini: Google AI Studio (dùng cho nhận diện ảnh và dịch công thức).
3. **Sync Project with Gradle Files**, rồi nhấn **Run** để cài lên thiết bị.

### Bảo mật

- **Không commit** `local.properties` hay API key. File này đã nằm trong `.gitignore`.
- Key được đưa vào APK qua `BuildConfig`; chỉ dùng cho đồ án, không phát hành công khai.

---

## 3. Hướng dẫn sử dụng

### Trang chủ

- Gõ tên nguyên liệu (AutoComplete từ `app/src/main/assets/ingredients_vi_en.json`, Việt → Anh). Nhấn **+** hoặc Done để tạo chip. Tối đa **15** chip; trùng tên (đã chuẩn hóa) không thêm lần nữa; nút **×** trên chip để xóa.
- **+ Thêm nguyên liệu vào tủ** mở form lưu vào Room.
- **Quét nguyên liệu** mở màn CameraX.
- **Tìm món ăn** chuyển sang danh sách kết quả (nếu không có chip và tủ trống thì hiện cảnh báo, không mở màn).
- **Gợi ý hôm nay**: tối đa 4 món theo nguyên liệu đang có trong tủ; nhấn thẻ để xem chi tiết.

### Quét nguyên liệu (camera)

1. Cấp quyền **CAMERA**.
2. Chụp thực phẩm hoặc bao bì. Ảnh gửi Gemini (`gemini-3.8-flash`); nếu Gemini không dùng được thì dùng ML Kit Image Labeling.
3. Chọn nhãn: thêm chip trên Trang chủ hoặc lưu thẳng vào tủ (hạn đọc được trên bao bì thì gắn vào, không rõ thì để trống).

### Gợi ý tìm món & chi tiết công thức

- API chính: `GET /recipes/complexSearch` (`includeIngredients`, `fillIngredients`, `addRecipeInformation`, `sort=max-used-ingredients`, 10 món). Chi tiết: `GET /recipes/{id}/information`.
- Chip **Nấu nhanh**: chỉ món có thời gian **1–15** phút. Chip **Ít nguyên liệu thiếu nhất**: sắp xếp theo số nguyên liệu thiếu tăng dần.
- Thẻ món: ảnh (Glide), tên, thời gian, Có / Thiếu, trái tim.
- Chi tiết: nguyên liệu đang có (đối chiếu chip + `api_name` trong tủ) và còn thiếu, các bước nấu (đã bỏ HTML). Gemini dịch tên, mô tả, nguyên liệu, bước sang tiếng Việt (cache RAM theo id món). Lỗi dịch thì giữ tiếng Anh; có nút **Dịch lại**.
- Trái tim: lưu / bỏ lưu Room (`favorite_recipes`).

Quota Spoonacular (gói Free, đo thực tế): khoảng **1.6 điểm / lần gọi 10 món**; hết lượt → HTTP **402**, gọi quá nhanh → **429**. App hiện lỗi hết lượt tra cứu. Cache trong process giúp giảm số lần gọi; **Thử lại** bỏ qua cache.

### Tủ lạnh & món yêu thích

- Thêm / sửa / xóa nguyên liệu. Trùng tên (chuẩn hóa) **và** cùng đơn vị → **cộng dồn số lượng**, chọn hạn sớm hơn.
- Lọc chip danh mục (một lựa chọn): Tất cả, Rau củ, Thịt, Nước, Trứng, Trái cây, Cá, Đồ khô, Khác.
- Nhãn **Nên dùng sớm** (cam): hạn còn **≤ 3 ngày** hoặc đã quá hạn. Danh sách ưu tiên hạn gần nhất.
- Form: tên 2–50 ký tự chữ, số lượng nguyên dương, ngày `dd/MM/yyyy` (thêm mới không nhận ngày quá khứ). Có thể nhập nhanh kiểu `3 quả trứng`, `350g thịt gà`.
- Tab **Yêu thích**: danh sách đã lưu, nhấn món để xem chi tiết, nhấn tim đỏ để bỏ lưu.
- **Thông báo hết hạn:** WorkManager mỗi 24 giờ, `initialDelay` hướng **~08:00**; tối đa 3 tên; không gửi nếu không có mục sắp hết hạn; chống gửi quá 1 lần/ngày. Chạm thông báo → `MainActivity` với `open_tab=fridge`. Android 13+ cần quyền **POST_NOTIFICATIONS**.

---

## 4. Kiểm thử và sự cố thường gặp

### Unit test

```bash
# Windows
gradlew.bat testDebugUnitTest

# macOS / Linux
./gradlew testDebugUnitTest
```

Phủ parser, validation, từ điển, bộ lọc, FridgeMatcher, dịch, scan, thông báo hết hạn, HomeViewModel, repository tủ/yêu thích.

### Sự cố thường gặp

| Hiện tượng | Cách xử lý |
| :--- | :--- |
| Không tìm được món / lỗi API | Kiểm tra `local.properties`: đúng `SPOONACULAR_KEY`. Sync Gradle rồi build lại. |
| Quét ảnh / dịch công thức không chạy | Kiểm tra `GEMINI_KEY`. Thiếu key: dịch giữ tiếng Anh; camera có thể fallback ML Kit. |
| Hết lượt tra cứu | HTTP **402** / **429** — đợi quota ngày hôm sau hoặc giảm số lần tìm (cache process chỉ sống khi app còn chạy). |
| Camera không mở | Cấp quyền CAMERA; từ chối thì app thông báo, không mở camera. Nên thử trên máy thật. |
| Không có thông báo hết hạn | Android 13+: cấp POST_NOTIFICATIONS. Thêm NL hạn ≤ 3 ngày. Doze có thể trì hoãn WorkManager so với 08:00. |
| Gradle / SDK | JDK 11+, compileSdk 37; Sync Project with Gradle Files. |

---

## Công nghệ (tóm tắt)

Kotlin, XML + ViewBinding, Single-Activity + Fragment, ViewModel, Room (`cuu_ho_tu_lanh.db` v3), Retrofit/OkHttp, Glide, CameraX, WorkManager, Spoonacular, Gemini.

Nhóm 07 — 126LTTD03 — GVHD: ThS. Đỗ Phú Huy.
