package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: z21, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14141z21 implements Metadata.Entry {
    public static final Parcelable.Creator<C14141z21> CREATOR = new DX0(9);

    /* renamed from: a */
    public final long f61604a;

    /* renamed from: b */
    public final long f61605b;

    /* renamed from: c */
    public final long f61606c;

    public C14141z21(long j, long j2, long j3) {
        this.f61604a = j;
        this.f61605b = j2;
        this.f61606c = j3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14141z21)) {
            return false;
        }
        C14141z21 c14141z21 = (C14141z21) obj;
        return this.f61604a == c14141z21.f61604a && this.f61605b == c14141z21.f61605b && this.f61606c == c14141z21.f61606c;
    }

    public final int hashCode() {
        return IK1.m3482g0(this.f61606c) + ((IK1.m3482g0(this.f61605b) + ((IK1.m3482g0(this.f61604a) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31)) * 31);
    }

    public final String toString() {
        return "Mp4Timestamp: creation time=" + this.f61604a + ", modification time=" + this.f61605b + ", timescale=" + this.f61606c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f61604a);
        parcel.writeLong(this.f61605b);
        parcel.writeLong(this.f61606c);
    }

    public C14141z21(Parcel parcel) {
        this.f61604a = parcel.readLong();
        this.f61605b = parcel.readLong();
        this.f61606c = parcel.readLong();
    }
}
