package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class II1 implements Parcelable {
    public static final Parcelable.Creator<II1> CREATOR = new C13404uZ1(8);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        C11559jB2 c11559jB2 = (C11559jB2) this;
        parcel.writeParcelable(c11559jB2.f49862a, 0);
        parcel.writeInt(c11559jB2.f49863b ? 1 : 0);
    }
}
