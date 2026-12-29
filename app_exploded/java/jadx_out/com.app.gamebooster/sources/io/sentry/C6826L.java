package io.sentry;

import com.adjust.sdk.Constants;
import com.safedk.android.analytics.brandsafety.C5626m;
import io.sentry.util.C7385a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: io.sentry.L */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6826L {

    /* renamed from: i */
    public static final HashMap f47462i;

    /* renamed from: a */
    public final HashMap f47463a = new HashMap();

    /* renamed from: b */
    public final ArrayList f47464b = new ArrayList();

    /* renamed from: c */
    public final C7385a f47465c = new C7385a();

    /* renamed from: d */
    public C6885a f47466d = null;

    /* renamed from: e */
    public C6885a f47467e = null;

    /* renamed from: f */
    public C6885a f47468f = null;

    /* renamed from: g */
    public C6885a f47469g = null;

    /* renamed from: h */
    public C6792C1 f47470h = null;

    static {
        HashMap hashMap = new HashMap();
        f47462i = hashMap;
        hashMap.put("boolean", Boolean.class);
        hashMap.put("char", Character.class);
        hashMap.put("byte", Byte.class);
        hashMap.put("short", Short.class);
        hashMap.put(C5626m.f40487w, Integer.class);
        hashMap.put(Constants.LONG, Long.class);
        hashMap.put("float", Float.class);
        hashMap.put("double", Double.class);
    }

    /* renamed from: a */
    public final void m30523a() {
        C7385a c7385a = this.f47465c;
        c7385a.m31259c();
        try {
            Iterator it = this.f47463a.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (entry.getKey() != null && ((String) entry.getKey()).startsWith("sentry:")) {
                }
                it.remove();
            }
            c7385a.close();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: b */
    public final Object m30524b(String str) {
        C7385a c7385a = this.f47465c;
        c7385a.m31259c();
        try {
            Object obj = this.f47463a.get(str);
            c7385a.close();
            return obj;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: c */
    public final Object m30525c(Class cls, String str) {
        C7385a c7385a = this.f47465c;
        c7385a.m31259c();
        try {
            Object obj = this.f47463a.get(str);
            if (cls.isInstance(obj)) {
                c7385a.close();
                return obj;
            }
            Class cls2 = (Class) f47462i.get(cls.getCanonicalName());
            if (obj != null && cls.isPrimitive() && cls2 != null) {
                if (cls2.isInstance(obj)) {
                    c7385a.close();
                    return obj;
                }
            }
            c7385a.close();
            return null;
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* renamed from: d */
    public final void m30526d(Object obj, String str) {
        C7385a c7385a = this.f47465c;
        c7385a.m31259c();
        try {
            this.f47463a.put(str, obj);
            c7385a.close();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
