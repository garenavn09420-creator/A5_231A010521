# A5_231A010521 — Lab A5: Chuyển màn hình & Truyền dữ liệu bằng Intent

- **Học phần:** INT4211 – Lập trình trên các thiết bị di động
- **Sinh viên:** Lê Hoàng Thiện Nhân
- **MSSV:** 231A010521
- **Package:** `vn.edu.vhu.ltdd.a5intent`
- **Ngôn ngữ / SDK:** Java / Minimum SDK API 24

## Chức năng đã hoàn thành
1. **Hai màn hình (`MainActivity` ↔ `DetailActivity`) & đóng gói `Parcelable`:**
   - Truyền đối tượng `Contact` (`Parcelable`) và chuỗi `EXTRA_NGUOI_GUI` qua Intent tường minh bằng các hằng số khóa `public static final`.
   - Nhận kết quả trả về hai chiều qua `Activity Result API` (`registerForActivityResult`), xử lý đầy đủ cả `RESULT_OK` (cập nhật họ tên mới) và `RESULT_CANCELED` (bấm Hủy / nhấn Back).
2. **Ba Intent ngầm định (Implicit Intent) + bẫy `ActivityNotFoundException`:**
   - **Gọi (`ACTION_DIAL`)** với `Uri.parse("tel:" + sdt)` (không cần quyền `CALL_PHONE`).
   - **Web trường (`ACTION_VIEW`)** mở `https://vhu.edu.vn`.
   - **Chia sẻ (`ACTION_SEND`)** bọc trong `Intent.createChooser(...)`.
3. **Thí nghiệm vòng đời hai Activity:**
   - Ghi đầy đủ `Log.d("A5_231A010521", ...)` ở tất cả 7 callback (`onCreate`, `onStart`, `onResume`, `onPause`, `onStop`, `onRestart`, `onDestroy`) trên cả hai màn hình.
4. **Hai bài nâng cao đã chọn (2/4 bài):**
   - **NC2:** Truyền danh sách đối tượng `ArrayList<Contact>` sang `DetailActivity` bằng `putParcelableArrayListExtra` và nhận lại bằng `IntentCompat.getParcelableArrayListExtra`.
   - **NC4:** Khai báo `<intent-filter>` cho `ACTION_SEND` (`text/plain`) trong `AndroidManifest.xml`, cho phép các ứng dụng khác chia sẻ văn bản trực tiếp sang `MainActivity` và tự động điền thông tin liên hệ.

## Kiểm thử nhanh
```powershell
.\gradlew.bat testDebugUnitTest assembleDebug
```
