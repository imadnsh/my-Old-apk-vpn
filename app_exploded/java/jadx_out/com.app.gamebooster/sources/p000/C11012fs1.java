package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* renamed from: fs1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11012fs1 extends AbstractC8794Cq0 {
    public static final Parcelable.Creator<C11012fs1> CREATOR = new DX0(19);

    /* renamed from: b */
    public final String f45248b;

    /* renamed from: c */
    public final byte[] f45249c;

    public C11012fs1(String str, byte[] bArr) {
        super("PRIV");
        this.f45248b = str;
        this.f45249c = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C11012fs1.class == obj.getClass()) {
            C11012fs1 c11012fs1 = (C11012fs1) obj;
            if (Util.areEqual(this.f45248b, c11012fs1.f45248b) && Arrays.equals(this.f45249c, c11012fs1.f45249c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f45248b;
        return Arrays.hashCode(this.f45249c) + ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // p000.AbstractC8794Cq0
    public final String toString() {
        return this.f2237a + ": owner=" + this.f45248b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f45248b);
        parcel.writeByteArray(this.f45249c);
    }

    public C11012fs1(Parcel parcel) {
        super("PRIV");
        this.f45248b = (String) Util.castNonNull(parcel.readString());
        this.f45249c = (byte[]) Util.castNonNull(parcel.createByteArray());
    }
}
