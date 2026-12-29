package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: c21, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10389c21 implements Metadata.Entry {
    public static final Parcelable.Creator<C10389c21> CREATOR = new DX0(7);

    /* renamed from: a */
    public final long f22232a;

    /* renamed from: b */
    public final long f22233b;

    /* renamed from: c */
    public final long f22234c;

    /* renamed from: d */
    public final long f22235d;

    /* renamed from: e */
    public final long f22236e;

    public C10389c21(long j, long j2, long j3, long j4, long j5) {
        this.f22232a = j;
        this.f22233b = j2;
        this.f22234c = j3;
        this.f22235d = j4;
        this.f22236e = j5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C10389c21.class == obj.getClass()) {
            C10389c21 c10389c21 = (C10389c21) obj;
            if (this.f22232a == c10389c21.f22232a && this.f22233b == c10389c21.f22233b && this.f22234c == c10389c21.f22234c && this.f22235d == c10389c21.f22235d && this.f22236e == c10389c21.f22236e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return IK1.m3482g0(this.f22236e) + ((IK1.m3482g0(this.f22235d) + ((IK1.m3482g0(this.f22234c) + ((IK1.m3482g0(this.f22233b) + ((IK1.m3482g0(this.f22232a) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Motion photo metadata: photoStartPosition=" + this.f22232a + ", photoSize=" + this.f22233b + ", photoPresentationTimestampUs=" + this.f22234c + ", videoStartPosition=" + this.f22235d + ", videoSize=" + this.f22236e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f22232a);
        parcel.writeLong(this.f22233b);
        parcel.writeLong(this.f22234c);
        parcel.writeLong(this.f22235d);
        parcel.writeLong(this.f22236e);
    }

    public C10389c21(Parcel parcel) {
        this.f22232a = parcel.readLong();
        this.f22233b = parcel.readLong();
        this.f22234c = parcel.readLong();
        this.f22235d = parcel.readLong();
        this.f22236e = parcel.readLong();
    }
}
