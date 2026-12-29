package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: Me */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0847Me extends AbstractC8208u {
    public static final Parcelable.Creator<C0847Me> CREATOR = new C11767kX1(1);

    /* renamed from: c */
    public boolean f9462c;

    /* renamed from: d */
    public boolean f9463d;

    /* renamed from: e */
    public int f9464e;

    /* renamed from: f */
    public float f9465f;

    /* renamed from: g */
    public boolean f9466g;

    public C0847Me(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f9462c = parcel.readByte() != 0;
        this.f9463d = parcel.readByte() != 0;
        this.f9464e = parcel.readInt();
        this.f9465f = parcel.readFloat();
        this.f9466g = parcel.readByte() != 0;
    }

    @Override // p000.AbstractC8208u, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.f9462c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f9463d ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f9464e);
        parcel.writeFloat(this.f9465f);
        parcel.writeByte(this.f9466g ? (byte) 1 : (byte) 0);
    }
}
