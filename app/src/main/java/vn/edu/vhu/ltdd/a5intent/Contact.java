package vn.edu.vhu.ltdd.a5intent;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

/**
 * Đối tượng liên hệ được đóng gói bằng Parcelable để truyền qua Intent giữa các Activity.
 * Thứ tự đọc trong Contact(Parcel) phải trùng khớp tuyệt đối với thứ tự ghi trong writeToParcel.
 */
public class Contact implements Parcelable {

    private String hoTen;
    private String dienThoai;
    private String email;

    public Contact(String hoTen, String dienThoai, String email) {
        this.hoTen = hoTen != null ? hoTen : "";
        this.dienThoai = dienThoai != null ? dienThoai : "";
        this.email = email != null ? email : "";
    }

    /** Đọc lại dữ liệu đúng thứ tự đã ghi trong writeToParcel. */
    protected Contact(Parcel in) {
        hoTen = in.readString();
        dienThoai = in.readString();
        email = in.readString();
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(hoTen);
        dest.writeString(dienThoai);
        dest.writeString(email);
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Contact> CREATOR = new Creator<Contact>() {
        @Override
        public Contact createFromParcel(Parcel in) {
            return new Contact(in);
        }

        @Override
        public Contact[] newArray(int size) {
            return new Contact[size];
        }
    };

    public String getHoTen() {
        return hoTen;
    }

    public String getDienThoai() {
        return dienThoai;
    }

    public String getEmail() {
        return email;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen != null ? hoTen : "";
    }
}
