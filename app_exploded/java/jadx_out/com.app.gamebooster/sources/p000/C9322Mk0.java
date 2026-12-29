package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* renamed from: Mk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9322Mk0 implements Parcelable {
    public static final Parcelable.Creator<C9322Mk0> CREATOR = new C0533I3(21);

    /* renamed from: a */
    public final int f9600a;

    /* renamed from: b */
    public final int f9601b;

    /* renamed from: c */
    public final String f9602c;

    /* renamed from: d */
    public final String f9603d;

    /* renamed from: e */
    public final String f9604e;

    /* renamed from: f */
    public final String f9605f;

    public C9322Mk0(int i, int i2, String str, String str2, String str3, String str4) {
        this.f9600a = i;
        this.f9601b = i2;
        this.f9602c = str;
        this.f9603d = str2;
        this.f9604e = str3;
        this.f9605f = str4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9322Mk0.class == obj.getClass()) {
            C9322Mk0 c9322Mk0 = (C9322Mk0) obj;
            if (this.f9600a == c9322Mk0.f9600a && this.f9601b == c9322Mk0.f9601b && TextUtils.equals(this.f9602c, c9322Mk0.f9602c) && TextUtils.equals(this.f9603d, c9322Mk0.f9603d) && TextUtils.equals(this.f9604e, c9322Mk0.f9604e) && TextUtils.equals(this.f9605f, c9322Mk0.f9605f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = ((this.f9600a * 31) + this.f9601b) * 31;
        String str = this.f9602c;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f9603d;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f9604e;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f9605f;
        return hashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f9600a);
        parcel.writeInt(this.f9601b);
        parcel.writeString(this.f9602c);
        parcel.writeString(this.f9603d);
        parcel.writeString(this.f9604e);
        parcel.writeString(this.f9605f);
    }

    public C9322Mk0(Parcel parcel) {
        this.f9600a = parcel.readInt();
        this.f9601b = parcel.readInt();
        this.f9602c = parcel.readString();
        this.f9603d = parcel.readString();
        this.f9604e = parcel.readString();
        this.f9605f = parcel.readString();
    }
}
