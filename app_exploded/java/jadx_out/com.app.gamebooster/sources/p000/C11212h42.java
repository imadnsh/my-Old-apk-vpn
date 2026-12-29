package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* renamed from: h42, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C11212h42 extends View.BaseSavedState {
    public static final Parcelable.Creator<C11212h42> CREATOR = new C13404uZ1(1);

    /* renamed from: a */
    public final boolean f46035a;

    public C11212h42(Parcelable parcelable, boolean z) {
        super(parcelable);
        this.f46035a = z;
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.f46035a ? (byte) 1 : (byte) 0);
    }

    public C11212h42(Parcel parcel) {
        super(parcel);
        this.f46035a = parcel.readByte() != 0;
    }
}
