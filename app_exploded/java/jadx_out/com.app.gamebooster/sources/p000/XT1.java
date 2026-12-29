package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class XT1 extends AbstractC8208u {
    public static final Parcelable.Creator<XT1> CREATOR = new C9379Nl1(7);

    /* renamed from: c */
    public final int f17694c;

    public XT1(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f17694c = parcel.readInt();
    }

    @Override // p000.AbstractC8208u, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f17694c);
    }

    public XT1(SideSheetBehavior sideSheetBehavior) {
        super(AbsSavedState.EMPTY_STATE);
        this.f17694c = sideSheetBehavior.f27150h;
    }
}
