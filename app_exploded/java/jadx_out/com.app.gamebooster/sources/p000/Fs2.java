package p000;

import android.graphics.Typeface;
import android.util.SparseArray;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class Fs2 {

    /* renamed from: a */
    public static final Field f4595a;

    /* renamed from: b */
    public static final Method f4596b;

    /* renamed from: c */
    public static final Constructor f4597c;

    /* renamed from: d */
    public static final ST0 f4598d;

    /* renamed from: e */
    public static final Object f4599e;

    static {
        Field field;
        Constructor constructor;
        Method method;
        try {
            field = Typeface.class.getDeclaredField("native_instance");
            Class cls = Long.TYPE;
            method = Typeface.class.getDeclaredMethod("nativeCreateFromTypefaceWithExactStyle", cls, Integer.TYPE, Boolean.TYPE);
            method.setAccessible(true);
            constructor = Typeface.class.getDeclaredConstructor(cls);
            constructor.setAccessible(true);
        } catch (NoSuchFieldException | NoSuchMethodException e) {
            AbstractC6925S.m30752i("WeightTypeface", e.getClass().getName(), e);
            field = null;
            constructor = null;
            method = null;
        }
        f4595a = field;
        f4596b = method;
        f4597c = constructor;
        f4598d = new ST0(3);
        f4599e = new Object();
    }

    /* renamed from: a */
    public static Typeface m2435a(Typeface typeface, int i, boolean z) {
        Field field = f4595a;
        Typeface typeface2 = null;
        if (field == null) {
            return null;
        }
        int i2 = (i << 1) | (z ? 1 : 0);
        synchronized (f4599e) {
            try {
                try {
                    long j = field.getLong(typeface);
                    ST0 st0 = f4598d;
                    SparseArray sparseArray = (SparseArray) st0.m6720b(j);
                    if (sparseArray == null) {
                        sparseArray = new SparseArray(4);
                        st0.m6723e(j, sparseArray);
                    } else {
                        Typeface typeface3 = (Typeface) sparseArray.get(i2);
                        if (typeface3 != null) {
                            return typeface3;
                        }
                    }
                    try {
                        try {
                            Long l = (Long) f4596b.invoke(null, Long.valueOf(j), Integer.valueOf(i), Boolean.valueOf(z));
                            l.longValue();
                            try {
                                typeface2 = (Typeface) f4597c.newInstance(l);
                            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                            }
                            sparseArray.put(i2, typeface2);
                            return typeface2;
                        } catch (InvocationTargetException e) {
                            throw new RuntimeException(e);
                        }
                    } catch (IllegalAccessException e2) {
                        throw new RuntimeException(e2);
                    }
                } catch (IllegalAccessException e3) {
                    throw new RuntimeException(e3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
