package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: xq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13942xq0 implements Metadata.Entry {
    public static final Parcelable.Creator<C13942xq0> CREATOR = new C0533I3(22);

    /* renamed from: a */
    public final int f60661a;

    /* renamed from: b */
    public final String f60662b;

    /* renamed from: c */
    public final String f60663c;

    /* renamed from: d */
    public final String f60664d;

    /* renamed from: e */
    public final boolean f60665e;

    /* renamed from: f */
    public final int f60666f;

    public C13942xq0(int i, String str, String str2, String str3, boolean z, int i2) {
        Assertions.checkArgument(i2 == -1 || i2 > 0);
        this.f60661a = i;
        this.f60662b = str;
        this.f60663c = str2;
        this.f60664d = str3;
        this.f60665e = z;
        this.f60666f = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0054  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p000.C13942xq0 m35875a(java.util.Map r14) {
        /*
            Method dump skipped, instructions count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C13942xq0.m35875a(java.util.Map):xq0");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C13942xq0.class == obj.getClass()) {
            C13942xq0 c13942xq0 = (C13942xq0) obj;
            if (this.f60661a == c13942xq0.f60661a && Util.areEqual(this.f60662b, c13942xq0.f60662b) && Util.areEqual(this.f60663c, c13942xq0.f60663c) && Util.areEqual(this.f60664d, c13942xq0.f60664d) && this.f60665e == c13942xq0.f60665e && this.f60666f == c13942xq0.f60666f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f60661a) * 31;
        String str = this.f60662b;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f60663c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f60664d;
        return ((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f60665e ? 1 : 0)) * 31) + this.f60666f;
    }

    @Override // androidx.media3.common.Metadata.Entry
    public final void populateMediaMetadata(MediaMetadata.Builder builder) {
        String str = this.f60663c;
        if (str != null) {
            builder.setStation(str);
        }
        String str2 = this.f60662b;
        if (str2 != null) {
            builder.setGenre(str2);
        }
    }

    public final String toString() {
        return "IcyHeaders: name=\"" + this.f60663c + "\", genre=\"" + this.f60662b + "\", bitrate=" + this.f60661a + ", metadataInterval=" + this.f60666f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f60661a);
        parcel.writeString(this.f60662b);
        parcel.writeString(this.f60663c);
        parcel.writeString(this.f60664d);
        Util.writeBoolean(parcel, this.f60665e);
        parcel.writeInt(this.f60666f);
    }

    public C13942xq0(Parcel parcel) {
        this.f60661a = parcel.readInt();
        this.f60662b = parcel.readString();
        this.f60663c = parcel.readString();
        this.f60664d = parcel.readString();
        this.f60665e = Util.readBoolean(parcel);
        this.f60666f = parcel.readInt();
    }
}
