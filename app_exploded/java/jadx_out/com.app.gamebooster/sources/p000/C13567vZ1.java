package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: vZ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13567vZ1 implements Parcelable {
    public static final Parcelable.Creator<C13567vZ1> CREATOR = new C13404uZ1(0);

    /* renamed from: a */
    public int f59141a;

    /* renamed from: b */
    public int f59142b;

    /* renamed from: c */
    public int f59143c;

    /* renamed from: d */
    public int[] f59144d;

    /* renamed from: e */
    public int f59145e;

    /* renamed from: f */
    public int[] f59146f;

    /* renamed from: g */
    public ArrayList f59147g;

    /* renamed from: h */
    public boolean f59148h;

    /* renamed from: i */
    public boolean f59149i;

    /* renamed from: j */
    public boolean f59150j;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f59141a);
        parcel.writeInt(this.f59142b);
        parcel.writeInt(this.f59143c);
        if (this.f59143c > 0) {
            parcel.writeIntArray(this.f59144d);
        }
        parcel.writeInt(this.f59145e);
        if (this.f59145e > 0) {
            parcel.writeIntArray(this.f59146f);
        }
        parcel.writeInt(this.f59148h ? 1 : 0);
        parcel.writeInt(this.f59149i ? 1 : 0);
        parcel.writeInt(this.f59150j ? 1 : 0);
        parcel.writeList(this.f59147g);
    }
}
