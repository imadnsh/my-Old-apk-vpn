package p000;

import android.graphics.Typeface;
import android.util.SparseArray;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class Es2 {

    /* renamed from: a */
    public static final Field f3780a;

    /* renamed from: b */
    public static final Method f3781b;

    /* renamed from: c */
    public static final Method f3782c;

    /* renamed from: d */
    public static final Constructor f3783d;

    /* renamed from: e */
    public static final ST0 f3784e;

    /* renamed from: f */
    public static final Object f3785f;

    static {
        Field field;
        Constructor constructor;
        Method method;
        Method method2;
        try {
            field = Typeface.class.getDeclaredField("native_instance");
            Class cls = Long.TYPE;
            Class cls2 = Integer.TYPE;
            method = Typeface.class.getDeclaredMethod("nativeCreateFromTypeface", cls, cls2);
            method.setAccessible(true);
            method2 = Typeface.class.getDeclaredMethod("nativeCreateWeightAlias", cls, cls2);
            method2.setAccessible(true);
            constructor = Typeface.class.getDeclaredConstructor(cls);
            constructor.setAccessible(true);
        } catch (NoSuchFieldException | NoSuchMethodException e) {
            AbstractC6925S.m30752i("WeightTypeface", e.getClass().getName(), e);
            field = null;
            constructor = null;
            method = null;
            method2 = null;
        }
        f3780a = field;
        f3781b = method;
        f3782c = method2;
        f3783d = constructor;
        f3784e = new ST0(3);
        f3785f = new Object();
    }

    /* renamed from: a */
    public static Typeface m2019a(long j) {
        try {
            return (Typeface) f3783d.newInstance(Long.valueOf(j));
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static Typeface m2020b(Typeface typeface, int i, boolean z) {
        Typeface m2019a;
        Field field = f3780a;
        if (field == null) {
            return null;
        }
        int i2 = (i << 1) | (z ? 1 : 0);
        synchronized (f3785f) {
            try {
                try {
                    long j = field.getLong(typeface);
                    ST0 st0 = f3784e;
                    SparseArray sparseArray = (SparseArray) st0.m6720b(j);
                    if (sparseArray == null) {
                        sparseArray = new SparseArray(4);
                        st0.m6723e(j, sparseArray);
                    } else {
                        Typeface typeface2 = (Typeface) sparseArray.get(i2);
                        if (typeface2 != null) {
                            return typeface2;
                        }
                    }
                    if (z == typeface.isItalic()) {
                        try {
                            m2019a = m2019a(((Long) f3782c.invoke(null, Long.valueOf(j), Integer.valueOf(i))).longValue());
                        } catch (IllegalAccessException e) {
                            throw new RuntimeException(e);
                        } catch (InvocationTargetException e2) {
                            throw new RuntimeException(e2);
                        }
                    } else {
                        m2019a = m2019a(m2021c(i, j, z));
                    }
                    sparseArray.put(i2, m2019a);
                    return m2019a;
                } catch (IllegalAccessException e3) {
                    throw new RuntimeException(e3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public static long m2021c(int i, long j, boolean z) {
        try {
            Long l = (Long) f3781b.invoke(null, Long.valueOf(j), Integer.valueOf(z ? 2 : 0));
            l.longValue();
            return ((Long) f3782c.invoke(null, l, Integer.valueOf(i))).longValue();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }
}
