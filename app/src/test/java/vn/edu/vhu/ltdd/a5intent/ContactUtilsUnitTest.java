package vn.edu.vhu.ltdd.a5intent;

import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class ContactUtilsUnitTest {

    @Test
    public void testUpsertContactKeepsUniqueAndMaxSize() {
        ArrayList<Contact> list = ContactUtils.taoDanhSachMau();
        assertEquals(2, list.size());

        Contact c1 = new Contact("Lê Hoàng Thiện Nhân", "0901234567", "nhan@vhu.edu.vn");
        ContactUtils.themHoacCapNhatDauDanhSach(list, c1, 3);
        assertEquals(3, list.size());
        assertEquals("Lê Hoàng Thiện Nhân", list.get(0).getHoTen());

        // Cập nhật lại cùng số điện thoại không tạo bản trùng
        Contact c1Updated = new Contact("Lê Hoàng Thiện Nhân (Đã sửa)", "0901234567", "nhan@vhu.edu.vn");
        ContactUtils.themHoacCapNhatDauDanhSach(list, c1Updated, 3);
        assertEquals(3, list.size());
        assertEquals("Lê Hoàng Thiện Nhân (Đã sửa)", list.get(0).getHoTen());
    }

    @Test
    public void testFormatContactList() {
        ArrayList<Contact> list = new ArrayList<>();
        list.add(new Contact("Nguyễn Văn A", "0909000111", "a@vhu.edu.vn"));
        list.add(new Contact("Trần Thị B", "", ""));
        String formatted = ContactUtils.dinhDangDanhSach(list);
        assertTrue(formatted.contains("1. Nguyễn Văn A — 0909000111 (a@vhu.edu.vn)"));
        assertTrue(formatted.contains("2. Trần Thị B"));
    }

    @Test
    public void testParseSharedTextFullFormat() {
        Contact c = ContactUtils.phanTichVanBanChiaSe("Liên hệ: Phạm Gia Huy - 0987654321 - huy@vhu.edu.vn");
        assertNotNull(c);
        assertEquals("Phạm Gia Huy", c.getHoTen());
        assertEquals("0987654321", c.getDienThoai());
        assertEquals("huy@vhu.edu.vn", c.getEmail());
    }

    @Test
    public void testParseSharedTextSimpleAndEmpty() {
        Contact simple = ContactUtils.phanTichVanBanChiaSe("  Nguyễn Minh Anh  ");
        assertNotNull(simple);
        assertEquals("Nguyễn Minh Anh", simple.getHoTen());
        assertEquals("", simple.getDienThoai());
        assertNull(ContactUtils.phanTichVanBanChiaSe("   "));
    }
}
