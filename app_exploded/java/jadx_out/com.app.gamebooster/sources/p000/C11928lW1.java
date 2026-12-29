package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import java.util.ArrayList;

/* renamed from: lW1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11928lW1 implements Metadata.Entry {
    public static final Parcelable.Creator<C11928lW1> CREATOR = new DX0(23);

    /* renamed from: a */
    public final ArrayList f51622a;

    public C11928lW1(ArrayList arrayList) {
        this.f51622a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j = ((C11765kW1) arrayList.get(0)).f50894b;
            int i = 1;
            while (true) {
                if (i >= arrayList.size()) {
                    break;
                }
                if (((C11765kW1) arrayList.get(i)).f50893a < j) {
                    z = true;
                    break;
                } else {
                    j = ((C11765kW1) arrayList.get(i)).f50894b;
                    i++;
                }
            }
        }
        Assertions.checkArgument(!z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C11928lW1.class != obj.getClass()) {
            return false;
        }
        return this.f51622a.equals(((C11928lW1) obj).f51622a);
    }

    public final int hashCode() {
        return this.f51622a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.f51622a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.f51622a);
    }
}
