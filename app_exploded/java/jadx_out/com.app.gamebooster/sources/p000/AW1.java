package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AW1 implements Metadata.Entry {
    public static final Parcelable.Creator<AW1> CREATOR = new DX0(25);

    /* renamed from: a */
    public final float f264a;

    /* renamed from: b */
    public final int f265b;

    public AW1(float f, int i) {
        this.f264a = f;
        this.f265b = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && AW1.class == obj.getClass()) {
            AW1 aw1 = (AW1) obj;
            if (this.f264a == aw1.f264a && this.f265b == aw1.f265b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Float.valueOf(this.f264a).hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f265b;
    }

    public final String toString() {
        return "smta: captureFrameRate=" + this.f264a + ", svcTemporalLayerCount=" + this.f265b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.f264a);
        parcel.writeInt(this.f265b);
    }

    public AW1(Parcel parcel) {
        this.f264a = parcel.readFloat();
        this.f265b = parcel.readInt();
    }
}
