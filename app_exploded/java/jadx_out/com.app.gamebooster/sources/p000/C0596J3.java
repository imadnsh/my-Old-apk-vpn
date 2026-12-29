package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: J3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0596J3 implements Parcelable {
    public static final Parcelable.Creator<C0596J3> CREATOR = new C0533I3(0);

    /* renamed from: a */
    public int f6818a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f6818a);
    }
}
