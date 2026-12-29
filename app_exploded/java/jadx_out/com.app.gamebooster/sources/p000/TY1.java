package p000;

import android.text.TextUtils;
import androidx.media3.common.util.Assertions;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class TY1 {

    /* renamed from: a */
    public final int f14790a;

    /* renamed from: b */
    public final int f14791b;

    /* renamed from: c */
    public final int f14792c;

    /* renamed from: d */
    public final int f14793d;

    /* renamed from: e */
    public final int f14794e;

    public TY1(int i, int i2, int i3, int i4, int i5) {
        this.f14790a = i;
        this.f14791b = i2;
        this.f14792c = i3;
        this.f14793d = i4;
        this.f14794e = i5;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static TY1 m7023a(String str) {
        char c;
        Assertions.checkArgument(str.startsWith("Format:"));
        String[] split = TextUtils.split(str.substring(7), ",");
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < split.length; i5++) {
            String m34111n0 = AbstractC13019s81.m34111n0(split[i5].trim());
            m34111n0.getClass();
            switch (m34111n0.hashCode()) {
                case 100571:
                    if (m34111n0.equals("end")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case 3556653:
                    if (m34111n0.equals("text")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 109757538:
                    if (m34111n0.equals("start")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 109780401:
                    if (m34111n0.equals("style")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    i2 = i5;
                    break;
                case 1:
                    i4 = i5;
                    break;
                case 2:
                    i = i5;
                    break;
                case 3:
                    i3 = i5;
                    break;
            }
        }
        if (i == -1 || i2 == -1 || i4 == -1) {
            return null;
        }
        return new TY1(i, i2, i3, i4, split.length);
    }
}
