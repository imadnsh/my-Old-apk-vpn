package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class Fo2 extends View.BaseSavedState {
    public static final Parcelable.Creator<Fo2> CREATOR = new C11767kX1(8);

    /* renamed from: a */
    public int f4531a;

    /* renamed from: b */
    public int f4532b;

    /* renamed from: c */
    public Parcelable f4533c;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.f4531a);
        parcel.writeInt(this.f4532b);
        parcel.writeParcelable(this.f4533c, i);
    }
}
