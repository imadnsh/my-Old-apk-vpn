package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: yW0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14048yW0 extends AbstractC8208u {
    public static final Parcelable.Creator<C14048yW0> CREATOR = new C11767kX1(4);

    /* renamed from: c */
    public boolean f61226c;

    public C14048yW0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            C14048yW0.class.getClassLoader();
        }
        this.f61226c = parcel.readInt() == 1;
    }

    @Override // p000.AbstractC8208u, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f61226c ? 1 : 0);
    }
}
