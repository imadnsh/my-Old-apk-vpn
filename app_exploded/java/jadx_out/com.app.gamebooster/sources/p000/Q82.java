package p000;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.p003ui.platform.AndroidComposeView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Q82 implements InterfaceC9763Uo1 {

    /* renamed from: a */
    public final View f12262a;

    /* renamed from: b */
    public final C7473jU f12263b;

    /* renamed from: c */
    public final ExecutorC8221uC f12264c;

    /* renamed from: d */
    public boolean f12265d;

    /* renamed from: e */
    public Function1 f12266e;

    /* renamed from: f */
    public Function1 f12267f;

    /* renamed from: g */
    public B82 f12268g;

    /* renamed from: h */
    public C10038Zr0 f12269h;

    /* renamed from: i */
    public final ArrayList f12270i;

    /* renamed from: j */
    public final Object f12271j;

    /* renamed from: k */
    public Rect f12272k;

    /* renamed from: l */
    public final C1742aI f12273l;

    /* renamed from: m */
    public final X31 f12274m;

    /* renamed from: n */
    public RunnableC10740eA1 f12275n;

    public Q82(View view, AndroidComposeView androidComposeView) {
        C7473jU c7473jU = new C7473jU(view);
        ExecutorC8221uC executorC8221uC = new ExecutorC8221uC(Choreographer.getInstance(), 3);
        this.f12262a = view;
        this.f12263b = c7473jU;
        this.f12264c = executorC8221uC;
        this.f12266e = C9267Lj1.f8862z;
        this.f12267f = C9267Lj1.f8836A;
        this.f12268g = new B82("", C13512v92.f58875b, 4);
        this.f12269h = C10038Zr0.f19642g;
        this.f12270i = new ArrayList();
        this.f12271j = AbstractC13019s81.m34079V(OM0.f10863c, new C7684ma(this, 28));
        this.f12273l = new C1742aI(androidComposeView, c7473jU);
        this.f12274m = new X31(new P82[16]);
    }

    @Override // p000.InterfaceC9763Uo1
    /* renamed from: a */
    public final void mo5915a(B82 b82, C10038Zr0 c10038Zr0, C0567Ib c0567Ib, C7459jG c7459jG) {
        this.f12265d = true;
        this.f12268g = b82;
        this.f12269h = c10038Zr0;
        this.f12266e = c0567Ib;
        this.f12267f = c7459jG;
        m5923i(P82.f11362a);
    }

    @Override // p000.InterfaceC9763Uo1
    /* renamed from: b */
    public final void mo5916b() {
        m5923i(P82.f11362a);
    }

    @Override // p000.InterfaceC9763Uo1
    /* renamed from: c */
    public final void mo5917c() {
        this.f12265d = false;
        this.f12266e = C9267Lj1.f8837B;
        this.f12267f = C9267Lj1.f8838C;
        this.f12272k = null;
        m5923i(P82.f11363b);
    }

    /* JADX WARN: Type inference failed for: r14v14, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r14v22, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC9763Uo1
    /* renamed from: d */
    public final void mo5918d(B82 b82, B82 b822) {
        boolean z = (C13512v92.m35087b(this.f12268g.f883b, b822.f883b) && AbstractC10379bz0.m10859k(this.f12268g.f884c, b822.f884c)) ? false : true;
        this.f12268g = b822;
        int size = this.f12270i.size();
        for (int i = 0; i < size; i++) {
            ZD1 zd1 = (ZD1) ((WeakReference) this.f12270i.get(i)).get();
            if (zd1 != null) {
                zd1.f19106d = b822;
            }
        }
        C1742aI c1742aI = this.f12273l;
        synchronized (c1742aI.f19928c) {
            c1742aI.f19935j = null;
            c1742aI.f19937l = null;
            c1742aI.f19936k = null;
            c1742aI.f19938m = C6734i3.f46796J;
            c1742aI.f19939n = null;
            c1742aI.f19940o = null;
        }
        if (AbstractC10379bz0.m10859k(b82, b822)) {
            if (z) {
                C7473jU c7473jU = this.f12263b;
                int m35091f = C13512v92.m35091f(b822.f883b);
                int m35090e = C13512v92.m35090e(b822.f883b);
                C13512v92 c13512v92 = this.f12268g.f884c;
                int m35091f2 = c13512v92 != null ? C13512v92.m35091f(c13512v92.f58877a) : -1;
                C13512v92 c13512v922 = this.f12268g.f884c;
                ((InputMethodManager) c7473jU.f50021c.getValue()).updateSelection((View) c7473jU.f50020b, m35091f, m35090e, m35091f2, c13512v922 != null ? C13512v92.m35090e(c13512v922.f58877a) : -1);
                return;
            }
            return;
        }
        if (b82 != null && (!AbstractC10379bz0.m10859k(b82.f882a.f59823b, b822.f882a.f59823b) || (C13512v92.m35087b(b82.f883b, b822.f883b) && !AbstractC10379bz0.m10859k(b82.f884c, b822.f884c)))) {
            C7473jU c7473jU2 = this.f12263b;
            ((InputMethodManager) c7473jU2.f50021c.getValue()).restartInput((View) c7473jU2.f50020b);
            return;
        }
        int size2 = this.f12270i.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ZD1 zd12 = (ZD1) ((WeakReference) this.f12270i.get(i2)).get();
            if (zd12 != null) {
                B82 b823 = this.f12268g;
                C7473jU c7473jU3 = this.f12263b;
                if (zd12.f19110h) {
                    zd12.f19106d = b823;
                    if (zd12.f19108f) {
                        ((InputMethodManager) c7473jU3.f50021c.getValue()).updateExtractedText((View) c7473jU3.f50020b, zd12.f19107e, Y51.m8415V(b823));
                    }
                    C13512v92 c13512v923 = b823.f884c;
                    long j = b823.f883b;
                    int m35091f3 = c13512v923 != null ? C13512v92.m35091f(c13512v923.f58877a) : -1;
                    C13512v92 c13512v924 = b823.f884c;
                    ((InputMethodManager) c7473jU3.f50021c.getValue()).updateSelection((View) c7473jU3.f50020b, C13512v92.m35091f(j), C13512v92.m35090e(j), m35091f3, c13512v924 != null ? C13512v92.m35090e(c13512v924.f58877a) : -1);
                }
            }
        }
    }

    @Override // p000.InterfaceC9763Uo1
    /* renamed from: e */
    public final void mo5919e() {
        m5923i(P82.f11365d);
    }

    @Override // p000.InterfaceC9763Uo1
    /* renamed from: f */
    public final void mo5920f(C11403iE1 c11403iE1) {
        Rect rect;
        this.f12272k = new Rect(C10987fk0.m29576l0(c11403iE1.f47005a), C10987fk0.m29576l0(c11403iE1.f47006b), C10987fk0.m29576l0(c11403iE1.f47007c), C10987fk0.m29576l0(c11403iE1.f47008d));
        if (!this.f12270i.isEmpty() || (rect = this.f12272k) == null) {
            return;
        }
        this.f12262a.requestRectangleOnScreen(new Rect(rect));
    }

    @Override // p000.InterfaceC9763Uo1
    /* renamed from: g */
    public final void mo5921g() {
        m5923i(P82.f11364c);
    }

    @Override // p000.InterfaceC9763Uo1
    /* renamed from: h */
    public final void mo5922h(B82 b82, InterfaceC13578vd1 interfaceC13578vd1, C10738e92 c10738e92, J72 j72, C11403iE1 c11403iE1, C11403iE1 c11403iE12) {
        C1742aI c1742aI = this.f12273l;
        synchronized (c1742aI.f19928c) {
            try {
                c1742aI.f19935j = b82;
                c1742aI.f19937l = interfaceC13578vd1;
                c1742aI.f19936k = c10738e92;
                c1742aI.f19938m = j72;
                c1742aI.f19939n = c11403iE1;
                c1742aI.f19940o = c11403iE12;
                if (!c1742aI.f19930e) {
                    if (c1742aI.f19929d) {
                    }
                }
                c1742aI.m9237a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: i */
    public final void m5923i(P82 p82) {
        this.f12274m.m8107b(p82);
        if (this.f12275n == null) {
            RunnableC10740eA1 runnableC10740eA1 = new RunnableC10740eA1(this, 24);
            this.f12264c.execute(runnableC10740eA1);
            this.f12275n = runnableC10740eA1;
        }
    }
}
