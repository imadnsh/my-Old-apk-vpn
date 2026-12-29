package p000;

import android.os.Looper;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class SP0 {

    /* renamed from: k */
    public static final Object f13858k = new Object();

    /* renamed from: a */
    public final Object f13859a = new Object();

    /* renamed from: b */
    public final C10928fL1 f13860b = new C10928fL1();

    /* renamed from: c */
    public int f13861c = 0;

    /* renamed from: d */
    public boolean f13862d;

    /* renamed from: e */
    public volatile Object f13863e;

    /* renamed from: f */
    public volatile Object f13864f;

    /* renamed from: g */
    public int f13865g;

    /* renamed from: h */
    public boolean f13866h;

    /* renamed from: i */
    public boolean f13867i;

    /* renamed from: j */
    public final RunnableC1464W3 f13868j;

    public SP0() {
        Object obj = f13858k;
        this.f13864f = obj;
        this.f13868j = new RunnableC1464W3(this, 22);
        this.f13863e = obj;
        this.f13865g = -1;
    }

    /* renamed from: a */
    public static void m6700a(String str) {
        C0373Fh.m2337e0().f4461p.getClass();
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(AbstractC8323vk.m35203n("Cannot invoke ", str, " on a background thread"));
        }
    }

    /* renamed from: b */
    public final void m6701b(RP0 rp0) {
        if (rp0.f13100b) {
            if (!rp0.mo5617d()) {
                rp0.m6379a(false);
                return;
            }
            int i = rp0.f13101c;
            int i2 = this.f13865g;
            if (i >= i2) {
                return;
            }
            rp0.f13101c = i2;
            rp0.f13099a.mo8266a(this.f13863e);
        }
    }

    /* renamed from: c */
    public final void m6702c(RP0 rp0) {
        if (this.f13866h) {
            this.f13867i = true;
            return;
        }
        this.f13866h = true;
        do {
            this.f13867i = false;
            if (rp0 != null) {
                m6701b(rp0);
                rp0 = null;
            } else {
                C10928fL1 c10928fL1 = this.f13860b;
                c10928fL1.getClass();
                C10602dL1 c10602dL1 = new C10602dL1(c10928fL1);
                c10928fL1.f44903c.put(c10602dL1, Boolean.FALSE);
                while (c10602dL1.hasNext()) {
                    m6701b((RP0) ((Map.Entry) c10602dL1.next()).getValue());
                    if (this.f13867i) {
                        break;
                    }
                }
            }
        } while (this.f13867i);
        this.f13866h = false;
    }

    /* renamed from: d */
    public final void m6703d(XN0 xn0, InterfaceC11945ld1 interfaceC11945ld1) {
        Object obj;
        m6700a("observe");
        if (((ZN0) xn0.getLifecycle()).f19234d == FN0.f4188a) {
            return;
        }
        QP0 qp0 = new QP0(this, xn0, interfaceC11945ld1);
        C10928fL1 c10928fL1 = this.f13860b;
        C10438cL1 mo5874a = c10928fL1.mo5874a(interfaceC11945ld1);
        if (mo5874a != null) {
            obj = mo5874a.f22430b;
        } else {
            C10438cL1 c10438cL1 = new C10438cL1(interfaceC11945ld1, qp0);
            c10928fL1.f44904d++;
            C10438cL1 c10438cL12 = c10928fL1.f44902b;
            if (c10438cL12 == null) {
                c10928fL1.f44901a = c10438cL1;
                c10928fL1.f44902b = c10438cL1;
            } else {
                c10438cL12.f22431c = c10438cL1;
                c10438cL1.f22432d = c10438cL12;
                c10928fL1.f44902b = c10438cL1;
            }
            obj = null;
        }
        RP0 rp0 = (RP0) obj;
        if (rp0 != null && !rp0.mo6014c(xn0)) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (rp0 != null) {
            return;
        }
        xn0.getLifecycle().mo3078a(qp0);
    }

    /* renamed from: e */
    public final void m6704e(InterfaceC11945ld1 interfaceC11945ld1) {
        Object obj;
        m6700a("observeForever");
        PP0 pp0 = new PP0(this, interfaceC11945ld1);
        C10928fL1 c10928fL1 = this.f13860b;
        C10438cL1 mo5874a = c10928fL1.mo5874a(interfaceC11945ld1);
        if (mo5874a != null) {
            obj = mo5874a.f22430b;
        } else {
            C10438cL1 c10438cL1 = new C10438cL1(interfaceC11945ld1, pp0);
            c10928fL1.f44904d++;
            C10438cL1 c10438cL12 = c10928fL1.f44902b;
            if (c10438cL12 == null) {
                c10928fL1.f44901a = c10438cL1;
                c10928fL1.f44902b = c10438cL1;
            } else {
                c10438cL12.f22431c = c10438cL1;
                c10438cL1.f22432d = c10438cL12;
                c10928fL1.f44902b = c10438cL1;
            }
            obj = null;
        }
        RP0 rp0 = (RP0) obj;
        if (rp0 instanceof QP0) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (rp0 != null) {
            return;
        }
        pp0.m6379a(true);
    }

    /* renamed from: f */
    public void mo6705f() {
    }

    /* renamed from: g */
    public void mo6706g() {
    }

    /* renamed from: h */
    public void mo6707h(InterfaceC11945ld1 interfaceC11945ld1) {
        m6700a("removeObserver");
        RP0 rp0 = (RP0) this.f13860b.mo5875b(interfaceC11945ld1);
        if (rp0 == null) {
            return;
        }
        rp0.mo6013b();
        rp0.m6379a(false);
    }

    /* renamed from: i */
    public abstract void mo6708i(Object obj);
}
