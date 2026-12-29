package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import java.util.Arrays;

/* renamed from: yq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C14104yq0 implements Metadata.Entry {
    public static final Parcelable.Creator<C14104yq0> CREATOR = new C0533I3(23);

    /* renamed from: a */
    public final byte[] f61437a;

    /* renamed from: b */
    public final String f61438b;

    /* renamed from: c */
    public final String f61439c;

    public C14104yq0(byte[] bArr, String str, String str2) {
        this.f61437a = bArr;
        this.f61438b = str;
        this.f61439c = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C14104yq0.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f61437a, ((C14104yq0) obj).f61437a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f61437a);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public final void populateMediaMetadata(MediaMetadata.Builder builder) {
        String str = this.f61438b;
        if (str != null) {
            builder.setTitle(str);
        }
    }

    public final String toString() {
        return AbstractC0804Lz.m4590g(this.f61437a.length, "\"", AbstractC13186t92.m34593k("ICY: title=\"", this.f61438b, "\", url=\"", this.f61439c, "\", rawMetadata.length=\""));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.f61437a);
        parcel.writeString(this.f61438b);
        parcel.writeString(this.f61439c);
    }

    public C14104yq0(Parcel parcel) {
        this.f61437a = (byte[]) Assertions.checkNotNull(parcel.createByteArray());
        this.f61438b = parcel.readString();
        this.f61439c = parcel.readString();
    }
}
