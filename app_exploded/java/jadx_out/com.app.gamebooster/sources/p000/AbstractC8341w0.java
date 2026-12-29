package p000;

import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: w0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8341w0 implements InterfaceC1623YW, InterfaceC8436xQ {

    /* renamed from: q */
    public static final Map f59441q = C13133ss0.m34448a("component_tag", "drawee");

    /* renamed from: r */
    public static final Map f59442r = C13133ss0.m34449b("origin", "memory_bitmap", "origin_sub", "shortcut");

    /* renamed from: s */
    public static final Class f59443s = AbstractC8341w0.class;

    /* renamed from: a */
    public final C1757aX f59444a;

    /* renamed from: b */
    public final C8500yQ f59445b;

    /* renamed from: c */
    public final Executor f59446c;

    /* renamed from: d */
    public InterfaceC0545IF f59447d;

    /* renamed from: e */
    public final C8658Ac0 f59448e;

    /* renamed from: f */
    public C10014Zf0 f59449f;

    /* renamed from: g */
    public C1746aM f59450g;

    /* renamed from: h */
    public String f59451h;

    /* renamed from: i */
    public Object f59452i;

    /* renamed from: j */
    public boolean f59453j;

    /* renamed from: k */
    public boolean f59454k;

    /* renamed from: l */
    public boolean f59455l;

    /* renamed from: m */
    public InterfaceC0890NJ f59456m;

    /* renamed from: n */
    public Object f59457n;

    /* renamed from: o */
    public boolean f59458o;

    /* renamed from: p */
    public Drawable f59459p;

    public AbstractC8341w0(C8500yQ c8500yQ, Executor executor) {
        this.f59444a = C1757aX.f20113c ? new C1757aX() : C1757aX.f20112b;
        this.f59448e = new C8658Ac0();
        this.f59458o = true;
        this.f59445b = c8500yQ;
        this.f59446c = executor;
        m35264f(null, null);
    }

    /* renamed from: a */
    public final void m35261a(InterfaceC0545IF interfaceC0545IF) {
        interfaceC0545IF.getClass();
        InterfaceC0545IF interfaceC0545IF2 = this.f59447d;
        if (interfaceC0545IF2 instanceof C8274v0) {
            ((C8274v0) interfaceC0545IF2).m696b(interfaceC0545IF);
            return;
        }
        if (interfaceC0545IF2 == null) {
            this.f59447d = interfaceC0545IF;
            return;
        }
        AbstractC12602pe0.m33331F();
        C8274v0 c8274v0 = new C8274v0();
        c8274v0.m696b(interfaceC0545IF2);
        c8274v0.m696b(interfaceC0545IF);
        AbstractC12602pe0.m33331F();
        this.f59447d = c8274v0;
    }

    /* renamed from: b */
    public abstract Drawable mo10465b(Object obj);

    /* renamed from: c */
    public final InterfaceC0545IF m35262c() {
        InterfaceC0545IF interfaceC0545IF = this.f59447d;
        return interfaceC0545IF == null ? C7630lm.f51796a : interfaceC0545IF;
    }

    /* renamed from: d */
    public abstract C11660jr0 mo10466d(Object obj);

    /* renamed from: e */
    public final C10014Zf0 m35263e() {
        C10014Zf0 c10014Zf0 = this.f59449f;
        if (c10014Zf0 != null) {
            return c10014Zf0;
        }
        throw new IllegalStateException("mSettableDraweeHierarchy is null; Caller context: " + this.f59452i);
    }

    /* renamed from: f */
    public final synchronized void m35264f(Object obj, String str) {
        C8500yQ c8500yQ;
        try {
            AbstractC12602pe0.m33331F();
            this.f59444a.m9276a(EnumC1690ZW.f19314f);
            if (!this.f59458o && (c8500yQ = this.f59445b) != null) {
                c8500yQ.m36084b(this);
            }
            this.f59453j = false;
            m35272n();
            InterfaceC0545IF interfaceC0545IF = this.f59447d;
            if (interfaceC0545IF instanceof C8274v0) {
                C8274v0 c8274v0 = (C8274v0) interfaceC0545IF;
                synchronized (c8274v0) {
                    c8274v0.f1174a.clear();
                }
            } else {
                this.f59447d = null;
            }
            C10014Zf0 c10014Zf0 = this.f59449f;
            if (c10014Zf0 != null) {
                c10014Zf0.f19476f.mo1921u(c10014Zf0.f19471a);
                c10014Zf0.m9031g();
                C14023yJ1 c14023yJ1 = this.f59449f.f19474d;
                c14023yJ1.f61023d = null;
                c14023yJ1.invalidateSelf();
                this.f59449f = null;
            }
            this.f59450g = null;
            if (AbstractC13498v50.f58836a.m7861m(2)) {
                AbstractC13498v50.m35068n(f59443s, "controller %x %s -> %s: initialize", Integer.valueOf(System.identityHashCode(this)), this.f59451h, str);
            }
            this.f59451h = str;
            this.f59452i = obj;
            AbstractC12602pe0.m33331F();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: g */
    public final boolean m35265g(String str, InterfaceC0890NJ interfaceC0890NJ) {
        if (interfaceC0890NJ == null && this.f59456m == null) {
            return true;
        }
        return str.equals(this.f59451h) && interfaceC0890NJ == this.f59456m && this.f59454k;
    }

    /* renamed from: h */
    public final void m35266h(String str, Throwable th) {
        if (AbstractC13498v50.f58836a.m7861m(2)) {
            Integer valueOf = Integer.valueOf(System.identityHashCode(this));
            String str2 = this.f59451h;
            if (AbstractC13498v50.f58836a.m7861m(2)) {
                W81.m7858n(2, f59443s.getSimpleName(), String.format(null, "controller %x %s: %s: failure: %s", valueOf, str2, str, th));
            }
        }
    }

    /* renamed from: i */
    public final void m35267i(Object obj, String str) {
        if (AbstractC13498v50.f58836a.m7861m(2)) {
            Integer valueOf = Integer.valueOf(System.identityHashCode(this));
            String str2 = this.f59451h;
            String simpleName = obj != null ? obj.getClass().getSimpleName() : "<null>";
            C0025AN c0025an = (C0025AN) obj;
            Object[] objArr = {valueOf, str2, str, simpleName, Integer.valueOf((c0025an == null || !c0025an.m166A()) ? 0 : System.identityHashCode(c0025an.f206b.m642a()))};
            if (AbstractC13498v50.f58836a.m7861m(2)) {
                W81.m7858n(2, f59443s.getSimpleName(), String.format(null, "controller %x %s: %s: image: %s %x", objArr));
            }
        }
    }

    /* renamed from: j */
    public final Q71 m35268j() {
        C10014Zf0 c10014Zf0 = this.f59449f;
        if (c10014Zf0 != null) {
            String.valueOf(!(c10014Zf0.m9029e(2) instanceof TL1) ? null : c10014Zf0.m9030f(2).f14661d);
            if (c10014Zf0.m9029e(2) instanceof TL1) {
                c10014Zf0.m9030f(2).getClass();
            }
        }
        C10014Zf0 c10014Zf02 = this.f59449f;
        Rect bounds = c10014Zf02 != null ? c10014Zf02.f19474d.getBounds() : null;
        Object obj = this.f59452i;
        AbstractC10379bz0.m10865q(f59441q, "componentAttribution");
        AbstractC10379bz0.m10865q(f59442r, "shortcutAttribution");
        Q71 q71 = new Q71();
        if (bounds != null) {
            bounds.width();
            bounds.height();
        }
        q71.f12243a = obj;
        return q71;
    }

    /* renamed from: k */
    public final void m35269k(String str, InterfaceC0890NJ interfaceC0890NJ, Throwable th, boolean z) {
        AbstractC12602pe0.m33331F();
        if (!m35265g(str, interfaceC0890NJ)) {
            m35266h("ignore_old_datasource @ onFailure", th);
            interfaceC0890NJ.close();
            AbstractC12602pe0.m33331F();
            return;
        }
        this.f59444a.m9276a(z ? EnumC1690ZW.f19321m : EnumC1690ZW.f19322n);
        C8658Ac0 c8658Ac0 = this.f59448e;
        if (z) {
            m35266h("final_failed @ onFailure", th);
            this.f59456m = null;
            this.f59455l = true;
            C10014Zf0 c10014Zf0 = this.f59449f;
            if (c10014Zf0 != null) {
                K50 k50 = c10014Zf0.f19475e;
                k50.f7625r++;
                c10014Zf0.m9027c();
                if (k50.m3961d(5) != null) {
                    c10014Zf0.m9026b(5);
                } else {
                    c10014Zf0.m9026b(1);
                }
                k50.m3959a();
            }
            Q71 m35268j = m35268j();
            m35262c().mo697c(this.f59451h, th);
            c8658Ac0.m227a(this.f59451h, th, m35268j);
        } else {
            m35266h("intermediate_failed @ onFailure", th);
            m35262c().mo702p(this.f59451h, th);
            c8658Ac0.m229c(this.f59451h);
        }
        AbstractC12602pe0.m33331F();
    }

    /* renamed from: l */
    public final void m35270l(String str, InterfaceC0890NJ interfaceC0890NJ, Object obj, float f, boolean z, boolean z2, boolean z3) {
        try {
            AbstractC12602pe0.m33331F();
            if (!m35265g(str, interfaceC0890NJ)) {
                m35267i(obj, "ignore_old_datasource @ onNewResult");
                C0025AN.m164h((C0025AN) obj);
                interfaceC0890NJ.close();
                AbstractC12602pe0.m33331F();
                return;
            }
            this.f59444a.m9276a(z ? EnumC1690ZW.f19319k : EnumC1690ZW.f19320l);
            try {
                Drawable mo10465b = mo10465b(obj);
                Object obj2 = this.f59457n;
                Object obj3 = this.f59459p;
                this.f59457n = obj;
                this.f59459p = mo10465b;
                try {
                    if (z) {
                        m35267i(obj, "set_final_result @ onNewResult");
                        this.f59456m = null;
                        m35263e().m9032h(mo10465b, 1.0f, z2);
                        m35274p(str, obj, interfaceC0890NJ);
                    } else if (z3) {
                        m35267i(obj, "set_temporary_result @ onNewResult");
                        m35263e().m9032h(mo10465b, 1.0f, z2);
                        m35274p(str, obj, interfaceC0890NJ);
                    } else {
                        m35267i(obj, "set_intermediate_result @ onNewResult");
                        m35263e().m9032h(mo10465b, f, z2);
                        C11660jr0 mo10466d = mo10466d(obj);
                        m35262c().mo695a(mo10466d, str);
                        this.f59448e.m230d(mo10466d, str);
                    }
                    if (obj3 != null && obj3 != mo10465b && (obj3 instanceof InterfaceC1558XW)) {
                        ((InterfaceC1558XW) obj3).mo8220a();
                    }
                    if (obj2 != null && obj2 != obj) {
                        m35267i(obj2, "release_previous_result @ onNewResult");
                        C0025AN.m164h((C0025AN) obj2);
                    }
                    AbstractC12602pe0.m33331F();
                } catch (Throwable th) {
                    if (obj3 != null && obj3 != mo10465b && (obj3 instanceof InterfaceC1558XW)) {
                        ((InterfaceC1558XW) obj3).mo8220a();
                    }
                    if (obj2 != null && obj2 != obj) {
                        m35267i(obj2, "release_previous_result @ onNewResult");
                        C0025AN.m164h((C0025AN) obj2);
                    }
                    throw th;
                }
            } catch (Exception e) {
                m35267i(obj, "drawable_failed @ onNewResult");
                C0025AN.m164h((C0025AN) obj);
                m35269k(str, interfaceC0890NJ, e, z);
                AbstractC12602pe0.m33331F();
            }
        } catch (Throwable th2) {
            AbstractC12602pe0.m33331F();
            throw th2;
        }
    }

    /* renamed from: m */
    public final void m35271m() {
        this.f59444a.m9276a(EnumC1690ZW.f19317i);
        C10014Zf0 c10014Zf0 = this.f59449f;
        if (c10014Zf0 != null) {
            c10014Zf0.f19476f.mo1921u(c10014Zf0.f19471a);
            c10014Zf0.m9031g();
        }
        m35272n();
    }

    /* renamed from: n */
    public final void m35272n() {
        boolean z = this.f59454k;
        this.f59454k = false;
        this.f59455l = false;
        InterfaceC0890NJ interfaceC0890NJ = this.f59456m;
        if (interfaceC0890NJ != null) {
            interfaceC0890NJ.close();
            this.f59456m = null;
        }
        Object obj = this.f59459p;
        if (obj != null && (obj instanceof InterfaceC1558XW)) {
            ((InterfaceC1558XW) obj).mo8220a();
        }
        this.f59459p = null;
        Object obj2 = this.f59457n;
        if (obj2 != null) {
            mo10466d(obj2);
            m35267i(this.f59457n, "release");
            C0025AN.m164h((C0025AN) this.f59457n);
            this.f59457n = null;
        }
        if (z) {
            m35262c().mo698d(this.f59451h);
            String str = this.f59451h;
            this.f59448e.m231e(m35268j(), str);
        }
    }

    /* renamed from: o */
    public final void m35273o(InterfaceC0890NJ interfaceC0890NJ, C11660jr0 c11660jr0) {
        m35262c().mo701l(this.f59452i, this.f59451h);
        this.f59448e.m232f(this.f59451h, this.f59452i, m35268j());
    }

    /* renamed from: p */
    public final void m35274p(String str, Object obj, InterfaceC0890NJ interfaceC0890NJ) {
        C11660jr0 mo10466d = mo10466d(obj);
        InterfaceC0545IF m35262c = m35262c();
        Object obj2 = this.f59459p;
        m35262c.mo700j(str, mo10466d, obj2 instanceof Animatable ? (Animatable) obj2 : null);
        this.f59448e.m228b(str, mo10466d, m35268j());
    }

    public String toString() {
        C7473jU m1094j0 = C90.m1094j0(this);
        m1094j0.m31523e("isAttached", this.f59453j);
        m1094j0.m31523e("isRequestSubmitted", this.f59454k);
        m1094j0.m31523e("hasFetchFailed", this.f59455l);
        C0025AN c0025an = (C0025AN) this.f59457n;
        m1094j0.m31522d((c0025an == null || !c0025an.m166A()) ? 0 : System.identityHashCode(c0025an.f206b.m642a()), "fetchedImage");
        m1094j0.m31524f(this.f59444a.f20114a.toString(), "events");
        return m1094j0.toString();
    }
}
