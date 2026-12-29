package p000;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.C1809b;
import androidx.fragment.app.C1833z;
import androidx.media3.common.util.Assertions;
import java.util.ArrayList;
import java.util.Locale;

/* renamed from: I3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0533I3 implements Parcelable.Creator {

    /* renamed from: a */
    public final /* synthetic */ int f6167a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f6167a) {
            case 0:
                C0596J3 c0596j3 = new C0596J3();
                c0596j3.f6818a = parcel.readInt();
                return c0596j3;
            case 1:
                AbstractC10379bz0.m10865q(parcel, "parcel");
                return new C0204D4(parcel.readInt(), parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel));
            case 2:
                return new C0441Ge(parcel);
            case 3:
                C0783Lf c0783Lf = new C0783Lf(parcel);
                c0783Lf.f8803a = parcel.readByte() != 0;
                return c0783Lf;
            case 4:
                return new C7905pg(parcel.readInt(), (String) Assertions.checkNotNull(parcel.readString()));
            case 5:
                return new C1809b(parcel);
            case 6:
                return new C8257ul(parcel);
            case 7:
                C1051Pl c1051Pl = new C1051Pl();
                c1051Pl.f11842i = 255;
                c1051Pl.f11844k = -2;
                c1051Pl.f11845l = -2;
                c1051Pl.f11846m = -2;
                c1051Pl.f11853t = Boolean.TRUE;
                c1051Pl.f11834a = parcel.readInt();
                c1051Pl.f11835b = (Integer) parcel.readSerializable();
                c1051Pl.f11836c = (Integer) parcel.readSerializable();
                c1051Pl.f11837d = (Integer) parcel.readSerializable();
                c1051Pl.f11838e = (Integer) parcel.readSerializable();
                c1051Pl.f11839f = (Integer) parcel.readSerializable();
                c1051Pl.f11840g = (Integer) parcel.readSerializable();
                c1051Pl.f11841h = (Integer) parcel.readSerializable();
                c1051Pl.f11842i = parcel.readInt();
                c1051Pl.f11843j = parcel.readString();
                c1051Pl.f11844k = parcel.readInt();
                c1051Pl.f11845l = parcel.readInt();
                c1051Pl.f11846m = parcel.readInt();
                c1051Pl.f11848o = parcel.readString();
                c1051Pl.f11849p = parcel.readString();
                c1051Pl.f11850q = parcel.readInt();
                c1051Pl.f11852s = (Integer) parcel.readSerializable();
                c1051Pl.f11854u = (Integer) parcel.readSerializable();
                c1051Pl.f11855v = (Integer) parcel.readSerializable();
                c1051Pl.f11856w = (Integer) parcel.readSerializable();
                c1051Pl.f11857x = (Integer) parcel.readSerializable();
                c1051Pl.f11858y = (Integer) parcel.readSerializable();
                c1051Pl.f11859z = (Integer) parcel.readSerializable();
                c1051Pl.f11831C = (Integer) parcel.readSerializable();
                c1051Pl.f11829A = (Integer) parcel.readSerializable();
                c1051Pl.f11830B = (Integer) parcel.readSerializable();
                c1051Pl.f11853t = (Boolean) parcel.readSerializable();
                c1051Pl.f11847n = (Locale) parcel.readSerializable();
                c1051Pl.f11832D = (Boolean) parcel.readSerializable();
                c1051Pl.f11833E = (Integer) parcel.readSerializable();
                return c1051Pl;
            case 8:
                return new C0791Ln(parcel);
            case 9:
                return new C6460dt((Q11) parcel.readParcelable(Q11.class.getClassLoader()), (Q11) parcel.readParcelable(Q11.class.getClassLoader()), (C1286TL) parcel.readParcelable(C1286TL.class.getClassLoader()), (Q11) parcel.readParcelable(Q11.class.getClassLoader()), parcel.readInt());
            case 10:
                return new C1196Rv(parcel);
            case 11:
                return new C1259Sv(parcel);
            case 12:
                return new C0012AA(parcel);
            case 13:
                return new C1286TL(parcel.readLong());
            case 14:
                return new C1161RO(parcel.readInt());
            case 15:
                return new C13978y20(parcel);
            case 16:
                C11618jd0 c11618jd0 = new C11618jd0();
                c11618jd0.f50155a = parcel.readString();
                c11618jd0.f50156b = parcel.readInt();
                return c11618jd0;
            case 17:
                C12435od0 c12435od0 = new C12435od0();
                c12435od0.f54112e = null;
                c12435od0.f54113f = new ArrayList();
                c12435od0.f54114g = new ArrayList();
                c12435od0.f54108a = parcel.createStringArrayList();
                c12435od0.f54109b = parcel.createStringArrayList();
                c12435od0.f54110c = (C1809b[]) parcel.createTypedArray(C1809b.CREATOR);
                c12435od0.f54111d = parcel.readInt();
                c12435od0.f54112e = parcel.readString();
                c12435od0.f54113f = parcel.createStringArrayList();
                c12435od0.f54114g = parcel.createTypedArrayList(C8257ul.CREATOR);
                c12435od0.f54115h = parcel.createTypedArrayList(C11618jd0.CREATOR);
                return c12435od0;
            case 18:
                return new C1833z(parcel);
            case 19:
                return new C11138gg0(parcel);
            case 20:
                return new C9376Nk0(parcel);
            case 21:
                return new C9322Mk0(parcel);
            case 22:
                return new C13942xq0(parcel);
            case 23:
                return new C14104yq0(parcel);
            case 24:
                AbstractC10379bz0.m10865q(parcel, "inParcel");
                Parcelable readParcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                AbstractC10379bz0.m10862n(readParcelable);
                return new C9564Qx0((IntentSender) readParcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 25:
                return new C12988ry0(parcel);
            case 26:
                FO0 fo0 = new FO0();
                fo0.f4197a = parcel.readInt();
                fo0.f4198b = parcel.readInt();
                fo0.f4199c = parcel.readInt() == 1;
                return fo0;
            case 27:
                C11434iU0 c11434iU0 = new C11434iU0(parcel);
                c11434iU0.f47134a = parcel.readString();
                c11434iU0.f47136c = parcel.readFloat();
                c11434iU0.f47137d = parcel.readInt() == 1;
                c11434iU0.f47138e = parcel.readString();
                c11434iU0.f47139f = parcel.readInt();
                c11434iU0.f47140g = parcel.readInt();
                return c11434iU0;
            case 28:
                JW0 jw0 = new JW0(parcel);
                jw0.f7198a = ((Integer) parcel.readValue(JW0.class.getClassLoader())).intValue();
                return jw0;
            default:
                return new C11114gX0(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.f6167a) {
            case 0:
                return new C0596J3[i];
            case 1:
                return new C0204D4[i];
            case 2:
                return new C0441Ge[i];
            case 3:
                return new C0783Lf[i];
            case 4:
                return new C7905pg[i];
            case 5:
                return new C1809b[i];
            case 6:
                return new C8257ul[i];
            case 7:
                return new C1051Pl[i];
            case 8:
                return new C0791Ln[i];
            case 9:
                return new C6460dt[i];
            case 10:
                return new C1196Rv[i];
            case 11:
                return new C1259Sv[i];
            case 12:
                return new C0012AA[i];
            case 13:
                return new C1286TL[i];
            case 14:
                return new C1161RO[i];
            case 15:
                return new C13978y20[i];
            case 16:
                return new C11618jd0[i];
            case 17:
                return new C12435od0[i];
            case 18:
                return new C1833z[i];
            case 19:
                return new C11138gg0[i];
            case 20:
                return new C9376Nk0[i];
            case 21:
                return new C9322Mk0[i];
            case 22:
                return new C13942xq0[i];
            case 23:
                return new C14104yq0[i];
            case 24:
                return new C9564Qx0[i];
            case 25:
                return new C12988ry0[i];
            case 26:
                return new FO0[i];
            case 27:
                return new C11434iU0[i];
            case 28:
                return new JW0[i];
            default:
                return new C11114gX0[i];
        }
    }
}
