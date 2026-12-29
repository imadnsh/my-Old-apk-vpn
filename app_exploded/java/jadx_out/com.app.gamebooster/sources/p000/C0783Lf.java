package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* renamed from: Lf */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0783Lf extends View.BaseSavedState {
    public static final Parcelable.Creator<C0783Lf> CREATOR = new C0533I3(3);

    /* renamed from: a */
    public boolean f8803a;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.f8803a ? (byte) 1 : (byte) 0);
    }
}
