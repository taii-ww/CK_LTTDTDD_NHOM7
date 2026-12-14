# 🥘 Cứu Hộ Tủ Lạnh

**Leftover Recipe Finder** – Ứng dụng Android hỗ trợ tìm kiếm món ăn dựa trên những nguyên liệu còn lại trong tủ lạnh.

## 📱 Giới thiệu

**Cứu Hộ Tủ Lạnh** là một ứng dụng Android hỗ trợ người dùng lựa chọn và chuẩn bị món ăn dựa trên những nguyên liệu sẵn có.

Người dùng có thể nhập các nguyên liệu đang có, từ đó ứng dụng đưa ra những món ăn phù hợp cùng các thông tin cần thiết như:

- Tên món ăn
- Hình ảnh món ăn
- Nguyên liệu
- Mức độ phù hợp / số nguyên liệu còn thiếu
- Công thức và các bước chế biến

Đề tài hướng đến việc tận dụng tốt hơn các nguyên liệu có sẵn, giảm lãng phí thực phẩm và tiết kiệm thời gian lựa chọn món ăn.

## 🎯 Mục tiêu

- Cho phép người dùng nhập **2–3 nguyên liệu** còn thừa.
- Tìm kiếm và trả về danh sách các món ăn phù hợp.
- Hiển thị kết quả trực quan kèm hình ảnh.
- Cho biết món ăn đủ hoặc thiếu bao nhiêu nguyên liệu.
- Cho phép xem chi tiết công thức của món ăn.
- Áp dụng các kỹ thuật lập trình Android đã học như **ViewBinding, Scope Functions, Extension Functions, xử lý sự kiện và Activity Lifecycle**.

## 👥 Đối tượng sử dụng

Ứng dụng hướng đến:

- Sinh viên
- Người đi làm
- Người sống một mình hoặc ở trọ
- Những người thường nấu ăn với nguyên liệu hạn chế và ít thời gian lên thực đơn

## ⚙️ Chức năng chính

| STT | Chức năng | Mô tả |
|---|---|---|
| 1 | Nhập nguyên liệu | Người dùng nhập 2–3 tên nguyên liệu vào ô tìm kiếm |
| 2 | Tìm kiếm món ăn | Gửi request đến API và nhận danh sách món ăn phù hợp |
| 3 | Hiển thị kết quả | Hiển thị danh sách món ăn bằng RecyclerView, gồm tên, hình ảnh và số nguyên liệu thiếu |
| 4 | Xem chi tiết món ăn | Hiển thị đầy đủ nguyên liệu và các bước thực hiện |
| 5 | Xử lý trạng thái | Hiển thị loading, thông báo khi không tìm thấy kết quả hoặc xảy ra lỗi mạng |

## 🛠️ Công nghệ sử dụng

- **Kotlin** – Ngôn ngữ lập trình
- **Android Studio** – Môi trường phát triển
- **XML Layout** – Thiết kế giao diện
- **ViewBinding** – Truy cập View an toàn kiểu dữ liệu
- **RecyclerView + Adapter** – Hiển thị danh sách món ăn
- **Retrofit** (hoặc thư viện networking tương đương) – Gọi RESTful API
- **JSON** – Định dạng dữ liệu trao đổi với API
- **Kotlin Data Class** – Mô hình hóa dữ liệu món ăn
- **Gradle (Kotlin DSL)** – Quản lý và xây dựng project

## 🔌 API

Dữ liệu món ăn được lấy từ **API bên thứ ba**, dự kiến sử dụng:

- Spoonacular API
- Edamam API

Ứng dụng không tự xây dựng cơ sở dữ liệu công thức mà lấy dữ liệu món ăn từ API.

## 📂 Phạm vi đề tài

Đề tài tập trung vào chức năng **tìm món ăn theo các nguyên liệu có sẵn**.

Ứng dụng không xây dựng thành một nền tảng nấu ăn đầy đủ và không bao gồm các chức năng như:

- Lưu công thức cá nhân
- Đánh giá món ăn
- Mạng xã hội

Giao diện sử dụng **XML Layout truyền thống**, không sử dụng Jetpack Compose.

## 👨‍💻 Nhóm thực hiện

**Môn:** Lập trình trên điện thoại di động  
**Lớp học phần:** 126LTTD03  
**Nhóm:** 07

| Thành viên | MSSV |
|---|---|
| Nguyễn Bá Phát | 2415053122228 |
| Trần Đức Tài | 2415053122241 |
| Phạm Nhật Khoa | 2415053122221 |

## 👨‍🏫 Giảng viên hướng dẫn

**ThS. Đỗ Phú Huy**

---

> 📌 **Đề tài: Cứu Hộ Tủ Lạnh – Leftover Recipe Finder**
>
> Ứng dụng giúp người dùng biến những nguyên liệu còn lại trong tủ lạnh thành những gợi ý món ăn phù hợp.

## Kết nối API Spoonacular

### Lấy API key
1. Đăng ký tài khoản (gói Free) tại https://spoonacular.com/food-api/console, lấy key ở tab **Profile**.
2. Mở (hoặc tạo) file `local.properties` ở thư mục gốc dự án và thêm dòng:
   ```
   SPOONACULAR_KEY=key_của_bạn
   ```
3. Build lại dự án. Key được đọc qua `BuildConfig.SPOONACULAR_KEY`.
4. **Không commit key.** `local.properties` đã nằm trong `.gitignore` (repo public).

### Endpoint đã chọn
**Dùng chính: `GET /recipes/complexSearch`** với `includeIngredients` + `fillIngredients=true` + `addRecipeInformation=true` (+ `sort=max-used-ingredients`).
- Một lần gọi cho đủ: số có/thiếu (`usedIngredientCount`, `missedIngredientCount`), danh sách used/missed, `readyInMinutes`, `servings`, các bước nấu.
- Chi phí: ~1.6 điểm/lần gọi 10 món (đo thực tế, đã gồm fillIngredients + addRecipeInformation).

**Dự phòng:** `findByIngredients` + `informationBulk` (chỉ dùng nếu test Logcat cho thấy complexSearch thiếu `readyInMinutes` hoặc số đếm). `findByIngredients` không trả thời gian nấu, nên cần thêm 1 lần gọi `informationBulk` → tốn quota hơn.

> Đã xác nhận bằng test thật (12/12/2026, query egg, tomato): complexSearch trả đủ readyInMinutes, usedIngredientCount, missedIngredientCount, used/missed names; không cần findByIngredients + informationBulk.

### Quota thực tế
- Gói Free: 50 điểm/ngày (đo từ header: used 3.2 + left 46.8). Mỗi lần gọi complexSearch 10 món tốn 1.6 điểm (X-API-Quota-Request) → khoảng 31 lần gọi/ngày.
- Hết quota → API trả HTTP **402**; gọi quá nhanh → **429**. App hiển thị lỗi "hết lượt tra cứu" (`RecipeError.Quota`).
- Theo dõi bằng header `X-API-Quota-Used` / `X-API-Quota-Left` (xem trong Logcat khi build debug).

### Cách dùng trong code
| Thành phần | Mô tả |
|---|---|
| `RecipeRepository.searchRecipeDtos(ingredients: List<String>): Result<List<RecipeDto>>` | Tìm món theo nguyên liệu **tiếng Anh** |
| `RecipeRepository.getRecipeDetailDto(id: Int): Result<RecipeDto>` | Chi tiết 1 món |
| `RecipeRepository.findRecipes(...): Result<List<Recipe>>` | Trả `Recipe` đã map |
| `Result<T>.foldResult(onSuccess, onError)` | Xử lý kết quả, `onError` nhận `RecipeError` |

Phân loại lỗi (`RecipeError`): `Network` (IOException), `Quota` (HTTP 402/429), `Other` (còn lại).

### Test nhanh
Xem `debug/SpoonacularSmokeTest.kt`: gọi với `egg, tomato` và in kết quả ra Logcat (tag `SpoonacularTest`).

## Build và kiến trúc

Mở dự án bằng Android Studio, cấu hình key như trên, đồng bộ Gradle rồi chạy app trên thiết bị hoặc máy ảo. Có thể build bằng `./gradlew assembleDebug` (Windows: `gradlew.bat assembleDebug`) và chạy unit test bằng `./gradlew testDebugUnitTest`.

Luồng dữ liệu: Fragment → ViewModel → Repository → Room/API. Mã nguồn gồm `data/remote` (Retrofit, DTO), `data/repository`, `data/mapper`, `data/local` (Room), `ui`, `util` và `model`.

Trang chủ dùng `HomeViewModel` và `FridgeViewModel` scope Activity để giữ chip và gợi ý khi đổi tab; danh sách tủ lạnh và yêu thích được lưu trong Room.

### Đo quota gợi ý hôm nay

Trong bản debug, lọc Logcat theo `tag:OkHttp`, tìm các header `x-api-quota-request`, `x-api-quota-used` và `x-api-quota-left`. Chi phí một lần gọi với `number=4`: **___ điểm/lần** (đo trên thiết bị). Cache và việc giữ trạng thái ViewModel giúp tránh gọi lại khi nguyên liệu không đổi; cache mất khi process kết thúc.

## Quét camera

CameraX cần quyền CAMERA; ảnh chỉ xử lý trong RAM và được gửi tới Google Gemini qua REST để nhận diện (model xem trong `GeminiConfig`). ML Kit Image Labeling đóng gói sẵn làm dự phòng khi Gemini không dùng được. Tên tiếng Việt ưu tiên bản có dấu từ Gemini. Chọn nhãn để thêm chip ở Trang chủ hoặc thêm vào tủ lạnh; hạn sử dụng đọc được và hợp lệ được lưu vào tủ, không rõ thì để trống.

Lấy key tại Google AI Studio và cấu hình `GEMINI_KEY` trong `local.properties` (không commit file này). Gói Free có giới hạn lượt/ngày. Key được đóng vào APK và có thể bị trích xuất, chỉ dùng cách này cho đồ án. Kiểm thử bằng điện thoại thật.

## Màn danh sách món

Home truyền danh sách nguyên liệu qua Bundle → RecipeListViewModel dịch sang tiếng Anh → RecipeRepository → API complexSearch. Màn hình hiển thị bốn trạng thái: đang tải, có kết quả, rỗng và lỗi; nút Thử lại tải lại dữ liệu.

Repository cache trong bộ nhớ process theo tên tiếng Anh đã trim, chuyển lowercase, bỏ trùng, sắp xếp và số lượng kết quả. Chỉ cache kết quả thành công không rỗng; Thử lại bỏ qua cache. Mỗi lần gọi API cho 10 món tốn khoảng 1.6 điểm theo phép đo; cache không tồn tại sau khi process kết thúc.

Bộ lọc Nấu nhanh chỉ nhận thời gian từ 1 đến 15 phút; time = 0 nghĩa là không rõ thời gian.

## Màn chi tiết món

Fragment → ViewModel → Repository (cache DTO theo ID trong process) → `/recipes/{id}/information`. Màn hình có ba trạng thái: đang tải, lỗi và nội dung; Thử lại bỏ qua cache.

Có/Thiếu được tính theo nguyên liệu đang tìm cộng với `apiName` tiếng Anh trong tủ lạnh; từ Yêu thích chỉ so với tủ. Tên được chuẩn hóa chữ thường, ký tự và đuôi số nhiều, sau đó so bằng hoặc chứa nhau. `stripHtml` dùng Regex loại thẻ HTML và giải mã các entity thông dụng.

Hạn chế: API không cung cấp độ khó; món giả từ tab Yêu thích có thể báo lỗi cho đến khi Khoa 3 hoàn thành. Chi phí endpoint: `___` điểm/lần gọi, đo bằng header `X-API-Quota-Request` khi test.

## Dịch công thức

Chỉ màn chi tiết dịch tên, mô tả, nguyên liệu và các bước bằng Gemini: một lượt gọi văn bản cho mỗi món, kết quả thành công được cache trong RAM. Khi thiếu key hoặc dịch lỗi, ứng dụng giữ bản gốc tiếng Anh. Văn bản công thức được gửi tới Google để dịch; tính năng quét camera gửi ảnh tới Google để nhận diện.

## Validation & Parser thêm nguyên liệu (`[P1]`)

| Thành phần | Mô tả |
|---|---|
| `Validators.validateName(input: String): String?` | Regex `^[\p{L}][\p{L} ]{1,49}$` (2–50 ký tự chữ & khoảng trắng, BR-14) |
| `Validators.validateQuantity(input: String): String?` | Kiểm tra số nguyên > 0 (BR-16) |
| `Validators.validateDate(input, today, mode, originalDate): String?` | Regex `dd/MM/yyyy` + kiểm tra ngày tồn tại (kể cả năm nhuận) + `>= today` ở chế độ `ADD`; `EDIT` cho phép giữ ngày cũ (BR-15) |
| `Validators.validateAll(input, rules): String?` | Gom danh sách rule dạng `(String) -> String?` bằng `firstNotNullOfOrNull` |
| `Validators.validateIngredientForm(...): ValidationResult` | Trả `ValidationResult(nameError, qtyError, dateError)` để gắn trực tiếp vào `TextInputLayout.error` |
| `IngredientParser.parse(input: String): ParsedIngredient?` | Regex tách chuỗi nhập nhanh (`"3 quả trứng"`, `"350g thịt gà"`, `"2 củ hành"`, `"1,5 kg gạo"`) và ánh xạ ký hiệu sang `IngredientUnit` |

## Từ điển Việt–Anh & AutoComplete Trang chủ (`[P2]`)

- File từ điển: `app/src/main/assets/ingredients_vi_en.json` (> 190 nguyên liệu phổ biến, khóa tiếng Việt không dấu đã chuẩn hóa, không trùng lặp).
- Nạp 1 lần khi khởi động qua `CuuHoTuLanhApp` (`Application.onCreate`) bằng **Gson** và cache trong bộ nhớ tại `IngredientDictionaryProvider`.

| Thành phần | Mô tả |
|---|---|
| `IngredientTranslator(dictionary: Map<String, String>)` | Lớp dịch thuần Kotlin, nhận `Map` qua constructor để dễ test |
| `IngredientTranslator.normalize(name: String): String` | Bỏ dấu tiếng Việt (`đ → d`), chữ thường, gom khoảng trắng, bỏ số lượng và từ chỉ đơn vị / loại (BR-24) |
| `IngredientTranslator.translate(name: String): String?` | Dịch Việt → Anh; trả `null` nếu không có trong từ điển |
| `IngredientTranslator.toVietnamese(en: String): String?` | Dịch ngược Anh → Việt từ map ngược |
| `IngredientTranslator.translateAll(names, onUnknown): List<String>` | Dịch danh sách nguyên liệu, gọi lambda `onUnknown` cho các mục không dịch được |
| `IngredientTranslator.suggest(query, maxResults = 5): List<String>` | Gợi ý tối đa 5 nguyên liệu khớp tiền tố không dấu cho `AutoComplete` trên `HomeFragment` |
| `IngredientDictionaryProvider.get(context)` / `toApiName(context, name)` | Lấy instance đã cache trong bộ nhớ; ưu tiên tra từ điển trước khi fallback sang ML Kit |

## Trang chủ, HomeViewModel & Bộ lọc món ăn (`[P3]`)

| Thành phần | Mô tả |
|---|---|
| `HomeViewModel.chips: LiveData<List<String>>` | Giữ danh sách chip nguyên liệu qua thao tác Back và xoay màn hình (BR-22b); `HomeFragment` dựng lại chip mỗi lần `onViewCreated` |
| `HomeViewModel.addChip(rawInput, translator): AddChipResult` | Validate bằng `Validators.validateName` (P1), chống trùng bằng khóa chuẩn hóa `IngredientTranslator.normalize` (P2), giới hạn tối đa 15 chip (BR-23), nguyên liệu ngoài từ điển vẫn thêm kèm cảnh báo nhẹ (BR-24) |
| `HomeViewModel.removeChip(chip): Boolean` | Xóa chip khỏi `LiveData` khi bấm nút X (BR-03) |
| `HomeViewModel.resolveSearchAction(hasFridgeIngredients): HomeSearchAction` | Khi 0 chip và tủ lạnh rỗng → trả `ShowEmptyWarning("Hãy nhập hoặc thêm nguyên liệu vào tủ")` không điều hướng (BR-05); ngược lại → `NavigateToRecipeList` |
| `RecipeAdapter` (`ui/home`) | Chuyển sang `ListAdapter<Recipe, RecipeViewHolder>` kèm `DiffUtil` và `ItemRecipeBinding` |
| `RecipeFilters.quick: (Recipe) -> Boolean` | Lọc món nấu nhanh có `readyInMinutes != null` (`time > 0`) và `<= 15` phút (BR-07) |
| `RecipeFilters.usesExpiring(expiringNames, translator): (Recipe) -> Boolean` | Hàm bậc cao trả về bộ lọc kiểm tra món có sử dụng nguyên liệu sắp hết hạn (hỗ trợ tên Anh/Việt, số nhiều và khớp theo ranh giới từ) |
| `RecipeFilters.apply(recipes, filters, sortByFewestMissing / sort): List<Recipe>` | Gộp các bộ lọc bằng `filter { r -> filters.all { it(r) } }` và sắp xếp bằng `sortedBy` (BR-07, BR-33) |
| `RecipeFilters.extractExpiringNames(ingredients, today): Set<String>` | Trích xuất danh sách tên nguyên liệu sắp hết hạn (`<= 3` ngày hoặc quá hạn, BR-08) từ Room `IngredientEntity` |

## Thông báo hết hạn bằng WorkManager (`[P4]`)

| Thành phần | Mô tả |
|---|---|
| `ExpiryNotifier` (`util/ExpiryNotifier.kt`) | Tạo `NotificationChannel` ID `expiry_channel` (API 26+), kiểm tra quyền `POST_NOTIFICATIONS` (API 33+) trước khi gọi `notify()`, tạo `PendingIntent` mở `MainActivity` với extra `open_tab = "fridge"` |
| `ExpiryCheckWorker` (`worker/ExpiryCheckWorker.kt`) | `CoroutineWorker` đọc danh sách nguyên liệu từ Room (`AppDatabase`), lọc các mục `daysLeft <= 3` (kể cả đã quá hạn `< 0`), chống gửi > 1 lần/ngày bằng `lastNotifiedDay` trong `SharedPreferences` (TC-F19-07), dựng nội dung tối đa 3 tên bằng hàm thuần `buildNotificationContent` (rỗng → không gửi, BR-28) |
| `ExpiryScheduler` (`worker/ExpiryScheduler.kt`) | Lên lịch định kỳ bằng `enqueueUniquePeriodicWork("expiry_check", ExistingPeriodicWorkPolicy.KEEP, ...)` chu kỳ 24 giờ, `initialDelay` hướng tới ~08:00 sáng mỗi ngày (TC-F19-03); có hàm `runNowForDebug(context)` dùng `OneTimeWorkRequest` |
| `MainActivity` & `CuuHoTuLanhApp` | Đăng ký lịch định kỳ không trùng lặp, xin quyền `POST_NOTIFICATIONS` qua `ActivityResultContracts.RequestPermission` (từ chối vẫn chạy bình thường, TC-F19-02), xử lý `open_tab = "fridge"` ở cả `onCreate` và `onNewIntent` để tự chuyển sang tab **Tủ lạnh** |

### Cách test tính năng thông báo hết hạn
1. **Test trên thiết bị / máy ảo:**
   - Mở tab **Tủ lạnh** và thêm ít nhất 1 nguyên liệu có hạn sử dụng trong vòng **3 ngày tới** (hoặc đã quá hạn).
   - Cấp quyền Thông báo khi app hỏi (trên Android 13+).
   - Bấm vào thông báo trên thanh trạng thái → app tự động mở đúng tab **Tủ lạnh** (`open_tab = "fridge"`).
2. **Test bằng Unit Test / `TestListenableWorkerBuilder`:**
   - Chạy `.\gradlew.bat testDebugUnitTest` để kiểm tra `ExpiryNotificationTest` (phủ TC-F19-01 → TC-F19-08: dựng nội dung tối đa 3 tên, BR-28 danh sách rỗng không báo, lọc `daysLeft <= 3` gồm quá hạn, chống lặp `lastNotifiedDay`, `initialDelay` tới 08:00 và cấu hình `PeriodicWorkRequest`).
   - Có thể dùng `TestListenableWorkerBuilder<ExpiryCheckWorker>(context).build()` trong instrumented/Robolectric test để chạy trực tiếp `doWork()`.

> **Lưu ý kỹ thuật:** Chế độ **Doze** và các cơ chế **tiết kiệm pin (Battery Optimization)** của Android có thể làm tác vụ nền của `WorkManager` bị gom hoặc trì hoãn so với mốc hẹn ~08:00 sáng; điều này là hành vi chuẩn của hệ điều hành nhằm tối ưu thời lượng pin.




