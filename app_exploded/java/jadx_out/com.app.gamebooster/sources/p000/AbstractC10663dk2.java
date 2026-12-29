package p000;

import com.safedk.android.internal.SafeDKWebAppInterface;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* renamed from: dk2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC10663dk2 {

    /* renamed from: a */
    public static final Unsafe f43576a;

    /* renamed from: b */
    public static final Class f43577b;

    /* renamed from: c */
    public static final AbstractC10173ak2 f43578c;

    /* renamed from: d */
    public static final boolean f43579d;

    /* renamed from: e */
    public static final boolean f43580e;

    /* renamed from: f */
    public static final long f43581f;

    /* renamed from: g */
    public static final boolean f43582g;

    static {
        Unsafe m28876j = m28876j();
        f43576a = m28876j;
        f43577b = AbstractC1144R7.f12900a;
        boolean m28872f = m28872f(Long.TYPE);
        boolean m28872f2 = m28872f(Integer.TYPE);
        AbstractC10173ak2 abstractC10173ak2 = null;
        if (m28876j != null) {
            if (!AbstractC1144R7.m6202a()) {
                abstractC10173ak2 = new Yj2(m28876j);
            } else if (m28872f) {
                abstractC10173ak2 = new Vj2(m28876j, 1);
            } else if (m28872f2) {
                abstractC10173ak2 = new Vj2(m28876j, 0);
            }
        }
        f43578c = abstractC10173ak2;
        f43579d = abstractC10173ak2 == null ? false : abstractC10173ak2.mo7741s();
        f43580e = abstractC10173ak2 == null ? false : abstractC10173ak2.mo8671r();
        f43581f = m28869c(byte[].class);
        m28869c(boolean[].class);
        m28870d(boolean[].class);
        m28869c(int[].class);
        m28870d(int[].class);
        m28869c(long[].class);
        m28870d(long[].class);
        m28869c(float[].class);
        m28870d(float[].class);
        m28869c(double[].class);
        m28870d(double[].class);
        m28869c(Object[].class);
        m28870d(Object[].class);
        Field m28871e = m28871e();
        if (m28871e != null && abstractC10173ak2 != null) {
            abstractC10173ak2.m9361j(m28871e);
        }
        f43582g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* renamed from: a */
    public static void m28867a(Throwable th) {
        Logger.getLogger(AbstractC10663dk2.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* renamed from: b */
    public static Object m28868b(Class cls) {
        try {
            return f43576a.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: c */
    public static int m28869c(Class cls) {
        if (f43580e) {
            return f43578c.m9356a(cls);
        }
        return -1;
    }

    /* renamed from: d */
    public static void m28870d(Class cls) {
        if (f43580e) {
            f43578c.m9357b(cls);
        }
    }

    /* renamed from: e */
    public static Field m28871e() {
        Field field;
        Field field2;
        if (AbstractC1144R7.m6202a()) {
            try {
                field2 = Buffer.class.getDeclaredField("effectiveDirectAddress");
            } catch (Throwable unused) {
                field2 = null;
            }
            if (field2 != null) {
                return field2;
            }
        }
        try {
            field = Buffer.class.getDeclaredField(SafeDKWebAppInterface.f40850j);
        } catch (Throwable unused2) {
            field = null;
        }
        if (field == null || field.getType() != Long.TYPE) {
            return null;
        }
        return field;
    }

    /* renamed from: f */
    public static boolean m28872f(Class cls) {
        if (!AbstractC1144R7.m6202a()) {
            return false;
        }
        try {
            Class cls2 = f43577b;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: g */
    public static byte m28873g(long j, byte[] bArr) {
        return f43578c.mo7734d(f43581f + j, bArr);
    }

    /* renamed from: h */
    public static byte m28874h(long j, Object obj) {
        return (byte) ((f43578c.m9358g((-4) & j, obj) >>> ((int) (((~j) & 3) << 3))) & 255);
    }

    /* renamed from: i */
    public static byte m28875i(long j, Object obj) {
        return (byte) ((f43578c.m9358g((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255);
    }

    /* renamed from: j */
    public static Unsafe m28876j() {
        try {
            return (Unsafe) AccessController.doPrivileged(new Sj2());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: k */
    public static void m28877k(byte[] bArr, long j, byte b) {
        f43578c.mo7738l(bArr, f43581f + j, b);
    }

    /* renamed from: l */
    public static void m28878l(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int m9358g = f43578c.m9358g(j2, obj);
        int i = ((~((int) j)) & 3) << 3;
        m28880n(((255 & b) << i) | (m9358g & (~(255 << i))), j2, obj);
    }

    /* renamed from: m */
    public static void m28879m(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        m28880n(((255 & b) << i) | (f43578c.m9358g(j2, obj) & (~(255 << i))), j2, obj);
    }

    /* renamed from: n */
    public static void m28880n(int i, long j, Object obj) {
        f43578c.m9362o(i, j, obj);
    }

    /* renamed from: o */
    public static void m28881o(Object obj, long j, long j2) {
        f43578c.m9363p(obj, j, j2);
    }

    /* renamed from: p */
    public static void m28882p(Object obj, long j, Object obj2) {
        f43578c.m9364q(obj, j, obj2);
    }
}
