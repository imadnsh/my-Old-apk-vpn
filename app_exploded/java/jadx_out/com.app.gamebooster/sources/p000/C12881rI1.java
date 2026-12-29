package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: rI1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C12881rI1 implements Parcelable {
    public static final Parcelable.Creator<C12881rI1> CREATOR = new DX0(22);

    /* renamed from: a */
    public InterfaceC9870Wo0 f56049a;

    /* renamed from: a */
    public void mo9368a(int i, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        synchronized (this) {
            try {
                if (this.f56049a == null) {
                    this.f56049a = new BinderC12718qI1(this);
                }
                parcel.writeStrongBinder(this.f56049a.asBinder());
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
