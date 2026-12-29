package p000;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.app.gamebooster.MainApplication;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import io.sentry.android.core.AbstractC6925S;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class PA1 {

    /* renamed from: m */
    public static final PA1 f11386m = new PA1();

    /* renamed from: g */
    public HashMap f11393g;

    /* renamed from: h */
    public boolean f11394h;

    /* renamed from: i */
    public int f11395i;

    /* renamed from: j */
    public boolean f11396j;

    /* renamed from: l */
    public int f11398l;

    /* renamed from: a */
    public final Handler f11387a = new Handler(Looper.getMainLooper());

    /* renamed from: b */
    public final ArrayList f11388b = new ArrayList();

    /* renamed from: c */
    public final HashMap f11389c = new HashMap();

    /* renamed from: d */
    public WeakReference f11390d = new WeakReference(null);

    /* renamed from: e */
    public WeakReference f11391e = new WeakReference(null);

    /* renamed from: f */
    public WeakReference f11392f = new WeakReference(null);

    /* renamed from: k */
    public boolean f11397k = false;

    /* renamed from: a */
    public static void m5545a(PA1 pa1) {
        ArrayList arrayList;
        synchronized (pa1.f11389c) {
            try {
                arrayList = new ArrayList();
                Iterator it = new ArrayList(pa1.f11388b).iterator();
                while (it.hasNext()) {
                    NA1 na1 = (NA1) it.next();
                    if (pa1.f11389c.containsKey(na1.f9964a)) {
                        pa1.f11388b.remove(na1);
                        arrayList.add(na1);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            pa1.m5551g((NA1) it2.next());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* renamed from: f */
    public static ReactContext m5546f(ReactContext reactContext) {
        ?? applicationContext = reactContext != null ? reactContext.getApplicationContext() : AbstractC10075a61.f19816h;
        if (applicationContext != 0) {
            applicationContext = applicationContext.getApplicationContext();
        }
        ReactContext reactContext2 = null;
        if (!(applicationContext instanceof InterfaceC9675Sy1)) {
            return null;
        }
        InterfaceC9675Sy1 interfaceC9675Sy1 = (InterfaceC9675Sy1) applicationContext;
        try {
            reactContext2 = ((MainApplication) interfaceC9675Sy1).m16020a().m16219b();
            if (reactContext2 != null) {
                return reactContext2;
            }
        } catch (LinkageError | RuntimeException e) {
            Log.d("RNFB_EMITTER", "Failed to resolve current ReactContext via ReactHost", e);
        }
        try {
            VA1 va1 = ((MainApplication) interfaceC9675Sy1).f26607d;
            if (va1 != null && va1.m7291e()) {
                return va1.m7287a().m32602e();
            }
        } catch (LinkageError | RuntimeException e2) {
            Log.d("RNFB_EMITTER", "Failed to resolve current ReactContext via ReactNativeHost", e2);
        }
        return reactContext2;
    }

    /* renamed from: b */
    public final void m5547b(ReactContext reactContext, boolean z) {
        ReactContext reactContext2 = (ReactContext) this.f11390d.get();
        if (reactContext2 != reactContext) {
            Log.i("RNFB_EMITTER", "ReactContext changed: @" + System.identityHashCode(reactContext2) + " -> @" + System.identityHashCode(reactContext));
            this.f11390d = new WeakReference(reactContext);
            this.f11396j = false;
            if (z) {
                m5550e();
                this.f11397k = false;
                this.f11389c.clear();
                this.f11398l = 0;
            }
        }
    }

    /* renamed from: c */
    public final void m5548c(ReactApplicationContext reactApplicationContext) {
        ReactContext reactContext;
        ReactContext m5546f = m5546f(reactApplicationContext);
        synchronized (this.f11389c) {
            try {
                ReactContext reactContext2 = (ReactContext) this.f11390d.get();
                if (reactContext2 == null || reactContext2 == reactApplicationContext) {
                    if (reactContext2 != reactApplicationContext) {
                        m5547b(reactApplicationContext, false);
                        m5549d();
                    } else if (m5546f == reactApplicationContext && ((reactContext = (ReactContext) this.f11391e.get()) == null || reactContext == reactApplicationContext)) {
                        m5549d();
                    }
                } else {
                    if (m5546f == null) {
                        AbstractC6925S.m30769z("RNFB_EMITTER", "Ignoring attach of ReactContext@" + System.identityHashCode(reactApplicationContext) + " while host current is null; keeping @" + System.identityHashCode(reactContext2));
                        return;
                    }
                    ReactContext reactContext3 = (ReactContext) this.f11392f.get();
                    boolean z = true;
                    if (m5546f != reactApplicationContext) {
                        if (m5546f != reactContext2) {
                            AbstractC6925S.m30769z("RNFB_EMITTER", "Ignoring attach of non-current ReactContext@" + System.identityHashCode(reactApplicationContext) + ", current is @" + System.identityHashCode(m5546f));
                            return;
                        }
                        if (((ReactContext) this.f11391e.get()) == reactApplicationContext) {
                            z = false;
                        }
                        StringBuilder sb = new StringBuilder("Host still on @");
                        sb.append(System.identityHashCode(reactContext2));
                        sb.append("; pending attach of @");
                        sb.append(System.identityHashCode(reactApplicationContext));
                        sb.append(z ? "" : " (idempotent)");
                        Log.i("RNFB_EMITTER", sb.toString());
                        this.f11391e = new WeakReference(reactApplicationContext);
                        this.f11392f = new WeakReference(reactContext2);
                        if (z) {
                            if (this.f11393g == null) {
                                this.f11393g = new HashMap(this.f11389c);
                                this.f11394h = this.f11397k;
                                this.f11395i = this.f11398l;
                            }
                            this.f11397k = false;
                            this.f11389c.clear();
                            this.f11398l = 0;
                        }
                        this.f11387a.post(new OA1(this, 1));
                        return;
                    }
                    if (reactContext3 != null && reactContext3 == reactApplicationContext) {
                        AbstractC6925S.m30769z("RNFB_EMITTER", "Ignoring attach of host-lag ReactContext@" + System.identityHashCode(reactApplicationContext) + "; keeping live @" + System.identityHashCode(reactContext2));
                        return;
                    }
                    m5547b(reactApplicationContext, this.f11391e.get() != reactApplicationContext);
                    m5549d();
                    m5550e();
                }
                this.f11387a.post(new OA1(this, 0));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: d */
    public final void m5549d() {
        this.f11391e = new WeakReference(null);
        this.f11392f = new WeakReference(null);
    }

    /* renamed from: e */
    public final void m5550e() {
        this.f11393g = null;
        this.f11394h = false;
        this.f11395i = 0;
    }

    /* renamed from: g */
    public final void m5551g(NA1 na1) {
        this.f11387a.post(new RunnableC10383c01(24, this, na1));
    }

    /* renamed from: h */
    public final boolean m5552h(ReactContext reactContext) {
        ReactContext reactContext2 = (ReactContext) this.f11391e.get();
        if (reactContext2 == null || reactContext != reactContext2) {
            return false;
        }
        if (((ReactContext) this.f11390d.get()) == reactContext2) {
            m5549d();
            return false;
        }
        Log.i("RNFB_EMITTER", "Host caught up; attaching pending ReactContext@" + System.identityHashCode(reactContext2));
        m5547b(reactContext2, false);
        m5549d();
        m5550e();
        return true;
    }
}
