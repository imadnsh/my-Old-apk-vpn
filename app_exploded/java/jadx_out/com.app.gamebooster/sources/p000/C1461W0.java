package p000;

import com.vungle.ads.internal.executor.FutureC5932b;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* renamed from: W0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1461W0 extends AbstractC0067B0 {

    /* renamed from: a */
    public static final Unsafe f16612a;

    /* renamed from: b */
    public static final long f16613b;

    /* renamed from: c */
    public static final long f16614c;

    /* renamed from: d */
    public static final long f16615d;

    /* renamed from: e */
    public static final long f16616e;

    /* renamed from: f */
    public static final long f16617f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e) {
                throw new RuntimeException("Could not initialize intrinsics", e.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new C1392V0());
        }
        try {
            f16614c = unsafe.objectFieldOffset(AbstractC1657Z0.class.getDeclaredField("waiters"));
            f16613b = unsafe.objectFieldOffset(AbstractC1657Z0.class.getDeclaredField("listeners"));
            f16615d = unsafe.objectFieldOffset(AbstractC1657Z0.class.getDeclaredField("value"));
            f16616e = unsafe.objectFieldOffset(C1526X0.class.getDeclaredField("a"));
            f16617f = unsafe.objectFieldOffset(C1526X0.class.getDeclaredField(FutureC5932b.f41786b));
            f16612a = unsafe;
        } catch (NoSuchFieldException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: a */
    public final boolean mo414a(AbstractC1657Z0 abstractC1657Z0, C0530I0 c0530i0, C0530I0 c0530i02) {
        return AbstractC1265T0.m6894a(f16612a, abstractC1657Z0, f16613b, c0530i0, c0530i02);
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: b */
    public final boolean mo415b(AbstractC1657Z0 abstractC1657Z0, Object obj, Object obj2) {
        return AbstractC1329U0.m7213a(f16612a, abstractC1657Z0, f16615d, obj, obj2);
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: c */
    public final boolean mo416c(AbstractC1657Z0 abstractC1657Z0, C1526X0 c1526x0, C1526X0 c1526x02) {
        return AbstractC1202S0.m6557a(f16612a, abstractC1657Z0, f16614c, c1526x0, c1526x02);
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: d */
    public final C0530I0 mo417d(AbstractC1657Z0 abstractC1657Z0) {
        C0530I0 c0530i0;
        C0530I0 c0530i02;
        do {
            c0530i0 = abstractC1657Z0.listeners;
            c0530i02 = C0530I0.f6141d;
            if (c0530i02 == c0530i0) {
                break;
            }
        } while (!mo414a(abstractC1657Z0, c0530i0, c0530i02));
        return c0530i0;
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: e */
    public final C1526X0 mo418e(AbstractC1657Z0 abstractC1657Z0) {
        C1526X0 c1526x0;
        C1526X0 c1526x02;
        do {
            c1526x0 = abstractC1657Z0.waiters;
            c1526x02 = C1526X0.f17354c;
            if (c1526x02 == c1526x0) {
                break;
            }
        } while (!mo416c(abstractC1657Z0, c1526x0, c1526x02));
        return c1526x0;
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: f */
    public final void mo419f(C1526X0 c1526x0, C1526X0 c1526x02) {
        f16612a.putObject(c1526x0, f16617f, c1526x02);
    }

    @Override // p000.AbstractC0067B0
    /* renamed from: g */
    public final void mo420g(C1526X0 c1526x0, Thread thread) {
        f16612a.putObject(c1526x0, f16616e, thread);
    }
}
