package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* renamed from: gX0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11114gX0 implements Metadata.Entry {
    public static final Parcelable.Creator<C11114gX0> CREATOR = new C0533I3(29);

    /* renamed from: a */
    public final String f45638a;

    /* renamed from: b */
    public final byte[] f45639b;

    /* renamed from: c */
    public final int f45640c;

    /* renamed from: d */
    public final int f45641d;

    public C11114gX0(String str, byte[] bArr, int i, int i2) {
        this.f45638a = str;
        this.f45639b = bArr;
        this.f45640c = i;
        this.f45641d = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C11114gX0.class == obj.getClass()) {
            C11114gX0 c11114gX0 = (C11114gX0) obj;
            if (this.f45638a.equals(c11114gX0.f45638a) && Arrays.equals(this.f45639b, c11114gX0.f45639b) && this.f45640c == c11114gX0.f45640c && this.f45641d == c11114gX0.f45641d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f45639b) + AbstractC13186t92.m34585c(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31, this.f45638a)) * 31) + this.f45640c) * 31) + this.f45641d;
    }

    public final String toString() {
        byte[] bArr = this.f45639b;
        int i = this.f45641d;
        return GD0.m2530l(this.f45638a, ", value=", new StringBuilder("mdta: key="), i != 1 ? i != 23 ? i != 67 ? Util.toHexString(bArr) : String.valueOf(Uv2.m7470B(bArr)) : String.valueOf(Float.intBitsToFloat(Uv2.m7470B(bArr))) : Util.fromUtf8Bytes(bArr));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f45638a);
        parcel.writeByteArray(this.f45639b);
        parcel.writeInt(this.f45640c);
        parcel.writeInt(this.f45641d);
    }

    public C11114gX0(Parcel parcel) {
        this.f45638a = (String) Util.castNonNull(parcel.readString());
        this.f45639b = (byte[]) Util.castNonNull(parcel.createByteArray());
        this.f45640c = parcel.readInt();
        this.f45641d = parcel.readInt();
    }
}
