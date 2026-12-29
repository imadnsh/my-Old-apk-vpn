package p000;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: D4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0204D4 implements Parcelable {
    public static final Parcelable.Creator<C0204D4> CREATOR = new C0533I3(1);

    /* renamed from: a */
    public final int f2411a;

    /* renamed from: b */
    public final Intent f2412b;

    public C0204D4(int i, Intent intent) {
        this.f2411a = i;
        this.f2412b = intent;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityResult{resultCode=");
        int i = this.f2411a;
        sb.append(i != -1 ? i != 0 ? String.valueOf(i) : "RESULT_CANCELED" : "RESULT_OK");
        sb.append(", data=");
        sb.append(this.f2412b);
        sb.append('}');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        AbstractC10379bz0.m10865q(parcel, "dest");
        parcel.writeInt(this.f2411a);
        Intent intent = this.f2412b;
        parcel.writeInt(intent == null ? 0 : 1);
        if (intent != null) {
            intent.writeToParcel(parcel, i);
        }
    }
}
