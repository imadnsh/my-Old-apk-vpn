package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.media3.common.Metadata;
import com.ironsource.C5126m4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: Nk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9376Nk0 implements Metadata.Entry {
    public static final Parcelable.Creator<C9376Nk0> CREATOR = new C0533I3(20);

    /* renamed from: a */
    public final String f10415a;

    /* renamed from: b */
    public final String f10416b;

    /* renamed from: c */
    public final List f10417c;

    public C9376Nk0(String str, String str2, List list) {
        this.f10415a = str;
        this.f10416b = str2;
        this.f10417c = Collections.unmodifiableList(new ArrayList(list));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9376Nk0.class == obj.getClass()) {
            C9376Nk0 c9376Nk0 = (C9376Nk0) obj;
            if (TextUtils.equals(this.f10415a, c9376Nk0.f10415a) && TextUtils.equals(this.f10416b, c9376Nk0.f10416b) && this.f10417c.equals(c9376Nk0.f10417c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f10415a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f10416b;
        return this.f10417c.hashCode() + ((hashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("HlsTrackMetadataEntry");
        String str2 = this.f10415a;
        if (str2 != null) {
            str = AbstractC0804Lz.m4595l(this.f10416b, C5126m4.j.f36039e, AbstractC0804Lz.m4597n(" [", str2, ", "));
        } else {
            str = "";
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10415a);
        parcel.writeString(this.f10416b);
        List list = this.f10417c;
        int size = list.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            parcel.writeParcelable((Parcelable) list.get(i2), 0);
        }
    }

    public C9376Nk0(Parcel parcel) {
        this.f10415a = parcel.readString();
        this.f10416b = parcel.readString();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i = 0; i < readInt; i++) {
            arrayList.add((C9322Mk0) parcel.readParcelable(C9322Mk0.class.getClassLoader()));
        }
        this.f10417c = Collections.unmodifiableList(arrayList);
    }
}
