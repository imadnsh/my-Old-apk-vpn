package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class FO1 extends AbstractC8208u {
    public static final Parcelable.Creator<FO1> CREATOR = new C11767kX1(6);

    /* renamed from: c */
    public boolean f4200c;

    public FO1(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f4200c = ((Boolean) parcel.readValue(null)).booleanValue();
    }

    public final String toString() {
        return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f4200c + "}";
    }

    @Override // p000.AbstractC8208u, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeValue(Boolean.valueOf(this.f4200c));
    }
}
