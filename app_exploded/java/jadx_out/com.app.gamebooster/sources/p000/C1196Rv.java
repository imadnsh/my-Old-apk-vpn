package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* renamed from: Rv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1196Rv extends AbstractC8794Cq0 {
    public static final Parcelable.Creator<C1196Rv> CREATOR = new C0533I3(10);

    /* renamed from: b */
    public final String f13462b;

    /* renamed from: c */
    public final int f13463c;

    /* renamed from: d */
    public final int f13464d;

    /* renamed from: e */
    public final long f13465e;

    /* renamed from: f */
    public final long f13466f;

    /* renamed from: g */
    public final AbstractC8794Cq0[] f13467g;

    public C1196Rv(String str, int i, int i2, long j, long j2, AbstractC8794Cq0[] abstractC8794Cq0Arr) {
        super("CHAP");
        this.f13462b = str;
        this.f13463c = i;
        this.f13464d = i2;
        this.f13465e = j;
        this.f13466f = j2;
        this.f13467g = abstractC8794Cq0Arr;
    }

    @Override // p000.AbstractC8794Cq0, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C1196Rv.class == obj.getClass()) {
            C1196Rv c1196Rv = (C1196Rv) obj;
            if (this.f13463c == c1196Rv.f13463c && this.f13464d == c1196Rv.f13464d && this.f13465e == c1196Rv.f13465e && this.f13466f == c1196Rv.f13466f && Util.areEqual(this.f13462b, c1196Rv.f13462b) && Arrays.equals(this.f13467g, c1196Rv.f13467g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f13463c) * 31) + this.f13464d) * 31) + ((int) this.f13465e)) * 31) + ((int) this.f13466f)) * 31;
        String str = this.f13462b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f13462b);
        parcel.writeInt(this.f13463c);
        parcel.writeInt(this.f13464d);
        parcel.writeLong(this.f13465e);
        parcel.writeLong(this.f13466f);
        AbstractC8794Cq0[] abstractC8794Cq0Arr = this.f13467g;
        parcel.writeInt(abstractC8794Cq0Arr.length);
        for (AbstractC8794Cq0 abstractC8794Cq0 : abstractC8794Cq0Arr) {
            parcel.writeParcelable(abstractC8794Cq0, 0);
        }
    }

    public C1196Rv(Parcel parcel) {
        super("CHAP");
        this.f13462b = (String) Util.castNonNull(parcel.readString());
        this.f13463c = parcel.readInt();
        this.f13464d = parcel.readInt();
        this.f13465e = parcel.readLong();
        this.f13466f = parcel.readLong();
        int readInt = parcel.readInt();
        this.f13467g = new AbstractC8794Cq0[readInt];
        for (int i = 0; i < readInt; i++) {
            this.f13467g[i] = (AbstractC8794Cq0) parcel.readParcelable(AbstractC8794Cq0.class.getClassLoader());
        }
    }
}
