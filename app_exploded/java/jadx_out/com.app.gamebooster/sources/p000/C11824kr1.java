package p000;

import androidx.datastore.preferences.protobuf.AbstractC1794e;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;

/* renamed from: kr1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11824kr1 extends AbstractC1794e {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final C11824kr1 DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile InterfaceC9973Yl1 PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    static {
        C11824kr1 c11824kr1 = new C11824kr1();
        DEFAULT_INSTANCE = c11824kr1;
        AbstractC1794e.m9687j(C11824kr1.class, c11824kr1);
    }

    /* renamed from: D */
    public static C11661jr1 m32065D() {
        return (C11661jr1) ((AbstractC9150Jf0) DEFAULT_INSTANCE.mo9688c(5));
    }

    /* renamed from: l */
    public static void m32066l(C11824kr1 c11824kr1, long j) {
        c11824kr1.valueCase_ = 4;
        c11824kr1.value_ = Long.valueOf(j);
    }

    /* renamed from: m */
    public static void m32067m(C11824kr1 c11824kr1, String str) {
        c11824kr1.getClass();
        str.getClass();
        c11824kr1.valueCase_ = 5;
        c11824kr1.value_ = str;
    }

    /* renamed from: n */
    public static void m32068n(C11824kr1 c11824kr1, C11498ir1 c11498ir1) {
        c11824kr1.getClass();
        c11824kr1.value_ = c11498ir1;
        c11824kr1.valueCase_ = 6;
    }

    /* renamed from: o */
    public static void m32069o(C11824kr1 c11824kr1, double d) {
        c11824kr1.valueCase_ = 7;
        c11824kr1.value_ = Double.valueOf(d);
    }

    /* renamed from: p */
    public static void m32070p(C11824kr1 c11824kr1, C8129ss c8129ss) {
        c11824kr1.getClass();
        c11824kr1.valueCase_ = 8;
        c11824kr1.value_ = c8129ss;
    }

    /* renamed from: q */
    public static void m32071q(C11824kr1 c11824kr1, boolean z) {
        c11824kr1.valueCase_ = 1;
        c11824kr1.value_ = Boolean.valueOf(z);
    }

    /* renamed from: r */
    public static void m32072r(C11824kr1 c11824kr1, float f) {
        c11824kr1.valueCase_ = 2;
        c11824kr1.value_ = Float.valueOf(f);
    }

    /* renamed from: s */
    public static void m32073s(C11824kr1 c11824kr1, int i) {
        c11824kr1.valueCase_ = 3;
        c11824kr1.value_ = Integer.valueOf(i);
    }

    /* renamed from: v */
    public static C11824kr1 m32074v() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: A */
    public final String m32075A() {
        return this.valueCase_ == 5 ? (String) this.value_ : "";
    }

    /* renamed from: B */
    public final C11498ir1 m32076B() {
        return this.valueCase_ == 6 ? (C11498ir1) this.value_ : C11498ir1.m31338m();
    }

    /* renamed from: C */
    public final int m32077C() {
        switch (this.valueCase_) {
            case 0:
                return 9;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            default:
                return 0;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1794e
    /* renamed from: c */
    public final Object mo9688c(int i) {
        InterfaceC9973Yl1 interfaceC9973Yl1;
        switch (AbstractC0804Lz.m4582A(i)) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return new C11845ky1(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", C11498ir1.class});
            case 3:
                return new C11824kr1();
            case 4:
                return new C11661jr1(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                InterfaceC9973Yl1 interfaceC9973Yl12 = PARSER;
                if (interfaceC9973Yl12 != null) {
                    return interfaceC9973Yl12;
                }
                synchronized (C11824kr1.class) {
                    try {
                        interfaceC9973Yl1 = PARSER;
                        if (interfaceC9973Yl1 == null) {
                            interfaceC9973Yl1 = new C9312Mf0();
                            PARSER = interfaceC9973Yl1;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return interfaceC9973Yl1;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* renamed from: t */
    public final boolean m32078t() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    /* renamed from: u */
    public final C8129ss m32079u() {
        return this.valueCase_ == 8 ? (C8129ss) this.value_ : C8129ss.f57280c;
    }

    /* renamed from: w */
    public final double m32080w() {
        return this.valueCase_ == 7 ? ((Double) this.value_).doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    /* renamed from: x */
    public final float m32081x() {
        return this.valueCase_ == 2 ? ((Float) this.value_).floatValue() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    /* renamed from: y */
    public final int m32082y() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    /* renamed from: z */
    public final long m32083z() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }
}
