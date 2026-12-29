package p000;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* renamed from: yV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8509yV {

    /* renamed from: a */
    public static final /* synthetic */ int f61190a = 0;

    static {
        Math.log(2.0d);
    }

    /* renamed from: a */
    public static boolean m36103a(double d) {
        if (Math.getExponent(d) <= 1023) {
            if (d != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                Cg2.m1349u(Math.getExponent(d) <= 1023, "not a normal value");
                int exponent = Math.getExponent(d);
                long doubleToRawLongBits = Double.doubleToRawLongBits(d) & 4503599627370495L;
                if (52 - Long.numberOfTrailingZeros(exponent == -1023 ? doubleToRawLongBits << 1 : doubleToRawLongBits | 4503599627370496L) <= Math.getExponent(d)) {
                }
            }
            return true;
        }
        return false;
    }
}
