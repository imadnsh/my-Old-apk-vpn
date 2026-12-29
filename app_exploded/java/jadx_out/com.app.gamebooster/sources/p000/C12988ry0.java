package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: ry0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12988ry0 extends AbstractC8794Cq0 {
    public static final Parcelable.Creator<C12988ry0> CREATOR = new C0533I3(25);

    /* renamed from: b */
    public final String f56598b;

    /* renamed from: c */
    public final String f56599c;

    /* renamed from: d */
    public final String f56600d;

    public C12988ry0(String str, String str2, String str3) {
        super("----");
        this.f56598b = str;
        this.f56599c = str2;
        this.f56600d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C12988ry0.class == obj.getClass()) {
            C12988ry0 c12988ry0 = (C12988ry0) obj;
            if (Util.areEqual(this.f56599c, c12988ry0.f56599c) && Util.areEqual(this.f56598b, c12988ry0.f56598b) && Util.areEqual(this.f56600d, c12988ry0.f56600d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f56598b;
        int hashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f56599c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f56600d;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p000.AbstractC8794Cq0
    public final String toString() {
        return this.f2237a + ": domain=" + this.f56598b + ", description=" + this.f56599c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f2237a);
        parcel.writeString(this.f56598b);
        parcel.writeString(this.f56600d);
    }

    public C12988ry0(Parcel parcel) {
        super("----");
        this.f56598b = (String) Util.castNonNull(parcel.readString());
        this.f56599c = (String) Util.castNonNull(parcel.readString());
        this.f56600d = (String) Util.castNonNull(parcel.readString());
    }
}
