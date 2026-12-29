package p000;

import android.content.Context;
import android.os.Build;
import com.google.common.util.concurrent.ListenableFuture;
import io.sentry.android.core.AbstractC6925S;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

/* renamed from: wA0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13676wA0 implements AutoCloseable {

    /* renamed from: a */
    public final Object f59563a;

    /* renamed from: b */
    public final C13316ty2 f59564b;

    /* renamed from: c */
    public final CA0 f59565c;

    /* renamed from: d */
    public InterfaceC13317tz0 f59566d;

    public C13676wA0(CA0 ca0) {
        Object obj = new Object();
        this.f59563a = obj;
        this.f59564b = Build.VERSION.SDK_INT >= 30 ? new C13316ty2(new C1135Qy()) : new C13316ty2(new W81(15));
        this.f59565c = ca0;
        synchronized (obj) {
            this.f59566d = new C13154sz0("isolate not initialized", 0);
        }
    }

    /* renamed from: c */
    public static C13676wA0 m35327c(CA0 ca0, V81 v81) {
        C13676wA0 c13676wA0 = new C13676wA0(ca0);
        synchronized (c13676wA0.f59563a) {
            try {
                CA0 ca02 = c13676wA0.f59565c;
                ca02.getClass();
                InterfaceC9596Rm0 m1117g = c13676wA0.f59565c.m1117g(v81, ca02.f1685i.contains("JS_FEATURE_ISOLATE_CLIENT") ? new BinderC13513vA0(c13676wA0) : null);
                C1306Te c1306Te = new C1306Te();
                c1306Te.f14875c = new Object();
                c1306Te.f14877e = new HashSet();
                c1306Te.f14878f = new HashMap();
                c1306Te.f14874b = c13676wA0;
                c1306Te.f14876d = m1117g;
                c1306Te.f14873a = 20971520;
                c13676wA0.f59566d = c1306Te;
            } catch (Throwable th) {
                throw th;
            }
        }
        ((InterfaceC1199Ry) c13676wA0.f59564b.f58126a).mo6123a();
        return c13676wA0;
    }

    /* renamed from: e */
    public static C13676wA0 m35328e(CA0 ca0, String str) {
        C13676wA0 c13676wA0 = new C13676wA0(ca0);
        C0383Fr c0383Fr = new C0383Fr(2, str);
        synchronized (c13676wA0.f59563a) {
            c13676wA0.f59566d = new C13893xZ1(c0383Fr, 17);
        }
        ((InterfaceC1199Ry) c13676wA0.f59564b.f58126a).mo6123a();
        return c13676wA0;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f59563a) {
            this.f59566d.close();
            this.f59566d = new C13154sz0("isolate closed", 0);
        }
        CA0 ca0 = this.f59565c;
        synchronized (ca0.f1677a) {
            ca0.f1682f.remove(this);
        }
        ((InterfaceC1199Ry) this.f59564b.f58126a).close();
    }

    public final void finalize() {
        try {
            ((InterfaceC1199Ry) this.f59564b.f58126a).mo6124g();
            close();
        } finally {
            super.finalize();
        }
    }

    /* renamed from: g */
    public final ListenableFuture m35329g(String str) {
        ListenableFuture mo7039K;
        Objects.requireNonNull(str);
        synchronized (this.f59563a) {
            mo7039K = this.f59566d.mo7039K(str);
        }
        return mo7039K;
    }

    /* renamed from: h */
    public final boolean m35330h(C0383Fr c0383Fr) {
        synchronized (this.f59563a) {
            try {
                if (c0383Fr.f4553b == 3) {
                    AbstractC6925S.m30751h("JavaScriptIsolate", "isolate exceeded its heap memory limit - killing sandbox");
                    CA0 ca0 = this.f59565c;
                    Context context = ca0.f1681e;
                    BA0 ba0 = (BA0) ca0.f1680d.getAndSet(null);
                    if (ba0 != null) {
                        context.unbindService(ba0);
                    }
                    AbstractC6490eM.m29045N(context).execute(new RunnableC1027PP(ca0, 21));
                }
                InterfaceC13317tz0 interfaceC13317tz0 = this.f59566d;
                if (!interfaceC13317tz0.mo7041b()) {
                    return false;
                }
                this.f59566d = new C13893xZ1(c0383Fr, 17);
                interfaceC13317tz0.mo7055z(c0383Fr);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: i */
    public final C0383Fr m35331i() {
        synchronized (this.f59563a) {
            try {
                C0383Fr c0383Fr = new C0383Fr(2, "sandbox dead");
                if (m35330h(c0383Fr)) {
                    return c0383Fr;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
