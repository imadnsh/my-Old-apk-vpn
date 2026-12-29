package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* renamed from: y20, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13978y20 implements Metadata.Entry {

    /* renamed from: a */
    public final String f60878a;

    /* renamed from: b */
    public final String f60879b;

    /* renamed from: c */
    public final long f60880c;

    /* renamed from: d */
    public final long f60881d;

    /* renamed from: e */
    public final byte[] f60882e;

    /* renamed from: f */
    public int f60883f;

    /* renamed from: g */
    public static final Format f60876g = new Format.Builder().setSampleMimeType(MimeTypes.APPLICATION_ID3).build();

    /* renamed from: h */
    public static final Format f60877h = new Format.Builder().setSampleMimeType(MimeTypes.APPLICATION_SCTE35).build();
    public static final Parcelable.Creator<C13978y20> CREATOR = new C0533I3(15);

    public C13978y20(String str, String str2, long j, long j2, byte[] bArr) {
        this.f60878a = str;
        this.f60879b = str2;
        this.f60880c = j;
        this.f60881d = j2;
        this.f60882e = bArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C13978y20.class == obj.getClass()) {
            C13978y20 c13978y20 = (C13978y20) obj;
            if (this.f60880c == c13978y20.f60880c && this.f60881d == c13978y20.f60881d && Util.areEqual(this.f60878a, c13978y20.f60878a) && Util.areEqual(this.f60879b, c13978y20.f60879b) && Arrays.equals(this.f60882e, c13978y20.f60882e)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.common.Metadata.Entry
    public final byte[] getWrappedMetadataBytes() {
        if (getWrappedMetadataFormat() != null) {
            return this.f60882e;
        }
        return null;
    }

    @Override // androidx.media3.common.Metadata.Entry
    public final Format getWrappedMetadataFormat() {
        String str = this.f60878a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f60877h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f60876g;
            default:
                return null;
        }
    }

    public final int hashCode() {
        if (this.f60883f == 0) {
            String str = this.f60878a;
            int hashCode = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f60879b;
            int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j = this.f60880c;
            int i = (hashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.f60881d;
            this.f60883f = Arrays.hashCode(this.f60882e) + ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31);
        }
        return this.f60883f;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.f60878a + ", id=" + this.f60881d + ", durationMs=" + this.f60880c + ", value=" + this.f60879b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f60878a);
        parcel.writeString(this.f60879b);
        parcel.writeLong(this.f60880c);
        parcel.writeLong(this.f60881d);
        parcel.writeByteArray(this.f60882e);
    }

    public C13978y20(Parcel parcel) {
        this.f60878a = (String) Util.castNonNull(parcel.readString());
        this.f60879b = (String) Util.castNonNull(parcel.readString());
        this.f60880c = parcel.readLong();
        this.f60881d = parcel.readLong();
        this.f60882e = (byte[]) Util.castNonNull(parcel.createByteArray());
    }
}
