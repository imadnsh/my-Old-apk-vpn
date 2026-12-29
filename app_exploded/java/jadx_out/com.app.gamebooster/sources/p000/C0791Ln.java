package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* renamed from: Ln */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0791Ln extends AbstractC8794Cq0 {
    public static final Parcelable.Creator<C0791Ln> CREATOR = new C0533I3(8);

    /* renamed from: b */
    public final byte[] f8944b;

    public C0791Ln(String str, byte[] bArr) {
        super(str);
        this.f8944b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0791Ln.class == obj.getClass()) {
            C0791Ln c0791Ln = (C0791Ln) obj;
            if (this.f2237a.equals(c0791Ln.f2237a) && Arrays.equals(this.f8944b, c0791Ln.f8944b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f8944b) + AbstractC13186t92.m34585c(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31, this.f2237a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f2237a);
        parcel.writeByteArray(this.f8944b);
    }

    public C0791Ln(Parcel parcel) {
        super((String) Util.castNonNull(parcel.readString()));
        this.f8944b = (byte[]) Util.castNonNull(parcel.createByteArray());
    }
}
