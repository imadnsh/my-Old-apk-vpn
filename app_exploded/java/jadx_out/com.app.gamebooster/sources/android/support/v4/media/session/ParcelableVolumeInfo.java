package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import p000.DX0;

@SuppressLint({"BanParcelableUsage"})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new DX0(16);

    /* renamed from: a */
    public int f20362a;

    /* renamed from: b */
    public int f20363b;

    /* renamed from: c */
    public int f20364c;

    /* renamed from: d */
    public int f20365d;

    /* renamed from: e */
    public int f20366e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f20362a);
        parcel.writeInt(this.f20364c);
        parcel.writeInt(this.f20365d);
        parcel.writeInt(this.f20366e);
        parcel.writeInt(this.f20363b);
    }
}
