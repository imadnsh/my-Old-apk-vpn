package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* renamed from: Sv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1259Sv extends AbstractC8794Cq0 {
    public static final Parcelable.Creator<C1259Sv> CREATOR = new C0533I3(11);

    /* renamed from: b */
    public final String f14229b;

    /* renamed from: c */
    public final boolean f14230c;

    /* renamed from: d */
    public final boolean f14231d;

    /* renamed from: e */
    public final String[] f14232e;

    /* renamed from: f */
    public final AbstractC8794Cq0[] f14233f;

    public C1259Sv(String str, boolean z, boolean z2, String[] strArr, AbstractC8794Cq0[] abstractC8794Cq0Arr) {
        super("CTOC");
        this.f14229b = str;
        this.f14230c = z;
        this.f14231d = z2;
        this.f14232e = strArr;
        this.f14233f = abstractC8794Cq0Arr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1259Sv.class == obj.getClass()) {
            C1259Sv c1259Sv = (C1259Sv) obj;
            if (this.f14230c == c1259Sv.f14230c && this.f14231d == c1259Sv.f14231d && Util.areEqual(this.f14229b, c1259Sv.f14229b) && Arrays.equals(this.f14232e, c1259Sv.f14232e) && Arrays.equals(this.f14233f, c1259Sv.f14233f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (this.f14230c ? 1 : 0)) * 31) + (this.f14231d ? 1 : 0)) * 31;
        String str = this.f14229b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f14229b);
        parcel.writeByte(this.f14230c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f14231d ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f14232e);
        AbstractC8794Cq0[] abstractC8794Cq0Arr = this.f14233f;
        parcel.writeInt(abstractC8794Cq0Arr.length);
        for (AbstractC8794Cq0 abstractC8794Cq0 : abstractC8794Cq0Arr) {
            parcel.writeParcelable(abstractC8794Cq0, 0);
        }
    }

    public C1259Sv(Parcel parcel) {
        super("CTOC");
        this.f14229b = (String) Util.castNonNull(parcel.readString());
        this.f14230c = parcel.readByte() != 0;
        this.f14231d = parcel.readByte() != 0;
        this.f14232e = (String[]) Util.castNonNull(parcel.createStringArray());
        int readInt = parcel.readInt();
        this.f14233f = new AbstractC8794Cq0[readInt];
        for (int i = 0; i < readInt; i++) {
            this.f14233f[i] = (AbstractC8794Cq0) parcel.readParcelable(AbstractC8794Cq0.class.getClassLoader());
        }
    }
}
