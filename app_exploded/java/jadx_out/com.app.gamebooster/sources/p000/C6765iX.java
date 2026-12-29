package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: iX */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6765iX extends AbstractC8208u {
    public static final Parcelable.Creator<C6765iX> CREATOR = new C11767kX1(3);

    /* renamed from: c */
    public int f47157c;

    /* renamed from: d */
    public int f47158d;

    /* renamed from: e */
    public int f47159e;

    /* renamed from: f */
    public int f47160f;

    /* renamed from: g */
    public int f47161g;

    public C6765iX(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f47157c = 0;
        this.f47157c = parcel.readInt();
        this.f47158d = parcel.readInt();
        this.f47159e = parcel.readInt();
        this.f47160f = parcel.readInt();
        this.f47161g = parcel.readInt();
    }

    @Override // p000.AbstractC8208u, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f47157c);
        parcel.writeInt(this.f47158d);
        parcel.writeInt(this.f47159e);
        parcel.writeInt(this.f47160f);
        parcel.writeInt(this.f47161g);
    }
}
