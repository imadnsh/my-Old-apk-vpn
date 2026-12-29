package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: u */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC8208u implements Parcelable {

    /* renamed from: a */
    public final Parcelable f58132a;

    /* renamed from: b */
    public static final C8139t f58131b = new C8139t();
    public static final Parcelable.Creator<AbstractC8208u> CREATOR = new C9379Nl1(1);

    public AbstractC8208u() {
        this.f58132a = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f58132a, i);
    }

    public AbstractC8208u(Parcelable parcelable) {
        if (parcelable != null) {
            this.f58132a = parcelable == f58131b ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbstractC8208u(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.f58132a = readParcelable == null ? f58131b : readParcelable;
    }
}
