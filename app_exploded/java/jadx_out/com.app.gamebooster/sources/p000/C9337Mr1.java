package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* renamed from: Mr1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9337Mr1 implements Parcelable {
    public static final Parcelable.Creator<C9337Mr1> CREATOR = new C13404uZ1(9);

    /* renamed from: a */
    public final String f9695a;

    /* renamed from: b */
    public final String f9696b;

    /* renamed from: c */
    public final IBinder f9697c;

    /* renamed from: d */
    public final Bundle f9698d;

    public /* synthetic */ C9337Mr1(Parcel parcel) {
        String readString = parcel.readString();
        Objects.requireNonNull(readString);
        this.f9695a = readString;
        String readString2 = parcel.readString();
        Objects.requireNonNull(readString2);
        this.f9696b = readString2;
        if (parcel.readByte() != 0) {
            this.f9697c = parcel.readStrongBinder();
        } else {
            this.f9697c = null;
        }
        Bundle readBundle = parcel.readBundle(C9337Mr1.class.getClassLoader());
        this.f9698d = readBundle == null ? Bundle.EMPTY : readBundle;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9695a);
        parcel.writeString(this.f9696b);
        IBinder iBinder = this.f9697c;
        if (iBinder != null) {
            parcel.writeByte((byte) 1);
            parcel.writeStrongBinder(iBinder);
        } else {
            parcel.writeByte((byte) 0);
        }
        parcel.writeBundle(this.f9698d);
    }

    public C9337Mr1(String str, String str2, IBinder iBinder) {
        Objects.requireNonNull(str, "targetPackage cannot be null");
        this.f9695a = str;
        Objects.requireNonNull(str2, "url cannot be null");
        this.f9696b = str2;
        this.f9697c = iBinder;
        this.f9698d = Bundle.EMPTY;
    }
}
