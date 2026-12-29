package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* renamed from: gg0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11138gg0 extends AbstractC8794Cq0 {
    public static final Parcelable.Creator<C11138gg0> CREATOR = new C0533I3(19);

    /* renamed from: b */
    public final String f45744b;

    /* renamed from: c */
    public final String f45745c;

    /* renamed from: d */
    public final String f45746d;

    /* renamed from: e */
    public final byte[] f45747e;

    public C11138gg0(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f45744b = str;
        this.f45745c = str2;
        this.f45746d = str3;
        this.f45747e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C11138gg0.class == obj.getClass()) {
            C11138gg0 c11138gg0 = (C11138gg0) obj;
            if (Util.areEqual(this.f45744b, c11138gg0.f45744b) && Util.areEqual(this.f45745c, c11138gg0.f45745c) && Util.areEqual(this.f45746d, c11138gg0.f45746d) && Arrays.equals(this.f45747e, c11138gg0.f45747e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f45744b;
        int hashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f45745c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f45746d;
        return Arrays.hashCode(this.f45747e) + ((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // p000.AbstractC8794Cq0
    public final String toString() {
        return this.f2237a + ": mimeType=" + this.f45744b + ", filename=" + this.f45745c + ", description=" + this.f45746d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f45744b);
        parcel.writeString(this.f45745c);
        parcel.writeString(this.f45746d);
        parcel.writeByteArray(this.f45747e);
    }

    public C11138gg0(Parcel parcel) {
        super("GEOB");
        this.f45744b = (String) Util.castNonNull(parcel.readString());
        this.f45745c = (String) Util.castNonNull(parcel.readString());
        this.f45746d = (String) Util.castNonNull(parcel.readString());
        this.f45747e = (byte[]) Util.castNonNull(parcel.createByteArray());
    }
}
