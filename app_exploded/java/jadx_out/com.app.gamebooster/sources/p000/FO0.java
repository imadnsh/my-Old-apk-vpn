package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class FO0 implements Parcelable {
    public static final Parcelable.Creator<FO0> CREATOR = new C0533I3(26);

    /* renamed from: a */
    public int f4197a;

    /* renamed from: b */
    public int f4198b;

    /* renamed from: c */
    public boolean f4199c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f4197a);
        parcel.writeInt(this.f4198b);
        parcel.writeInt(this.f4199c ? 1 : 0);
    }
}
