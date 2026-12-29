package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Util;
import com.adapty.p007ui.internal.text.ProductTags;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class Rp2 implements Metadata.Entry {
    public static final Parcelable.Creator<Rp2> CREATOR = new C13404uZ1(6);

    /* renamed from: a */
    public final String f13381a;

    /* renamed from: b */
    public final String f13382b;

    public Rp2(String str, String str2) {
        this.f13381a = AbstractC13019s81.m34113o0(str);
        this.f13382b = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Rp2 rp2 = (Rp2) obj;
            if (this.f13381a.equals(rp2.f13381a) && this.f13382b.equals(rp2.f13382b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f13382b.hashCode() + AbstractC13186t92.m34585c(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31, this.f13381a);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.media3.common.Metadata.Entry
    public final void populateMediaMetadata(MediaMetadata.Builder builder) {
        String str = this.f13381a;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case 62359119:
                if (str.equals("ALBUM")) {
                    c = 0;
                    break;
                }
                break;
            case 79833656:
                if (str.equals(ProductTags.title)) {
                    c = 1;
                    break;
                }
                break;
            case 428414940:
                if (str.equals(ProductTags.description)) {
                    c = 2;
                    break;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    c = 3;
                    break;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    c = 4;
                    break;
                }
                break;
        }
        String str2 = this.f13382b;
        switch (c) {
            case 0:
                builder.setAlbumTitle(str2);
                break;
            case 1:
                builder.setTitle(str2);
                break;
            case 2:
                builder.setDescription(str2);
                break;
            case 3:
                builder.setAlbumArtist(str2);
                break;
            case 4:
                builder.setArtist(str2);
                break;
        }
    }

    public final String toString() {
        return "VC: " + this.f13381a + "=" + this.f13382b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f13381a);
        parcel.writeString(this.f13382b);
    }

    public Rp2(Parcel parcel) {
        this.f13381a = (String) Util.castNonNull(parcel.readString());
        this.f13382b = (String) Util.castNonNull(parcel.readString());
    }
}
