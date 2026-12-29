package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: rc2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12924rc2 extends AbstractC8208u {
    public static final Parcelable.Creator<C12924rc2> CREATOR = new C9379Nl1(8);

    /* renamed from: c */
    public int f56254c;

    /* renamed from: d */
    public boolean f56255d;

    public C12924rc2(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f56254c = parcel.readInt();
        this.f56255d = parcel.readInt() != 0;
    }

    @Override // p000.AbstractC8208u, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f56254c);
        parcel.writeInt(this.f56255d ? 1 : 0);
    }
}
