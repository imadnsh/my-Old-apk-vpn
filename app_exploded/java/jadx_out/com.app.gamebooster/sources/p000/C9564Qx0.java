package p000;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: Qx0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9564Qx0 implements Parcelable {
    public static final Parcelable.Creator<C9564Qx0> CREATOR = new C0533I3(24);

    /* renamed from: a */
    public final IntentSender f12804a;

    /* renamed from: b */
    public final Intent f12805b;

    /* renamed from: c */
    public final int f12806c;

    /* renamed from: d */
    public final int f12807d;

    public C9564Qx0(IntentSender intentSender, Intent intent, int i, int i2) {
        AbstractC10379bz0.m10865q(intentSender, "intentSender");
        this.f12804a = intentSender;
        this.f12805b = intent;
        this.f12806c = i;
        this.f12807d = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractC10379bz0.m10865q(parcel, "dest");
        parcel.writeParcelable(this.f12804a, i);
        parcel.writeParcelable(this.f12805b, i);
        parcel.writeInt(this.f12806c);
        parcel.writeInt(this.f12807d);
    }
}
