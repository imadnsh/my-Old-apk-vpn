package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* renamed from: Ge */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0441Ge extends AbstractC8794Cq0 {
    public static final Parcelable.Creator<C0441Ge> CREATOR = new C0533I3(2);

    /* renamed from: b */
    public final String f5156b;

    /* renamed from: c */
    public final String f5157c;

    /* renamed from: d */
    public final int f5158d;

    /* renamed from: e */
    public final byte[] f5159e;

    public C0441Ge(String str, String str2, int i, byte[] bArr) {
        super("APIC");
        this.f5156b = str;
        this.f5157c = str2;
        this.f5158d = i;
        this.f5159e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0441Ge.class == obj.getClass()) {
            C0441Ge c0441Ge = (C0441Ge) obj;
            if (this.f5158d == c0441Ge.f5158d && Util.areEqual(this.f5156b, c0441Ge.f5156b) && Util.areEqual(this.f5157c, c0441Ge.f5157c) && Arrays.equals(this.f5159e, c0441Ge.f5159e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f5158d) * 31;
        String str = this.f5156b;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f5157c;
        return Arrays.hashCode(this.f5159e) + ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public final void populateMediaMetadata(MediaMetadata.Builder builder) {
        builder.maybeSetArtworkData(this.f5159e, this.f5158d);
    }

    @Override // p000.AbstractC8794Cq0
    public final String toString() {
        return this.f2237a + ": mimeType=" + this.f5156b + ", description=" + this.f5157c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f5156b);
        parcel.writeString(this.f5157c);
        parcel.writeInt(this.f5158d);
        parcel.writeByteArray(this.f5159e);
    }

    public C0441Ge(Parcel parcel) {
        super("APIC");
        this.f5156b = (String) Util.castNonNull(parcel.readString());
        this.f5157c = parcel.readString();
        this.f5158d = parcel.readInt();
        this.f5159e = (byte[]) Util.castNonNull(parcel.createByteArray());
    }
}
