package vn.edu.vhu.ltdd.a5intent;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.IntentCompat;
import androidx.core.graphics.Insets;
import androidx.core.os.BundleCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "A5_231A010521";

    /** Hằng số khóa dùng chung giữa MainActivity và DetailActivity. */
    public static final String EXTRA_CONTACT = "extra_contact";
    public static final String EXTRA_NGUOI_GUI = "extra_nguoi_gui";
    public static final String EXTRA_CONTACT_LIST = "extra_contact_list";

    private static final String KEY_SAVED_LIST = "key_saved_contact_list";
    private static final String KEY_RETURNED_TEXT = "key_returned_text";
    private static final int MAX_CONTACTS = 5;

    private EditText edtHoTen, edtDienThoai, edtEmail;
    private TextView tvKetQuaTraVe;

    /** NC2: Danh sách liên hệ được đóng gói và truyền qua putParcelableArrayListExtra. */
    private final ArrayList<Contact> danhSachLienHe = new ArrayList<>();

    /** Bộ nhận kết quả trả về từ DetailActivity (Activity Result API). */
    private final ActivityResultLauncher<Intent> chiTietLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Contact daSua = IntentCompat.getParcelableExtra(
                            result.getData(), EXTRA_CONTACT, Contact.class);
                    if (daSua != null) {
                        edtHoTen.setText(daSua.getHoTen());
                        tvKetQuaTraVe.setText(getString(R.string.returned, daSua.getHoTen()));
                        ContactUtils.themHoacCapNhatDauDanhSach(danhSachLienHe, daSua, MAX_CONTACTS);
                        Log.d(TAG, "MainActivity nhận kết quả trả về (RESULT_OK): " + daSua.getHoTen());
                    }
                } else {
                    tvKetQuaTraVe.setText(R.string.returned_cancel);
                    Log.d(TAG, "MainActivity nhận kết quả trả về (RESULT_CANCELED)");
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "MainActivity -> onCreate");
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        edtHoTen = findViewById(R.id.edtHoTen);
        edtDienThoai = findViewById(R.id.edtDienThoai);
        edtEmail = findViewById(R.id.edtEmail);
        tvKetQuaTraVe = findViewById(R.id.tvKetQuaTraVe);

        Button btnChiTiet = findViewById(R.id.btnChiTiet);
        Button btnGoi = findViewById(R.id.btnGoi);
        Button btnWeb = findViewById(R.id.btnWeb);
        Button btnChiaSe = findViewById(R.id.btnChiaSe);

        if (savedInstanceState != null) {
            ArrayList<Contact> restored = BundleCompat.getParcelableArrayList(
                    savedInstanceState, KEY_SAVED_LIST, Contact.class);
            if (restored != null) {
                danhSachLienHe.clear();
                danhSachLienHe.addAll(restored);
            }
            String savedReturned = savedInstanceState.getString(KEY_RETURNED_TEXT);
            if (savedReturned != null) {
                tvKetQuaTraVe.setText(savedReturned);
            }
        } else {
            danhSachLienHe.addAll(ContactUtils.taoDanhSachMau());
            // NC4: Xử lý văn bản chia sẻ nếu app được mở qua ACTION_SEND
            xuLyDuLieuChiaSe(getIntent());
        }

        btnChiTiet.setOnClickListener(v -> moManHinhChiTiet());
        btnGoi.setOnClickListener(v -> goiDien());
        btnWeb.setOnClickListener(v -> moTrangWeb());
        btnChiaSe.setOnClickListener(v -> chiaSe());
    }

    @Override
    protected void onNewIntent(@NonNull Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        xuLyDuLieuChiaSe(intent);
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putParcelableArrayList(KEY_SAVED_LIST, new ArrayList<>(danhSachLienHe));
        outState.putString(KEY_RETURNED_TEXT, tvKetQuaTraVe.getText().toString());
    }

    // ==================== VÒNG ĐỜI ACTIVITY (PHẦN 6) ====================

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "MainActivity -> onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "MainActivity -> onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "MainActivity -> onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "MainActivity -> onStop");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "MainActivity -> onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "MainActivity -> onDestroy");
    }

    // ==================== NC4: NHẬN DỮ LIỆU CHIA SẺ ====================

    private void xuLyDuLieuChiaSe(Intent incoming) {
        if (incoming == null) {
            return;
        }
        if (Intent.ACTION_SEND.equals(incoming.getAction())
                && "text/plain".equals(incoming.getType())) {
            String sharedText = incoming.getStringExtra(Intent.EXTRA_TEXT);
            if (sharedText != null && !sharedText.trim().isEmpty()) {
                Contact parsed = ContactUtils.phanTichVanBanChiaSe(sharedText);
                if (parsed != null) {
                    edtHoTen.setText(parsed.getHoTen());
                    if (!parsed.getDienThoai().isEmpty()) {
                        edtDienThoai.setText(parsed.getDienThoai());
                    }
                    if (!parsed.getEmail().isEmpty()) {
                        edtEmail.setText(parsed.getEmail());
                    }
                }
                tvKetQuaTraVe.setText(getString(R.string.received_shared, sharedText.trim()));
                Toast.makeText(this, R.string.toast_received_shared, Toast.LENGTH_SHORT).show();
                Log.d(TAG, "NC4 - Nhận ACTION_SEND text/plain: " + sharedText.trim());
            }
        }
    }

    // ==================== INTENT TƯỜNG MINH (explicit) ====================

    private void moManHinhChiTiet() {
        edtHoTen.setError(null);
        String hoTen = edtHoTen.getText().toString().trim();
        if (hoTen.isEmpty()) {
            edtHoTen.setError(getString(R.string.err_empty));
            edtHoTen.requestFocus();
            return;
        }
        Contact contact = new Contact(
                hoTen,
                edtDienThoai.getText().toString().trim(),
                edtEmail.getText().toString().trim()
        );
        ContactUtils.themHoacCapNhatDauDanhSach(danhSachLienHe, contact, MAX_CONTACTS);

        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(EXTRA_CONTACT, contact);
        intent.putExtra(EXTRA_NGUOI_GUI, TAG);
        // NC2: Truyền cả danh sách đối tượng Parcelable sang màn hình 2
        intent.putParcelableArrayListExtra(EXTRA_CONTACT_LIST, new ArrayList<>(danhSachLienHe));
        chiTietLauncher.launch(intent);
    }

    // ==================== INTENT NGẦM ĐỊNH (implicit) ====================

    private void goiDien() {
        edtDienThoai.setError(null);
        String sdt = edtDienThoai.getText().toString().trim();
        if (sdt.isEmpty()) {
            edtDienThoai.setError(getString(R.string.err_empty));
            edtDienThoai.requestFocus();
            return;
        }
        Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + sdt));
        moAnToan(intent);
    }

    private void moTrangWeb() {
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(getString(R.string.school_url)));
        moAnToan(intent);
    }

    private void chiaSe() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.share_subject));
        intent.putExtra(Intent.EXTRA_TEXT, getString(R.string.share_text,
                edtHoTen.getText().toString().trim(),
                edtDienThoai.getText().toString().trim()));
        moAnToan(Intent.createChooser(intent, getString(R.string.share_title)));
    }

    /**
     * Từ Android 11, resolveActivity() thường trả về null do giới hạn hiển thị gói.
     * Bẫy ngoại lệ ActivityNotFoundException là cách gọn và an toàn nhất.
     */
    private void moAnToan(Intent intent) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, R.string.err_no_app, Toast.LENGTH_SHORT).show();
            Log.w(TAG, "Không có ứng dụng nào xử lý: " + intent.getAction(), e);
        }
    }
}
