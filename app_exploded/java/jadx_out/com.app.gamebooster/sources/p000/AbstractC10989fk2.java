package p000;

import com.safedk.android.internal.SafeDKWebAppInterface;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* renamed from: fk2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC10989fk2 {

    /* renamed from: a */
    public static final Unsafe f45171a;

    /* renamed from: b */
    public static final Class f45172b;

    /* renamed from: c */
    public static final AbstractC10499ck2 f45173c;

    /* renamed from: d */
    public static final boolean f45174d;

    /* renamed from: e */
    public static final boolean f45175e;

    /* renamed from: f */
    public static final long f45176f;

    /* renamed from: g */
    public static final boolean f45177g;

    static {
        Unsafe m29612i = m29612i();
        f45171a = m29612i;
        f45172b = AbstractC1272T7.f14437a;
        boolean m29611h = m29611h(Long.TYPE);
        boolean m29611h2 = m29611h(Integer.TYPE);
        AbstractC10499ck2 abstractC10499ck2 = null;
        if (m29612i != null) {
            if (!AbstractC1272T7.m6939a()) {
                abstractC10499ck2 = new Zj2(m29612i);
            } else if (m29611h) {
                abstractC10499ck2 = new Xj2(m29612i, 1);
            } else if (m29611h2) {
                abstractC10499ck2 = new Xj2(m29612i, 0);
            }
        }
        f45173c = abstractC10499ck2;
        f45174d = abstractC10499ck2 == null ? false : abstractC10499ck2.mo8247r();
        f45175e = abstractC10499ck2 == null ? false : abstractC10499ck2.mo9043q();
        f45176f = m29608e(byte[].class);
        m29608e(boolean[].class);
        m29609f(boolean[].class);
        m29608e(int[].class);
        m29609f(int[].class);
        m29608e(long[].class);
        m29609f(long[].class);
        m29608e(float[].class);
        m29609f(float[].class);
        m29608e(double[].class);
        m29609f(double[].class);
        m29608e(Object[].class);
        m29609f(Object[].class);
        Field m29610g = m29610g();
        if (m29610g != null && abstractC10499ck2 != null) {
            abstractC10499ck2.m11142i(m29610g);
        }
        f45177g = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* renamed from: a */
    public static void m29604a(Throwable th) {
        Logger.getLogger(AbstractC10989fk2.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* renamed from: b */
    public static boolean m29605b(long j, Object obj) {
        return ((byte) ((f45173c.m11139f((-4) & j, obj) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    /* renamed from: c */
    public static boolean m29606c(long j, Object obj) {
        return ((byte) ((f45173c.m11139f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    /* renamed from: d */
    public static Object m29607d(Class cls) {
        try {
            return f45171a.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* renamed from: e */
    public static int m29608e(Class cls) {
        if (f45175e) {
            return f45173c.m11137a(cls);
        }
        return -1;
    }

    /* renamed from: f */
    public static void m29609f(Class cls) {
        if (f45175e) {
            f45173c.m11138b(cls);
        }
    }

    /* renamed from: g */
    public static Field m29610g() {
        Field field;
        Field field2;
        if (AbstractC1272T7.m6939a()) {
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

    /* renamed from: h */
    public static boolean m29611h(Class cls) {
        if (!AbstractC1272T7.m6939a()) {
            return false;
        }
        try {
            Class cls2 = f45172b;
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

    /* renamed from: i */
    public static Unsafe m29612i() {
        try {
            return (Unsafe) AccessController.doPrivileged(new Uj2());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: j */
    public static void m29613j(byte[] bArr, long j, byte b) {
        f45173c.mo8244k(bArr, f45176f + j, b);
    }

    /* renamed from: k */
    public static void m29614k(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int m11139f = f45173c.m11139f(j2, obj);
        int i = ((~((int) j)) & 3) << 3;
        m29616m(((255 & b) << i) | (m11139f & (~(255 << i))), j2, obj);
    }

    /* renamed from: l */
    public static void m29615l(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        m29616m(((255 & b) << i) | (f45173c.m11139f(j2, obj) & (~(255 << i))), j2, obj);
    }

    /* renamed from: m */
    public static void m29616m(int i, long j, Object obj) {
        f45173c.m11143n(i, j, obj);
    }

    /* renamed from: n */
    public static void m29617n(Object obj, long j, long j2) {
        f45173c.m11144o(obj, j, j2);
    }

    /* renamed from: o */
    public static void m29618o(Object obj, long j, Object obj2) {
        f45173c.m11145p(obj, j, obj2);
    }
}
