package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: i71, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11383i71 implements Parcelable {
    public static final Parcelable.Creator<C11383i71> CREATOR = new DX0(10);

    /* renamed from: a */
    public int f46922a;

    /* renamed from: b */
    public C9487Pl1 f46923b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f46922a);
        parcel.writeParcelable(this.f46923b, 0);
    }
}
