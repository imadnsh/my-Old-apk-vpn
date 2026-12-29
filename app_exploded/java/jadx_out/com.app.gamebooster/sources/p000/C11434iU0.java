package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* renamed from: iU0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11434iU0 extends View.BaseSavedState {
    public static final Parcelable.Creator<C11434iU0> CREATOR = new C0533I3(27);

    /* renamed from: a */
    public String f47134a;

    /* renamed from: b */
    public int f47135b;

    /* renamed from: c */
    public float f47136c;

    /* renamed from: d */
    public boolean f47137d;

    /* renamed from: e */
    public String f47138e;

    /* renamed from: f */
    public int f47139f;

    /* renamed from: g */
    public int f47140g;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f47134a);
        parcel.writeFloat(this.f47136c);
        parcel.writeInt(this.f47137d ? 1 : 0);
        parcel.writeString(this.f47138e);
        parcel.writeInt(this.f47139f);
        parcel.writeInt(this.f47140g);
    }
}
