package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: RO */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1161RO implements Parcelable {
    public static final Parcelable.Creator<C1161RO> CREATOR = new C0533I3(14);

    /* renamed from: a */
    public final int f13078a;

    public C1161RO(int i) {
        this.f13078a = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1161RO) && this.f13078a == ((C1161RO) obj).f13078a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f13078a);
    }

    public final String toString() {
        return AbstractC8323vk.m35204o(new StringBuilder("DefaultLazyKey(index="), this.f13078a, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f13078a);
    }
}
