package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: n71, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12198n71 extends AbstractC8208u {
    public static final Parcelable.Creator<C12198n71> CREATOR = new C9379Nl1(5);

    /* renamed from: c */
    public Bundle f52952c;

    public C12198n71(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f52952c = parcel.readBundle(classLoader == null ? C12198n71.class.getClassLoader() : classLoader);
    }

    @Override // p000.AbstractC8208u, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeBundle(this.f52952c);
    }
}
