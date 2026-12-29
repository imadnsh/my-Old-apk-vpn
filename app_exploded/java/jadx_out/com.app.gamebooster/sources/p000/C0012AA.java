package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: AA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0012AA extends AbstractC8794Cq0 {
    public static final Parcelable.Creator<C0012AA> CREATOR = new C0533I3(12);

    /* renamed from: b */
    public final String f90b;

    /* renamed from: c */
    public final String f91c;

    /* renamed from: d */
    public final String f92d;

    public C0012AA(String str, String str2, String str3) {
        super("COMM");
        this.f90b = str;
        this.f91c = str2;
        this.f92d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0012AA.class == obj.getClass()) {
            C0012AA c0012aa = (C0012AA) obj;
            if (Util.areEqual(this.f91c, c0012aa.f91c) && Util.areEqual(this.f90b, c0012aa.f90b) && Util.areEqual(this.f92d, c0012aa.f92d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f90b;
        int hashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f91c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f92d;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // p000.AbstractC8794Cq0
    public final String toString() {
        return this.f2237a + ": language=" + this.f90b + ", description=" + this.f91c + ", text=" + this.f92d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f2237a);
        parcel.writeString(this.f90b);
        parcel.writeString(this.f92d);
    }

    public C0012AA(Parcel parcel) {
        super("COMM");
        this.f90b = (String) Util.castNonNull(parcel.readString());
        this.f91c = (String) Util.castNonNull(parcel.readString());
        this.f92d = (String) Util.castNonNull(parcel.readString());
    }
}
