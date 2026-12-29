package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: kX1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11767kX1 implements Parcelable.ClassLoaderCreator {

    /* renamed from: a */
    public final /* synthetic */ int f50939a;

    /* renamed from: a */
    public static C11930lX1 m32003a(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = C11767kX1.class.getClassLoader();
        }
        int readInt = parcel.readInt();
        if (readInt == 0) {
            return new C11930lX1();
        }
        C8897En1 mo1613f = C12091mW1.f52503b.mo1613f();
        for (int i = 0; i < readInt; i++) {
            mo1613f.add(parcel.readValue(classLoader));
        }
        return new C11930lX1(mo1613f.m1986d());
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f50939a) {
            case 0:
                return m32003a(parcel, null);
            case 1:
                return new C0847Me(parcel, null);
            case 2:
                return new C7706mw(parcel, null);
            case 3:
                return new C6765iX(parcel, null);
            case 4:
                return new C14048yW0(parcel, null);
            case 5:
                return new C9487Pl1(parcel, null);
            case 6:
                return new FO1(parcel, null);
            case 7:
                return new N82(parcel, null);
            default:
                Fo2 fo2 = new Fo2(parcel, null);
                fo2.f4531a = parcel.readInt();
                fo2.f4532b = parcel.readInt();
                fo2.f4533c = parcel.readParcelable(null);
                return fo2;
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f50939a) {
            case 0:
                return new C11930lX1[i];
            case 1:
                return new C0847Me[i];
            case 2:
                return new C7706mw[i];
            case 3:
                return new C6765iX[i];
            case 4:
                return new C14048yW0[i];
            case 5:
                return new C9487Pl1[i];
            case 6:
                return new FO1[i];
            case 7:
                return new N82[i];
            default:
                return new Fo2[i];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f50939a) {
            case 0:
                return m32003a(parcel, classLoader);
            case 1:
                return new C0847Me(parcel, classLoader);
            case 2:
                return new C7706mw(parcel, classLoader);
            case 3:
                return new C6765iX(parcel, classLoader);
            case 4:
                return new C14048yW0(parcel, classLoader);
            case 5:
                return new C9487Pl1(parcel, classLoader);
            case 6:
                return new FO1(parcel, classLoader);
            case 7:
                return new N82(parcel, classLoader);
            default:
                Fo2 fo2 = new Fo2(parcel, classLoader);
                fo2.f4531a = parcel.readInt();
                fo2.f4532b = parcel.readInt();
                fo2.f4533c = parcel.readParcelable(classLoader);
                return fo2;
        }
    }
}
