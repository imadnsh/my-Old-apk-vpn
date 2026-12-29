package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;

/* renamed from: pg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7905pg implements Metadata.Entry {
    public static final Parcelable.Creator<C7905pg> CREATOR = new C0533I3(4);

    /* renamed from: a */
    public final int f54972a;

    /* renamed from: b */
    public final String f54973b;

    public C7905pg(int i, String str) {
        this.f54972a = i;
        this.f54973b = str;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ait(controlCode=");
        sb.append(this.f54972a);
        sb.append(",url=");
        return AbstractC0804Lz.m4595l(this.f54973b, ")", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f54973b);
        parcel.writeInt(this.f54972a);
    }
}
