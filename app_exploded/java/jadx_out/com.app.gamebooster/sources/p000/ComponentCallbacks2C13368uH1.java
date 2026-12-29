package p000;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Looper;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C2920a;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: uH1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ComponentCallbacks2C13368uH1 implements ComponentCallbacks2, VN0 {

    /* renamed from: k */
    public static final C13857xH1 f58335k;

    /* renamed from: a */
    public final ComponentCallbacks2C2920a f58336a;

    /* renamed from: b */
    public final Context f58337b;

    /* renamed from: c */
    public final GN0 f58338c;

    /* renamed from: d */
    public final C11437iV1 f58339d;

    /* renamed from: e */
    public final InterfaceC13694wH1 f58340e;

    /* renamed from: f */
    public final C11870l62 f58341f;

    /* renamed from: g */
    public final RunnableC1464W3 f58342g;

    /* renamed from: h */
    public final InterfaceC8555zD f58343h;

    /* renamed from: i */
    public final CopyOnWriteArrayList f58344i;

    /* renamed from: j */
    public final C13857xH1 f58345j;

    static {
        C13857xH1 c13857xH1 = (C13857xH1) new C13857xH1().m3891c(Bitmap.class);
        c13857xH1.f7414l = true;
        f58335k = c13857xH1;
        ((C13857xH1) new C13857xH1().m3891c(C13260tg0.class)).f7414l = true;
    }

    public ComponentCallbacks2C13368uH1(ComponentCallbacks2C2920a componentCallbacks2C2920a, GN0 gn0, InterfaceC13694wH1 interfaceC13694wH1, Context context) {
        C13857xH1 c13857xH1;
        C11437iV1 c11437iV1 = new C11437iV1();
        U81 u81 = componentCallbacks2C2920a.f26590f;
        this.f58341f = new C11870l62();
        RunnableC1464W3 runnableC1464W3 = new RunnableC1464W3(this, 26);
        this.f58342g = runnableC1464W3;
        this.f58336a = componentCallbacks2C2920a;
        this.f58338c = gn0;
        this.f58340e = interfaceC13694wH1;
        this.f58339d = c11437iV1;
        this.f58337b = context;
        Context applicationContext = context.getApplicationContext();
        C13205tH1 c13205tH1 = new C13205tH1(this, c11437iV1);
        u81.getClass();
        boolean z = AbstractC6490eM.m29076n(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0;
        if (Log.isLoggable("ConnectivityMonitor", 3)) {
            Log.d("ConnectivityMonitor", z ? "ACCESS_NETWORK_STATE permission granted, registering connectivity monitor" : "ACCESS_NETWORK_STATE permission missing, cannot register connectivity monitor");
        }
        InterfaceC8555zD c0224dn = z ? new C0224DN(applicationContext, c13205tH1) : new C12760qc1();
        this.f58343h = c0224dn;
        synchronized (componentCallbacks2C2920a.f26591g) {
            if (componentCallbacks2C2920a.f26591g.contains(this)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            componentCallbacks2C2920a.f26591g.add(this);
        }
        char[] cArr = AbstractC10992fl2.f45181a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            gn0.mo2571i(this);
        } else {
            AbstractC10992fl2.m29628f().post(runnableC1464W3);
        }
        gn0.mo2571i(c0224dn);
        this.f58344i = new CopyOnWriteArrayList(componentCallbacks2C2920a.f26587c.f59277e);
        C13589vh0 c13589vh0 = componentCallbacks2C2920a.f26587c;
        synchronized (c13589vh0) {
            try {
                if (c13589vh0.f59282j == null) {
                    c13589vh0.f59276d.getClass();
                    C13857xH1 c13857xH12 = new C13857xH1();
                    c13857xH12.f7414l = true;
                    c13589vh0.f59282j = c13857xH12;
                }
                c13857xH1 = c13589vh0.f59282j;
            } finally {
            }
        }
        synchronized (this) {
            C13857xH1 c13857xH13 = (C13857xH1) c13857xH1.clone();
            if (c13857xH13.f7414l && !c13857xH13.f7415m) {
                throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
            }
            c13857xH13.f7415m = true;
            c13857xH13.f7414l = true;
            this.f58345j = c13857xH13;
        }
    }

    /* renamed from: i */
    public final void m34870i(InterfaceC11218h62 interfaceC11218h62) {
        if (interfaceC11218h62 == null) {
            return;
        }
        boolean m34874m = m34874m(interfaceC11218h62);
        InterfaceC11572jH1 mo1394a = interfaceC11218h62.mo1394a();
        if (m34874m) {
            return;
        }
        ComponentCallbacks2C2920a componentCallbacks2C2920a = this.f58336a;
        synchronized (componentCallbacks2C2920a.f26591g) {
            try {
                Iterator it = componentCallbacks2C2920a.f26591g.iterator();
                while (it.hasNext()) {
                    if (((ComponentCallbacks2C13368uH1) it.next()).m34874m(interfaceC11218h62)) {
                        return;
                    }
                }
                if (mo1394a != null) {
                    interfaceC11218h62.mo1400g(null);
                    mo1394a.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: j */
    public final synchronized void m34871j() {
        try {
            Iterator it = AbstractC10992fl2.m29627e(this.f58341f.f51370a).iterator();
            while (it.hasNext()) {
                m34870i((InterfaceC11218h62) it.next());
            }
            this.f58341f.f51370a.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: k */
    public final synchronized void m34872k() {
        C11437iV1 c11437iV1 = this.f58339d;
        c11437iV1.f47147b = true;
        Iterator it = AbstractC10992fl2.m29627e((Set) c11437iV1.f47148c).iterator();
        while (it.hasNext()) {
            InterfaceC11572jH1 interfaceC11572jH1 = (InterfaceC11572jH1) it.next();
            if (interfaceC11572jH1.isRunning()) {
                interfaceC11572jH1.pause();
                ((HashSet) c11437iV1.f47149d).add(interfaceC11572jH1);
            }
        }
    }

    /* renamed from: l */
    public final synchronized void m34873l() {
        C11437iV1 c11437iV1 = this.f58339d;
        c11437iV1.f47147b = false;
        Iterator it = AbstractC10992fl2.m29627e((Set) c11437iV1.f47148c).iterator();
        while (it.hasNext()) {
            InterfaceC11572jH1 interfaceC11572jH1 = (InterfaceC11572jH1) it.next();
            if (!interfaceC11572jH1.mo1538b() && !interfaceC11572jH1.isRunning()) {
                interfaceC11572jH1.mo1546j();
            }
        }
        ((HashSet) c11437iV1.f47149d).clear();
    }

    /* renamed from: m */
    public final synchronized boolean m34874m(InterfaceC11218h62 interfaceC11218h62) {
        InterfaceC11572jH1 mo1394a = interfaceC11218h62.mo1394a();
        if (mo1394a == null) {
            return true;
        }
        if (!this.f58339d.m30299f(mo1394a)) {
            return false;
        }
        this.f58341f.f51370a.remove(interfaceC11218h62);
        interfaceC11218h62.mo1400g(null);
        return true;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // p000.VN0
    public final synchronized void onDestroy() {
        this.f58341f.onDestroy();
        m34871j();
        C11437iV1 c11437iV1 = this.f58339d;
        Iterator it = AbstractC10992fl2.m29627e((Set) c11437iV1.f47148c).iterator();
        while (it.hasNext()) {
            c11437iV1.m30299f((InterfaceC11572jH1) it.next());
        }
        ((HashSet) c11437iV1.f47149d).clear();
        this.f58338c.mo2572n(this);
        this.f58338c.mo2572n(this.f58343h);
        AbstractC10992fl2.m29628f().removeCallbacks(this.f58342g);
        ComponentCallbacks2C2920a componentCallbacks2C2920a = this.f58336a;
        synchronized (componentCallbacks2C2920a.f26591g) {
            if (!componentCallbacks2C2920a.f26591g.contains(this)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            componentCallbacks2C2920a.f26591g.remove(this);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // p000.VN0
    public final synchronized void onStart() {
        m34873l();
        this.f58341f.onStart();
    }

    @Override // p000.VN0
    public final synchronized void onStop() {
        this.f58341f.onStop();
        m34872k();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
    }

    public final synchronized String toString() {
        return super.toString() + "{tracker=" + this.f58339d + ", treeNode=" + this.f58340e + "}";
    }
}
