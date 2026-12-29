package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* renamed from: Ln1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9275Ln1 implements Metadata.Entry {
    public static final Parcelable.Creator<C9275Ln1> CREATOR = new DX0(17);

    /* renamed from: a */
    public final int f8945a;

    /* renamed from: b */
    public final String f8946b;

    /* renamed from: c */
    public final String f8947c;

    /* renamed from: d */
    public final int f8948d;

    /* renamed from: e */
    public final int f8949e;

    /* renamed from: f */
    public final int f8950f;

    /* renamed from: g */
    public final int f8951g;

    /* renamed from: h */
    public final byte[] f8952h;

    public C9275Ln1(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.f8945a = i;
        this.f8946b = str;
        this.f8947c = str2;
        this.f8948d = i2;
        this.f8949e = i3;
        this.f8950f = i4;
        this.f8951g = i5;
        this.f8952h = bArr;
    }

    /* renamed from: a */
    public static C9275Ln1 m4515a(ParsableByteArray parsableByteArray) {
        int readInt = parsableByteArray.readInt();
        String normalizeMimeType = MimeTypes.normalizeMimeType(parsableByteArray.readString(parsableByteArray.readInt(), AbstractC6661gw.f45930a));
        String readString = parsableByteArray.readString(parsableByteArray.readInt());
        int readInt2 = parsableByteArray.readInt();
        int readInt3 = parsableByteArray.readInt();
        int readInt4 = parsableByteArray.readInt();
        int readInt5 = parsableByteArray.readInt();
        int readInt6 = parsableByteArray.readInt();
        byte[] bArr = new byte[readInt6];
        parsableByteArray.readBytes(bArr, 0, readInt6);
        return new C9275Ln1(readInt, normalizeMimeType, readString, readInt2, readInt3, readInt4, readInt5, bArr);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9275Ln1.class == obj.getClass()) {
            C9275Ln1 c9275Ln1 = (C9275Ln1) obj;
            if (this.f8945a == c9275Ln1.f8945a && this.f8946b.equals(c9275Ln1.f8946b) && this.f8947c.equals(c9275Ln1.f8947c) && this.f8948d == c9275Ln1.f8948d && this.f8949e == c9275Ln1.f8949e && this.f8950f == c9275Ln1.f8950f && this.f8951g == c9275Ln1.f8951g && Arrays.equals(this.f8952h, c9275Ln1.f8952h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f8952h) + ((((((((AbstractC13186t92.m34585c(AbstractC13186t92.m34585c((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f8945a) * 31, 31, this.f8946b), 31, this.f8947c) + this.f8948d) * 31) + this.f8949e) * 31) + this.f8950f) * 31) + this.f8951g) * 31);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public final void populateMediaMetadata(MediaMetadata.Builder builder) {
        builder.maybeSetArtworkData(this.f8952h, this.f8945a);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.f8946b + ", description=" + this.f8947c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f8945a);
        parcel.writeString(this.f8946b);
        parcel.writeString(this.f8947c);
        parcel.writeInt(this.f8948d);
        parcel.writeInt(this.f8949e);
        parcel.writeInt(this.f8950f);
        parcel.writeInt(this.f8951g);
        parcel.writeByteArray(this.f8952h);
    }

    public C9275Ln1(Parcel parcel) {
        this.f8945a = parcel.readInt();
        this.f8946b = (String) Util.castNonNull(parcel.readString());
        this.f8947c = (String) Util.castNonNull(parcel.readString());
        this.f8948d = parcel.readInt();
        this.f8949e = parcel.readInt();
        this.f8950f = parcel.readInt();
        this.f8951g = parcel.readInt();
        this.f8952h = (byte[]) Util.castNonNull(parcel.createByteArray());
    }
}
