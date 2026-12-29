package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Ek2 extends AbstractC8794Cq0 {
    public static final Parcelable.Creator<Ek2> CREATOR = new C13404uZ1(4);

    /* renamed from: b */
    public final String f3679b;

    /* renamed from: c */
    public final String f3680c;

    public Ek2(String str, String str2, String str3) {
        super(str);
        this.f3679b = str2;
        this.f3680c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Ek2.class == obj.getClass()) {
            Ek2 ek2 = (Ek2) obj;
            if (this.f2237a.equals(ek2.f2237a) && Util.areEqual(this.f3679b, ek2.f3679b) && Util.areEqual(this.f3680c, ek2.f3680c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int m34585c = AbstractC13186t92.m34585c(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31, this.f2237a);
        String str = this.f3679b;
        int hashCode = (m34585c + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f3680c;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p000.AbstractC8794Cq0
    public final String toString() {
        return this.f2237a + ": url=" + this.f3680c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f2237a);
        parcel.writeString(this.f3679b);
        parcel.writeString(this.f3680c);
    }

    public Ek2(Parcel parcel) {
        super((String) Util.castNonNull(parcel.readString()));
        this.f3679b = parcel.readString();
        this.f3680c = (String) Util.castNonNull(parcel.readString());
    }
}
