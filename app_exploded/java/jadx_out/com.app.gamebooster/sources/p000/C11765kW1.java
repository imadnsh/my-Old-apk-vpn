package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.Arrays;

/* renamed from: kW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11765kW1 implements Parcelable {
    public static final Parcelable.Creator<C11765kW1> CREATOR = new DX0(24);

    /* renamed from: a */
    public final long f50893a;

    /* renamed from: b */
    public final long f50894b;

    /* renamed from: c */
    public final int f50895c;

    public C11765kW1(long j, long j2, int i) {
        Assertions.checkArgument(j < j2);
        this.f50893a = j;
        this.f50894b = j2;
        this.f50895c = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C11765kW1.class == obj.getClass()) {
            C11765kW1 c11765kW1 = (C11765kW1) obj;
            if (this.f50893a == c11765kW1.f50893a && this.f50894b == c11765kW1.f50894b && this.f50895c == c11765kW1.f50895c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f50893a), Long.valueOf(this.f50894b), Integer.valueOf(this.f50895c)});
    }

    public final String toString() {
        return Util.formatInvariant("Segment: startTimeMs=%d, endTimeMs=%d, speedDivisor=%d", Long.valueOf(this.f50893a), Long.valueOf(this.f50894b), Integer.valueOf(this.f50895c));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f50893a);
        parcel.writeLong(this.f50894b);
        parcel.writeInt(this.f50895c);
    }
}
