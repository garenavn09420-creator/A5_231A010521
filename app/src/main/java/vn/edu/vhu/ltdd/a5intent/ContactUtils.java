package vn.edu.vhu.ltdd.a5intent;

import java.util.ArrayList;
import java.util.List;

/**
 * Lớp tiện ích thuần Java cho danh sách liên hệ (NC2) và phân tích văn bản chia sẻ (NC4).
 */
public final class ContactUtils {

    private ContactUtils() {
    }

    /**
     * Tạo danh sách mẫu ban đầu cho chức năng truyền danh sách đối tượng (NC2).
     */
    public static ArrayList<Contact> taoDanhSachMau() {
        ArrayList<Contact> list = new ArrayList<>();
        list.add(new Contact("Trần Minh Tuấn", "0909123456", "tuan.tm@vhu.edu.vn"));
        list.add(new Contact("Nguyễn Thảo Vy", "0912345678", "vy.nt@vhu.edu.vn"));
        return list;
    }

    /**
     * Đưa liên hệ mới lên đầu danh sách (tránh trùng theo số điện thoại hoặc họ tên).
     */
    public static void themHoacCapNhatDauDanhSach(List<Contact> danhSach, Contact moi, int gioiHan) {
        if (danhSach == null || moi == null || gioiHan <= 0) {
            return;
        }
        for (int i = danhSach.size() - 1; i >= 0; i--) {
            Contact item = danhSach.get(i);
            boolean trungSdt = !moi.getDienThoai().isEmpty()
                    && moi.getDienThoai().equals(item.getDienThoai());
            boolean trungTen = moi.getHoTen().equalsIgnoreCase(item.getHoTen());
            if (trungSdt || trungTen) {
                danhSach.remove(i);
            }
        }
        danhSach.add(0, moi);
        while (danhSach.size() > gioiHan) {
            danhSach.remove(danhSach.size() - 1);
        }
    }

    /**
     * Định dạng danh sách liên hệ để hiển thị rõ trên DetailActivity (NC2).
     */
    public static String dinhDangDanhSach(List<Contact> danhSach) {
        if (danhSach == null || danhSach.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < danhSach.size(); i++) {
            Contact c = danhSach.get(i);
            if (i > 0) {
                sb.append('\n');
            }
            sb.append(i + 1).append(". ").append(c.getHoTen());
            if (!c.getDienThoai().isEmpty()) {
                sb.append(" — ").append(c.getDienThoai());
            }
            if (!c.getEmail().isEmpty()) {
                sb.append(" (").append(c.getEmail()).append(')');
            }
        }
        return sb.toString();
    }

    /**
     * Phân tích văn bản chia sẻ từ ứng dụng khác (NC4).
     * Hỗ trợ dạng "Họ tên - Số điện thoại - Email" hoặc chuỗi tên đơn giản.
     */
    public static Contact phanTichVanBanChiaSe(String sharedText) {
        if (sharedText == null || sharedText.trim().isEmpty()) {
            return null;
        }
        String cleaned = sharedText.trim();
        if (cleaned.startsWith("Liên hệ:")) {
            cleaned = cleaned.substring("Liên hệ:".length()).trim();
        }
        String[] parts = cleaned.split("\\s*-\\s*");
        String hoTen = parts.length >= 1 ? parts[0].trim() : "";
        String dienThoai = parts.length >= 2 ? parts[1].trim() : "";
        String email = parts.length >= 3 ? parts[2].trim() : "";
        return new Contact(hoTen, dienThoai, email);
    }
}
