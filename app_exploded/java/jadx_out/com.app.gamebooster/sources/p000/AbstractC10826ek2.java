package p000;

import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* renamed from: ek2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC10826ek2 {

    /* renamed from: a */
    public static final Unsafe f44367a;

    /* renamed from: b */
    public static final Class f44368b;

    /* renamed from: c */
    public static final AbstractC10336bk2 f44369c;

    /* renamed from: d */
    public static final boolean f44370d;

    /* renamed from: e */
    public static final boolean f44371e;

    /* renamed from: f */
    public static final long f44372f;

    /* renamed from: g */
    public static final long f44373g;

    /* renamed from: h */
    public static final boolean f44374h;

    /* JADX WARN: Can't wrap try/catch for region: R(19:0|1|(16:(1:46)(1:(1:48))|4|(1:6)(1:44)|7|(12:38|39|40|10|11|12|(5:14|15|16|(1:20)|21)|(1:33)(1:26)|27|(1:29)|30|31)|9|10|11|12|(0)|(0)|33|27|(0)|30|31)|3|4|(0)(0)|7|(14:36|38|39|40|10|11|12|(0)|(0)|33|27|(0)|30|31)|9|10|11|12|(0)|(0)|33|27|(0)|30|31) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e9, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0101 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0030  */
    static {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC10826ek2.<clinit>():void");
    }

    /* renamed from: a */
    public static void m29183a(Throwable th) {
        Logger.getLogger(AbstractC10826ek2.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* renamed from: b */
    public static Object m29184b(Class cls) {
        try {
            return f44367a.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: c */
    public static int m29185c(Class cls) {
        if (f44371e) {
            return f44369c.m10718a(cls);
        }
        return -1;
    }

    /* renamed from: d */
    public static void m29186d(Class cls) {
        if (f44371e) {
            f44369c.m10719b(cls);
        }
    }

    /* renamed from: e */
    public static boolean m29187e(Class cls) {
        Class cls2 = AbstractC1209S7.f13665a;
        try {
            Class cls3 = f44368b;
            Class cls4 = Boolean.TYPE;
            cls3.getMethod("peekLong", cls, cls4);
            cls3.getMethod("pokeLong", cls, Long.TYPE, cls4);
            Class cls5 = Integer.TYPE;
            cls3.getMethod("pokeInt", cls, cls5, cls4);
            cls3.getMethod("peekInt", cls, cls4);
            cls3.getMethod("pokeByte", cls, Byte.TYPE);
            cls3.getMethod("peekByte", cls);
            cls3.getMethod("pokeByteArray", cls, byte[].class, cls5, cls5);
            cls3.getMethod("peekByteArray", cls, byte[].class, cls5, cls5);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: f */
    public static byte m29188f(long j, Object obj) {
        return (byte) ((f44369c.m10720h((-4) & j, obj) >>> ((int) (((~j) & 3) << 3))) & 255);
    }

    /* renamed from: g */
    public static byte m29189g(long j, Object obj) {
        return (byte) ((f44369c.m10720h((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255);
    }

    /* renamed from: h */
    public static Unsafe m29190h() {
        try {
            return (Unsafe) AccessController.doPrivileged(new Tj2());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static void m29191i(byte[] bArr, long j, byte b) {
        f44369c.mo8009m(bArr, f44372f + j, b);
    }

    /* renamed from: j */
    public static void m29192j(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int m10720h = f44369c.m10720h(j2, obj);
        int i = ((~((int) j)) & 3) << 3;
        m29194l(((255 & b) << i) | (m10720h & (~(255 << i))), j2, obj);
    }

    /* renamed from: k */
    public static void m29193k(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        m29194l(((255 & b) << i) | (f44369c.m10720h(j2, obj) & (~(255 << i))), j2, obj);
    }

    /* renamed from: l */
    public static void m29194l(int i, long j, Object obj) {
        f44369c.m10724p(i, j, obj);
    }

    /* renamed from: m */
    public static void m29195m(Object obj, long j, long j2) {
        f44369c.m10725q(obj, j, j2);
    }

    /* renamed from: n */
    public static void m29196n(Object obj, long j, Object obj2) {
        f44369c.m10726r(obj, j, obj2);
    }
}
