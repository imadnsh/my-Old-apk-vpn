package p000;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.Assertions;
import java.util.ArrayList;

/* renamed from: uZ1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13404uZ1 implements Parcelable.Creator {

    /* renamed from: a */
    public final /* synthetic */ int f58530a;

    public /* synthetic */ C13404uZ1(int i) {
        this.f58530a = i;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        boolean z;
        boolean z2;
        switch (this.f58530a) {
            case 0:
                C13567vZ1 c13567vZ1 = new C13567vZ1();
                c13567vZ1.f59141a = parcel.readInt();
                c13567vZ1.f59142b = parcel.readInt();
                int readInt = parcel.readInt();
                c13567vZ1.f59143c = readInt;
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    c13567vZ1.f59144d = iArr;
                    parcel.readIntArray(iArr);
                }
                int readInt2 = parcel.readInt();
                c13567vZ1.f59145e = readInt2;
                if (readInt2 > 0) {
                    int[] iArr2 = new int[readInt2];
                    c13567vZ1.f59146f = iArr2;
                    parcel.readIntArray(iArr2);
                }
                c13567vZ1.f59148h = parcel.readInt() == 1;
                c13567vZ1.f59149i = parcel.readInt() == 1;
                c13567vZ1.f59150j = parcel.readInt() == 1;
                c13567vZ1.f59147g = parcel.readArrayList(C13241tZ1.class.getClassLoader());
                return c13567vZ1;
            case 1:
                return new C11212h42(parcel);
            case 2:
                return new G82((String) Assertions.checkNotNull(parcel.readString()), parcel.readString(), AbstractC12315ns0.m32844r((String[]) Assertions.checkNotNull(parcel.createStringArray())));
            case 3:
                return new C8711Bb2(parcel.readLong(), parcel.readLong());
            case 4:
                return new Ek2(parcel);
            case 5:
                return new Qp2(parcel);
            case 6:
                return new Rp2(parcel);
            case 7:
                AbstractC10379bz0.m10865q(parcel, "parcel");
                int readInt3 = parcel.readInt();
                int readInt4 = parcel.readInt();
                int readInt5 = parcel.readInt();
                int readInt6 = parcel.readInt();
                int readInt7 = parcel.readInt();
                int readInt8 = parcel.readInt();
                int readInt9 = parcel.readInt();
                int readInt10 = parcel.readInt();
                ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                String readString = parcel.readString();
                boolean z3 = false;
                if (parcel.readInt() != 0) {
                    z = false;
                    z3 = true;
                    z2 = true;
                } else {
                    z = false;
                    z2 = true;
                }
                int readInt11 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    z2 = z;
                }
                return new C12148mq2(readInt3, readInt4, readInt5, readInt6, readInt7, readInt8, readInt9, readInt10, createStringArrayList, readString, z3, readInt11, z2, parcel.readInt(), parcel.readInt(), parcel.readString());
            case 8:
                return new C11559jB2((PendingIntent) parcel.readParcelable(II1.class.getClassLoader()), parcel.readInt() != 0);
            default:
                return new C9337Mr1(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f58530a) {
            case 0:
                return new C13567vZ1[i];
            case 1:
                return new C11212h42[i];
            case 2:
                return new G82[i];
            case 3:
                return new C8711Bb2[i];
            case 4:
                return new Ek2[i];
            case 5:
                return new Qp2[i];
            case 6:
                return new Rp2[i];
            case 7:
                return new C12148mq2[i];
            case 8:
                return new II1[i];
            default:
                return new C9337Mr1[i];
        }
    }
}
