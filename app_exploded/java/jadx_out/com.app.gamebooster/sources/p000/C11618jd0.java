package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: jd0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11618jd0 implements Parcelable {
    public static final Parcelable.Creator<C11618jd0> CREATOR = new C0533I3(16);

    /* renamed from: a */
    public String f50155a;

    /* renamed from: b */
    public int f50156b;

    public C11618jd0(String str, int i) {
        this.f50155a = str;
        this.f50156b = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f50155a);
        parcel.writeInt(this.f50156b);
    }
}
