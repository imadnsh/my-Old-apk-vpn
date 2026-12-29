package p000;

import javax.inject.Provider;

/* renamed from: vV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8306vV implements Provider {

    /* renamed from: c */
    public static final Object f59083c = new Object();

    /* renamed from: a */
    public volatile C50 f59084a;

    /* renamed from: b */
    public volatile Object f59085b;

    /* renamed from: a */
    public static Provider m35141a(C50 c50) {
        if (c50 instanceof C8306vV) {
            return c50;
        }
        C8306vV c8306vV = new C8306vV();
        c8306vV.f59085b = f59083c;
        c8306vV.f59084a = c50;
        return c8306vV;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        Object obj;
        Object obj2 = this.f59085b;
        Object obj3 = f59083c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f59085b;
                if (obj == obj3) {
                    obj = this.f59084a.get();
                    Object obj4 = this.f59085b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f59085b = obj;
                    this.f59084a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
