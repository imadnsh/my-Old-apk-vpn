package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.recyclerview.widget.AbstractC1900l;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class HE1 extends AbstractC8208u {
    public static final Parcelable.Creator<HE1> CREATOR = new C9379Nl1(6);

    /* renamed from: c */
    public Parcelable f5586c;

    public HE1(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f5586c = parcel.readParcelable(classLoader == null ? AbstractC1900l.class.getClassLoader() : classLoader);
    }

    @Override // p000.AbstractC8208u, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.f5586c, 0);
    }
}
