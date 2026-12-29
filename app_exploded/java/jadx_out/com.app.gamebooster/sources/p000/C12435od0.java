package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.C1809b;
import java.util.ArrayList;

/* renamed from: od0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12435od0 implements Parcelable {
    public static final Parcelable.Creator<C12435od0> CREATOR = new C0533I3(17);

    /* renamed from: a */
    public ArrayList f54108a;

    /* renamed from: b */
    public ArrayList f54109b;

    /* renamed from: c */
    public C1809b[] f54110c;

    /* renamed from: d */
    public int f54111d;

    /* renamed from: e */
    public String f54112e;

    /* renamed from: f */
    public ArrayList f54113f;

    /* renamed from: g */
    public ArrayList f54114g;

    /* renamed from: h */
    public ArrayList f54115h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.f54108a);
        parcel.writeStringList(this.f54109b);
        parcel.writeTypedArray(this.f54110c, i);
        parcel.writeInt(this.f54111d);
        parcel.writeString(this.f54112e);
        parcel.writeStringList(this.f54113f);
        parcel.writeTypedList(this.f54114g);
        parcel.writeTypedList(this.f54115h);
    }
}
