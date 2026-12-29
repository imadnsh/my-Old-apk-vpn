package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: Nl1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C9379Nl1 implements Parcelable.ClassLoaderCreator {

    /* renamed from: a */
    public final /* synthetic */ int f10421a;

    public /* synthetic */ C9379Nl1(int i) {
        this.f10421a = i;
    }

    /* renamed from: a */
    public static C9433Ol1 m5028a(Parcel parcel, ClassLoader classLoader) {
        InterfaceC10299bX1 interfaceC10299bX1;
        if (classLoader == null) {
            classLoader = C9379Nl1.class.getClassLoader();
        }
        Object readValue = parcel.readValue(classLoader);
        int readInt = parcel.readInt();
        if (readInt == 0) {
            interfaceC10299bX1 = Y81.f18282g;
        } else if (readInt == 1) {
            interfaceC10299bX1 = U81.f15242l;
        } else {
            if (readInt != 2) {
                throw new IllegalStateException(GD0.m2526h(readInt, "Unsupported MutableState policy ", " was restored"));
            }
            interfaceC10299bX1 = C6505eZ.f44224h;
        }
        return new C9433Ol1(readValue, interfaceC10299bX1);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f10421a) {
            case 0:
                return m5028a(parcel, classLoader);
            case 1:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbstractC8208u.f58131b;
                }
                throw new IllegalStateException("superState must be null");
            case 2:
                return new C1190Rp(parcel, classLoader);
            case 3:
                return new C1152RF(parcel, classLoader);
            case 4:
                return new C9954Yc0(parcel, classLoader);
            case 5:
                return new C12198n71(parcel, classLoader);
            case 6:
                return new HE1(parcel, classLoader);
            case 7:
                return new XT1(parcel, classLoader);
            default:
                return new C12924rc2(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f10421a) {
            case 0:
                return new C9433Ol1[i];
            case 1:
                return new AbstractC8208u[i];
            case 2:
                return new C1190Rp[i];
            case 3:
                return new C1152RF[i];
            case 4:
                return new C9954Yc0[i];
            case 5:
                return new C12198n71[i];
            case 6:
                return new HE1[i];
            case 7:
                return new XT1[i];
            default:
                return new C12924rc2[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f10421a) {
            case 0:
                return m5028a(parcel, null);
            case 1:
                if (parcel.readParcelable(null) == null) {
                    return AbstractC8208u.f58131b;
                }
                throw new IllegalStateException("superState must be null");
            case 2:
                return new C1190Rp(parcel, null);
            case 3:
                return new C1152RF(parcel, null);
            case 4:
                return new C9954Yc0(parcel, null);
            case 5:
                return new C12198n71(parcel, null);
            case 6:
                return new HE1(parcel, null);
            case 7:
                return new XT1(parcel, null);
            default:
                return new C12924rc2(parcel, null);
        }
    }
}
