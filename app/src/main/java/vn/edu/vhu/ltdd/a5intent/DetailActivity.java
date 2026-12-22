package vn.edu.vhu.ltdd.a5intent;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.IntentCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class DetailActivity extends AppCompatActivity {

    private static final String TAG = "A5_231A010521";
    private static final String KEY_DRAFT_NAME = "key_draft_name";

    private Contact contact;
    private EditText edtHoTenMoi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "DetailActivity -> onCreate");
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        TextView tvThongTin = findViewById(R.id.tvThongTin);
        TextView tvNguoiGui = findViewById(R.id.tvNguoiGui);
        TextView tvDanhSachTitle = findViewById(R.id.tvDanhSachTitle);
        TextView tvDanhSach = findViewById(R.id.tvDanhSach);
        edtHoTenMoi = findViewById(R.id.edtHoTenMoi);
        Button btnLuu = findViewById(R.id.btnLuu);
        Button btnHuy = findViewById(R.id.btnHuy);

        // Lấy dữ liệu do màn hình 1 gửi sang
        contact = IntentCompat.getParcelableExtra(
                getIntent(), MainActivity.EXTRA_CONTACT, Contact.class);
        String nguoiGui = getIntent().getStringExtra(MainActivity.EXTRA_NGUOI_GUI);

        // NC2: Nhận danh sách đối tượng Parcelable truyền qua putParcelableArrayListExtra
        ArrayList<Contact> danhSach = IntentCompat.getParcelableArrayListExtra(
                getIntent(), MainActivity.EXTRA_CONTACT_LIST, Contact.class);
        if (danhSach != null && !danhSach.isEmpty()) {
            tvDanhSachTitle.setText(getString(R.string.contact_list_title, danhSach.size()));
            tvDanhSach.setText(ContactUtils.dinhDangDanhSach(danhSach));
        } else {
            tvDanhSachTitle.setText(getString(R.string.contact_list_title, 0));
            tvDanhSach.setText(R.string.contact_list_empty);
        }

        if (contact == null) {
            tvThongTin.setText(R.string.no_data);
            Log.w(TAG, "Không nhận được Contact từ Intent");
            btnHuy.setOnClickListener(v -> {
                setResult(RESULT_CANCELED);
                finish();
            });
            return;
        }

        tvThongTin.setText(getString(R.string.detail_format,
                contact.getHoTen(), contact.getDienThoai(), contact.getEmail()));
        tvNguoiGui.setText(getString(R.string.sent_by, nguoiGui != null ? nguoiGui : ""));

        // Giữ nội dung đang gõ dở trong ô nhập khi xoay màn hình (onSaveInstanceState)
        if (savedInstanceState != null && savedInstanceState.containsKey(KEY_DRAFT_NAME)) {
            edtHoTenMoi.setText(savedInstanceState.getString(KEY_DRAFT_NAME));
        } else {
            edtHoTenMoi.setText(contact.getHoTen());
        }

        btnLuu.setOnClickListener(v -> luuVaQuayLai());
        btnHuy.setOnClickListener(v -> {
            Log.d(TAG, "DetailActivity -> người dùng bấm Hủy (RESULT_CANCELED)");
            setResult(RESULT_CANCELED);
            finish();
        });
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        if (edtHoTenMoi != null) {
            outState.putString(KEY_DRAFT_NAME, edtHoTenMoi.getText().toString());
        }
    }

    // ==================== VÒNG ĐỜI ACTIVITY (PHẦN 6) ====================

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "DetailActivity -> onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "DetailActivity -> onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "DetailActivity -> onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "DetailActivity -> onStop");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "DetailActivity -> onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "DetailActivity -> onDestroy");
    }

    /** Trả dữ liệu đã sửa về màn hình gọi. */
    private void luuVaQuayLai() {
        edtHoTenMoi.setError(null);
        String hoTenMoi = edtHoTenMoi.getText().toString().trim();
        if (hoTenMoi.isEmpty()) {
            edtHoTenMoi.setError(getString(R.string.err_empty));
            edtHoTenMoi.requestFocus();
            return;
        }
        contact.setHoTen(hoTenMoi);

        Intent ketQua = new Intent();
        ketQua.putExtra(MainActivity.EXTRA_CONTACT, contact);
        setResult(RESULT_OK, ketQua);
        Log.d(TAG, "DetailActivity trả kết quả về (RESULT_OK): " + hoTenMoi);
        finish();
    }
}
