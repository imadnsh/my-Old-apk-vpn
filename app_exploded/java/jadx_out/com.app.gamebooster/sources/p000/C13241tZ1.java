package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* renamed from: tZ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13241tZ1 implements Parcelable {
    public static final Parcelable.Creator<C13241tZ1> CREATOR = new DX0(29);

    /* renamed from: a */
    public int f57808a;

    /* renamed from: b */
    public int f57809b;

    /* renamed from: c */
    public int[] f57810c;

    /* renamed from: d */
    public boolean f57811d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f57808a + ", mGapDir=" + this.f57809b + ", mHasUnwantedGapAfter=" + this.f57811d + ", mGapPerSpan=" + Arrays.toString(this.f57810c) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f57808a);
        parcel.writeInt(this.f57809b);
        parcel.writeInt(this.f57811d ? 1 : 0);
        int[] iArr = this.f57810c;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f57810c);
        }
    }
}
