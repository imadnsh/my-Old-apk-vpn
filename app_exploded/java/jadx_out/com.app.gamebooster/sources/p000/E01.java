package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class E01 extends AbstractC8794Cq0 {
    public static final Parcelable.Creator<E01> CREATOR = new DX0(5);

    /* renamed from: b */
    public final int f3091b;

    /* renamed from: c */
    public final int f3092c;

    /* renamed from: d */
    public final int f3093d;

    /* renamed from: e */
    public final int[] f3094e;

    /* renamed from: f */
    public final int[] f3095f;

    public E01(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f3091b = i;
        this.f3092c = i2;
        this.f3093d = i3;
        this.f3094e = iArr;
        this.f3095f = iArr2;
    }

    @Override // p000.AbstractC8794Cq0, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && E01.class == obj.getClass()) {
            E01 e01 = (E01) obj;
            if (this.f3091b == e01.f3091b && this.f3092c == e01.f3092c && this.f3093d == e01.f3093d && Arrays.equals(this.f3094e, e01.f3094e) && Arrays.equals(this.f3095f, e01.f3095f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f3095f) + ((Arrays.hashCode(this.f3094e) + ((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f3091b) * 31) + this.f3092c) * 31) + this.f3093d) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f3091b);
        parcel.writeInt(this.f3092c);
        parcel.writeInt(this.f3093d);
        parcel.writeIntArray(this.f3094e);
        parcel.writeIntArray(this.f3095f);
    }

    public E01(Parcel parcel) {
        super("MLLT");
        this.f3091b = parcel.readInt();
        this.f3092c = parcel.readInt();
        this.f3093d = parcel.readInt();
        this.f3094e = (int[]) Util.castNonNull(parcel.createIntArray());
        this.f3095f = (int[]) Util.castNonNull(parcel.createIntArray());
    }
}
