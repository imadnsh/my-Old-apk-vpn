package androidx.versionedparcelable;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import p000.DX0;
import p000.Em2;
import p000.Fm2;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new DX0(12);

    /* renamed from: a */
    public final Fm2 f21494a;

    public ParcelImpl(Parcel parcel) {
        this.f21494a = new Em2(parcel).m1603h();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new Em2(parcel).m1607l(this.f21494a);
    }
}
