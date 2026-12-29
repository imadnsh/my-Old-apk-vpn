package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Util;

/* renamed from: js1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11664js1 extends AbstractC13402uY1 {
    public static final Parcelable.Creator<C11664js1> CREATOR = new DX0(20);

    /* renamed from: a */
    public final long f50421a;

    /* renamed from: b */
    public final long f50422b;

    /* renamed from: c */
    public final byte[] f50423c;

    public C11664js1(long j, long j2, byte[] bArr) {
        this.f50421a = j2;
        this.f50422b = j;
        this.f50423c = bArr;
    }

    @Override // p000.AbstractC13402uY1
    public final String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 PrivateCommand { ptsAdjustment=");
        sb.append(this.f50421a);
        sb.append(", identifier= ");
        return GD0.m2527i(this.f50422b, " }", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f50421a);
        parcel.writeLong(this.f50422b);
        parcel.writeByteArray(this.f50423c);
    }

    public C11664js1(Parcel parcel) {
        this.f50421a = parcel.readLong();
        this.f50422b = parcel.readLong();
        this.f50423c = (byte[]) Util.castNonNull(parcel.createByteArray());
    }
}
