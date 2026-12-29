package p000;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.C1809b;
import java.util.ArrayList;

/* renamed from: ul */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8257ul implements Parcelable {
    public static final Parcelable.Creator<C8257ul> CREATOR = new C0533I3(6);

    /* renamed from: a */
    public final ArrayList f58631a;

    /* renamed from: b */
    public final ArrayList f58632b;

    public C8257ul(Parcel parcel) {
        this.f58631a = parcel.createStringArrayList();
        this.f58632b = parcel.createTypedArrayList(C1809b.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.f58631a);
        parcel.writeTypedList(this.f58632b);
    }
}
