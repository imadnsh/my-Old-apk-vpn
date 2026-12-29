package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: y21, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13979y21 implements Metadata.Entry {
    public static final Parcelable.Creator<C13979y21> CREATOR = new DX0(8);

    /* renamed from: a */
    public final float f60884a;

    /* renamed from: b */
    public final float f60885b;

    public C13979y21(float f, float f2) {
        Assertions.checkArgument(f >= -90.0f && f <= 90.0f && f2 >= -180.0f && f2 <= 180.0f, "Invalid latitude or longitude");
        this.f60884a = f;
        this.f60885b = f2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C13979y21.class == obj.getClass()) {
            C13979y21 c13979y21 = (C13979y21) obj;
            if (this.f60884a == c13979y21.f60884a && this.f60885b == c13979y21.f60885b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.valueOf(this.f60885b).hashCode() + ((Float.valueOf(this.f60884a).hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31);
    }

    public final String toString() {
        return "xyz: latitude=" + this.f60884a + ", longitude=" + this.f60885b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.f60884a);
        parcel.writeFloat(this.f60885b);
    }

    public C13979y21(Parcel parcel) {
        this.f60884a = parcel.readFloat();
        this.f60885b = parcel.readFloat();
    }
}
