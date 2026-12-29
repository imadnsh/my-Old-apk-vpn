package p000;

import android.graphics.Color;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class XY1 {

    /* renamed from: a */
    public final String f17724a;

    /* renamed from: b */
    public final int f17725b;

    /* renamed from: c */
    public final Integer f17726c;

    /* renamed from: d */
    public final Integer f17727d;

    /* renamed from: e */
    public final float f17728e;

    /* renamed from: f */
    public final boolean f17729f;

    /* renamed from: g */
    public final boolean f17730g;

    /* renamed from: h */
    public final boolean f17731h;

    /* renamed from: i */
    public final boolean f17732i;

    /* renamed from: j */
    public final int f17733j;

    public XY1(String str, int i, Integer num, Integer num2, float f, boolean z, boolean z2, boolean z3, boolean z4, int i2) {
        this.f17724a = str;
        this.f17725b = i;
        this.f17726c = num;
        this.f17727d = num2;
        this.f17728e = f;
        this.f17729f = z;
        this.f17730g = z2;
        this.f17731h = z3;
        this.f17732i = z4;
        this.f17733j = i2;
    }

    /* renamed from: a */
    public static int m8226a(String str) {
        boolean z;
        try {
            int parseInt = Integer.parseInt(str.trim());
            switch (parseInt) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    z = true;
                    break;
                default:
                    z = false;
                    break;
            }
            if (z) {
                return parseInt;
            }
        } catch (NumberFormatException unused) {
        }
        AbstractC9327Mm1.m4817x("Ignoring unknown alignment: ", str, "SsaStyle");
        return -1;
    }

    /* renamed from: b */
    public static boolean m8227b(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            return parseInt == 1 || parseInt == -1;
        } catch (NumberFormatException e) {
            Log.m10133w("SsaStyle", "Failed to parse boolean value: '" + str + "'", e);
            return false;
        }
    }

    /* renamed from: c */
    public static Integer m8228c(String str) {
        try {
            long parseLong = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            Assertions.checkArgument(parseLong <= 4294967295L);
            return Integer.valueOf(Color.argb(Uv2.m7524q(((parseLong >> 24) & 255) ^ 255), Uv2.m7524q(parseLong & 255), Uv2.m7524q((parseLong >> 8) & 255), Uv2.m7524q((parseLong >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            Log.m10133w("SsaStyle", "Failed to parse color expression: '" + str + "'", e);
            return null;
        }
    }
}
