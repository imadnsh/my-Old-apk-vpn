package p000;

import android.os.Trace;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class D11 implements Iterable, InterfaceC13687wE0 {

    /* renamed from: a */
    public final WeakReference f2360a;

    /* renamed from: b */
    public final LinkedHashMap f2361b = new LinkedHashMap();

    /* renamed from: c */
    public final ArrayList f2362c = new ArrayList();

    /* renamed from: d */
    public boolean f2363d;

    public D11(WeakReference weakReference) {
        this.f2360a = weakReference;
    }

    /* renamed from: a */
    public final boolean m1433a(A20 a20, Object obj, C9147Jd1 c9147Jd1) {
        synchronized (this) {
            if (this.f2363d) {
                return false;
            }
            this.f2362c.add(new C11(a20, obj, c9147Jd1));
            return true;
        }
    }

    /* renamed from: b */
    public final C13650w11 m1434b(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        return (C13650w11) this.f2361b.get(str);
    }

    /* renamed from: d */
    public final void m1435d(A20 a20) {
        if (m1433a(a20, null, null)) {
            return;
        }
        Iterator it = iterator();
        while (it.hasNext()) {
            ((C13650w11) it.next()).m35299c(a20);
        }
    }

    /* renamed from: f */
    public final void m1436f() {
        Iterator it = iterator();
        while (it.hasNext()) {
            ((C13650w11) it.next()).m35299c(A20.f14a);
        }
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            ((C13650w11) it2.next()).f59470b.getClass();
        }
        synchronized (this) {
            this.f2363d = true;
        }
        synchronized (this) {
            try {
                Iterator it3 = this.f2362c.iterator();
                while (it3.hasNext()) {
                    C11 c11 = (C11) it3.next();
                    Iterator it4 = iterator();
                    while (it4.hasNext()) {
                        C13650w11 c13650w11 = (C13650w11) it4.next();
                        A20 a20 = c11.f1538a;
                        AbstractC10379bz0.m10865q(c13650w11, "moduleHolder");
                        Object obj = c11.f1539b;
                        if (obj != null && c11.f1540c != null) {
                        } else if (obj != null) {
                        } else {
                            c13650w11.m35299c(a20);
                        }
                    }
                }
                this.f2362c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f2361b.values().iterator();
    }

    /* renamed from: j */
    public final void m1437j(AbstractC12180n11 abstractC12180n11) {
        AbstractC13263th0.m34717h("[ExpoModulesCore] " + AbstractC9327Mm1.m4811r("ModuleRegistry.register(", ")", abstractC12180n11.getClass()));
        try {
            Object obj = this.f2360a.get();
            if (obj == null) {
                throw new IllegalArgumentException("Cannot create a module for invalid runtime context.");
            }
            abstractC12180n11.f52875a = (C12722qK1) obj;
            C13650w11 c13650w11 = new C13650w11(abstractC12180n11);
            AbstractC13019s81.m34078U(new C6733i2(c13650w11, 26));
            this.f2361b.put(c13650w11.f59470b.f55264a, c13650w11);
        } finally {
            Trace.endSection();
        }
    }
}
