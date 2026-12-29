package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: mw */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7706mw extends AbstractC8208u {
    public static final Parcelable.Creator<C7706mw> CREATOR = new C11767kX1(2);

    /* renamed from: c */
    public boolean f52825c;

    public C7706mw(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f52825c = parcel.readInt() == 1;
    }

    @Override // p000.AbstractC8208u, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f52825c ? 1 : 0);
    }
}
