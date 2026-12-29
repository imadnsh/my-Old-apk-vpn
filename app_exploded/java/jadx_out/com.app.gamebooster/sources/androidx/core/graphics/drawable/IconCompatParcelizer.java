package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import p000.Dm2;
import p000.Em2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(Dm2 dm2) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f20837a = dm2.m1601f(iconCompat.f20837a, 1);
        byte[] bArr = iconCompat.f20839c;
        if (dm2.mo1600e(2)) {
            Parcel parcel = ((Em2) dm2).f3690e;
            int readInt = parcel.readInt();
            if (readInt < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[readInt];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f20839c = bArr;
        iconCompat.f20840d = dm2.m1602g(iconCompat.f20840d, 3);
        iconCompat.f20841e = dm2.m1601f(iconCompat.f20841e, 4);
        iconCompat.f20842f = dm2.m1601f(iconCompat.f20842f, 5);
        iconCompat.f20843g = (ColorStateList) dm2.m1602g(iconCompat.f20843g, 6);
        String str = iconCompat.f20845i;
        if (dm2.mo1600e(7)) {
            str = ((Em2) dm2).f3690e.readString();
        }
        iconCompat.f20845i = str;
        String str2 = iconCompat.f20846j;
        if (dm2.mo1600e(8)) {
            str2 = ((Em2) dm2).f3690e.readString();
        }
        iconCompat.f20846j = str2;
        iconCompat.f20844h = PorterDuff.Mode.valueOf(iconCompat.f20845i);
        switch (iconCompat.f20837a) {
            case -1:
                Parcelable parcelable = iconCompat.f20840d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f20838b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f20840d;
                if (parcelable2 != null) {
                    iconCompat.f20838b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f20839c;
                iconCompat.f20838b = bArr3;
                iconCompat.f20837a = 3;
                iconCompat.f20841e = 0;
                iconCompat.f20842f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str3 = new String(iconCompat.f20839c, Charset.forName("UTF-16"));
                iconCompat.f20838b = str3;
                if (iconCompat.f20837a == 2 && iconCompat.f20846j == null) {
                    iconCompat.f20846j = str3.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f20838b = iconCompat.f20839c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, Dm2 dm2) {
        dm2.getClass();
        iconCompat.f20845i = iconCompat.f20844h.name();
        switch (iconCompat.f20837a) {
            case -1:
                iconCompat.f20840d = (Parcelable) iconCompat.f20838b;
                break;
            case 1:
            case 5:
                iconCompat.f20840d = (Parcelable) iconCompat.f20838b;
                break;
            case 2:
                iconCompat.f20839c = ((String) iconCompat.f20838b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f20839c = (byte[]) iconCompat.f20838b;
                break;
            case 4:
            case 6:
                iconCompat.f20839c = iconCompat.f20838b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.f20837a;
        if (-1 != i) {
            dm2.m1605j(i, 1);
        }
        byte[] bArr = iconCompat.f20839c;
        if (bArr != null) {
            dm2.mo1604i(2);
            Parcel parcel = ((Em2) dm2).f3690e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f20840d;
        if (parcelable != null) {
            dm2.m1606k(parcelable, 3);
        }
        int i2 = iconCompat.f20841e;
        if (i2 != 0) {
            dm2.m1605j(i2, 4);
        }
        int i3 = iconCompat.f20842f;
        if (i3 != 0) {
            dm2.m1605j(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.f20843g;
        if (colorStateList != null) {
            dm2.m1606k(colorStateList, 6);
        }
        String str = iconCompat.f20845i;
        if (str != null) {
            dm2.mo1604i(7);
            ((Em2) dm2).f3690e.writeString(str);
        }
        String str2 = iconCompat.f20846j;
        if (str2 != null) {
            dm2.mo1604i(8);
            ((Em2) dm2).f3690e.writeString(str2);
        }
    }
}
