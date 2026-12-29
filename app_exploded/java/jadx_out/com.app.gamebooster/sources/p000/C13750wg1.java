package p000;

import android.graphics.Typeface;
import android.os.IBinder;
import android.os.IInterface;
import androidx.media3.common.C1848C;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: wg1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13750wg1 implements InterfaceC13913xg1, InterfaceC9925Xo1, InterfaceC10238b61, W01, InterfaceC8091sH, CB2 {
    /* renamed from: e */
    public static final ZX1 m35491e(String str, String str2, String str3, String str4) {
        ArrayList arrayList = AbstractC10628dY1.f43430a;
        return new ZX1(str, C12352o41.m32908e(str2), str3, str4);
    }

    /* renamed from: f */
    public static Typeface m35492f(String str, C12432oc0 c12432oc0, int i) {
        if (i == 0 && AbstractC10379bz0.m10859k(c12432oc0, C12432oc0.f54095e) && (str == null || str.length() == 0)) {
            return Typeface.DEFAULT;
        }
        int m9142I = AbstractC10075a61.m9142I(c12432oc0, i);
        return (str == null || str.length() == 0) ? Typeface.defaultFromStyle(m9142I) : Typeface.create(str, m9142I);
    }

    /* renamed from: g */
    public static String m35493g(EnumC13543vN1 enumC13543vN1) {
        AbstractC10379bz0.m10865q(enumC13543vN1, "type");
        int ordinal = enumC13543vN1.ordinal();
        if (ordinal == 0) {
            return "topScrollBeginDrag";
        }
        if (ordinal == 1) {
            return "topScrollEndDrag";
        }
        if (ordinal == 2) {
            return "topScroll";
        }
        if (ordinal == 3) {
            return "topMomentumScrollBegin";
        }
        if (ordinal == 4) {
            return "topMomentumScrollEnd";
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // p000.W01
    /* renamed from: G */
    public V01 mo8G(C1320Ts c1320Ts) {
        return new Fk2(c1320Ts.m7115Q(C8776Ch0.class, InputStream.class));
    }

    @Override // p000.InterfaceC13913xg1
    /* renamed from: a */
    public void mo1578a(byte[] bArr, Object obj, MessageDigest messageDigest) {
    }

    @Override // p000.InterfaceC9925Xo1
    /* renamed from: b */
    public Typeface mo8270b(C12432oc0 c12432oc0, int i) {
        return m35492f(null, c12432oc0, i);
    }

    @Override // p000.InterfaceC10238b61
    /* renamed from: c */
    public boolean mo7276c(String str) {
        System.loadLibrary(str);
        return true;
    }

    @Override // p000.InterfaceC9925Xo1
    /* renamed from: d */
    public Typeface mo8271d(C10485cg0 c10485cg0, C12432oc0 c12432oc0, int i) {
        String str;
        c10485cg0.getClass();
        int i2 = c12432oc0.f54099a / 100;
        if (i2 >= 0 && i2 < 2) {
            str = "sans-serif-thin";
        } else if (2 > i2 || i2 >= 4) {
            if (i2 != 4) {
                if (i2 == 5) {
                    str = "sans-serif-medium";
                } else if ((6 > i2 || i2 >= 8) && 8 <= i2 && i2 < 11) {
                    str = "sans-serif-black";
                }
            }
            str = C1848C.SANS_SERIF_NAME;
        } else {
            str = "sans-serif-light";
        }
        Typeface typeface = null;
        if (str.length() != 0) {
            Typeface m35492f = m35492f(str, c12432oc0, i);
            if (!AbstractC10379bz0.m10859k(m35492f, Typeface.create(Typeface.DEFAULT, AbstractC10075a61.m9142I(c12432oc0, i))) && !AbstractC10379bz0.m10859k(m35492f, m35492f(null, c12432oc0, i))) {
                typeface = m35492f;
            }
        }
        return typeface == null ? m35492f(C1848C.SANS_SERIF_NAME, c12432oc0, i) : typeface;
    }

    @Override // p000.CB2
    public Object zza(IBinder iBinder) {
        int i = YB2.f18345a;
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.hsdp.protocol.IHsdpService");
        return queryLocalInterface instanceof InterfaceC10094aC2 ? (InterfaceC10094aC2) queryLocalInterface : new UB2(iBinder, "com.google.android.play.core.hsdp.protocol.IHsdpService");
    }
}
