package p000;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.util.SparseArray;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.Field;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class Ds2 {

    /* renamed from: a */
    public static final Field f2975a;

    /* renamed from: b */
    public static final ST0 f2976b;

    /* renamed from: c */
    public static final Object f2977c;

    static {
        Field field;
        try {
            field = Typeface.class.getDeclaredField("native_instance");
            field.setAccessible(true);
        } catch (Exception e) {
            AbstractC6925S.m30752i("WeightTypeface", e.getClass().getName(), e);
            field = null;
        }
        f2975a = field;
        f2976b = new ST0(3);
        f2977c = new Object();
    }

    /* renamed from: a */
    public static Typeface m1668a(AbstractC0000A abstractC0000A, Context context, Typeface typeface, int i, boolean z) {
        int i2;
        Typeface mo17z0;
        int i3;
        Field field = f2975a;
        if (field == null) {
            return null;
        }
        int i4 = (i << 1) | (z ? 1 : 0);
        synchronized (f2977c) {
            try {
                try {
                    long longValue = ((Number) field.get(typeface)).longValue();
                    ST0 st0 = f2976b;
                    SparseArray sparseArray = (SparseArray) st0.m6720b(longValue);
                    if (sparseArray == null) {
                        sparseArray = new SparseArray(4);
                        st0.m6723e(longValue, sparseArray);
                    } else {
                        Typeface typeface2 = (Typeface) sparseArray.get(i4);
                        if (typeface2 != null) {
                            return typeface2;
                        }
                    }
                    long m0D0 = AbstractC0000A.m0D0(typeface);
                    C10310bc0 c10310bc0 = m0D0 == 0 ? null : (C10310bc0) ((ConcurrentHashMap) abstractC0000A.f1b).get(Long.valueOf(m0D0));
                    if (c10310bc0 == null) {
                        mo17z0 = null;
                        i3 = 0;
                        i2 = 2;
                    } else {
                        Resources resources = context.getResources();
                        int i5 = Integer.MAX_VALUE;
                        C10473cc0 c10473cc0 = null;
                        i2 = 2;
                        for (C10473cc0 c10473cc02 : c10310bc0.f21881a) {
                            int abs = (Math.abs(c10473cc02.f22640b - i) * 2) + (c10473cc02.f22641c == z ? 0 : 1);
                            if (c10473cc0 == null || i5 > abs) {
                                c10473cc0 = c10473cc02;
                                i5 = abs;
                            }
                        }
                        if (c10473cc0 == null) {
                            mo17z0 = null;
                            i3 = 0;
                        } else {
                            int i6 = c10473cc0.f22644f;
                            String str = c10473cc0.f22639a;
                            mo17z0 = AbstractC10490ch2.f22711a.mo17z0(context, resources, i6, str, 0);
                            if (mo17z0 != null) {
                                i3 = 0;
                                AbstractC10490ch2.f22712b.put(AbstractC10490ch2.m11125b(resources, i6, str, 0, 0), mo17z0);
                            } else {
                                i3 = 0;
                            }
                            long m0D02 = AbstractC0000A.m0D0(mo17z0);
                            if (m0D02 != 0) {
                                ((ConcurrentHashMap) abstractC0000A.f1b).put(Long.valueOf(m0D02), c10310bc0);
                            }
                        }
                    }
                    if (mo17z0 == null) {
                        int i7 = i >= 600 ? 1 : i3;
                        mo17z0 = Typeface.create(typeface, (i7 != 0 || z) ? i7 == 0 ? i2 : !z ? 1 : 3 : i3);
                    }
                    sparseArray.put(i4, mo17z0);
                    return mo17z0;
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
