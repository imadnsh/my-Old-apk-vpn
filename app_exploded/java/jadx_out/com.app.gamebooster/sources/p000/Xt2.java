package p000;

import android.graphics.Path;
import android.os.Build;
import android.view.View;
import com.ironsource.mediationsdk.C5142d;
import java.util.WeakHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Xt2 {

    /* renamed from: w */
    public static final WeakHashMap f18073w = new WeakHashMap();

    /* renamed from: a */
    public final C0504Hb f18074a;

    /* renamed from: b */
    public final C0504Hb f18075b;

    /* renamed from: c */
    public final C0504Hb f18076c;

    /* renamed from: d */
    public final C0504Hb f18077d;

    /* renamed from: e */
    public final C0504Hb f18078e;

    /* renamed from: f */
    public final C0504Hb f18079f;

    /* renamed from: g */
    public final C0504Hb f18080g;

    /* renamed from: h */
    public final C0504Hb f18081h;

    /* renamed from: i */
    public final C0504Hb f18082i;

    /* renamed from: j */
    public final Fl2 f18083j;

    /* renamed from: k */
    public final C9433Ol1 f18084k;

    /* renamed from: l */
    public final Si2 f18085l;

    /* renamed from: m */
    public final Fl2 f18086m;

    /* renamed from: n */
    public final Fl2 f18087n;

    /* renamed from: o */
    public final Fl2 f18088o;

    /* renamed from: p */
    public final Fl2 f18089p;

    /* renamed from: q */
    public final Fl2 f18090q;

    /* renamed from: r */
    public final Fl2 f18091r;

    /* renamed from: s */
    public final Fl2 f18092s;

    /* renamed from: t */
    public final boolean f18093t;

    /* renamed from: u */
    public int f18094u;

    /* renamed from: v */
    public final RunnableC9940Xw0 f18095v;

    public Xt2(View view) {
        C0504Hb m36201c = C14084yj1.m36201c(4, "captionBar");
        this.f18074a = m36201c;
        C0504Hb m36201c2 = C14084yj1.m36201c(128, "displayCutout");
        this.f18075b = m36201c2;
        C0504Hb m36201c3 = C14084yj1.m36201c(8, "ime");
        this.f18076c = m36201c3;
        C0504Hb m36201c4 = C14084yj1.m36201c(32, "mandatorySystemGestures");
        this.f18077d = m36201c4;
        C0504Hb m36201c5 = C14084yj1.m36201c(2, "navigationBars");
        this.f18078e = m36201c5;
        C0504Hb m36201c6 = C14084yj1.m36201c(1, "statusBars");
        this.f18079f = m36201c6;
        C0504Hb m36201c7 = C14084yj1.m36201c(519, "systemBars");
        this.f18080g = m36201c7;
        C0504Hb m36201c8 = C14084yj1.m36201c(16, "systemGestures");
        this.f18081h = m36201c8;
        C0504Hb m36201c9 = C14084yj1.m36201c(64, "tappableElement");
        this.f18082i = m36201c9;
        Fl2 fl2 = new Fl2(new C10210ax0(0, 0, 0, 0), C5142d.f36190h);
        this.f18083j = fl2;
        this.f18084k = AbstractC11621je0.m31648I(null);
        this.f18085l = new Si2(new Si2(new Si2(m36201c7, m36201c3), m36201c2), new Si2(new Si2(new Si2(m36201c9, m36201c4), m36201c8), fl2));
        this.f18086m = C14084yj1.m36202e(4, "captionBarIgnoringVisibility");
        this.f18087n = C14084yj1.m36202e(2, "navigationBarsIgnoringVisibility");
        this.f18088o = C14084yj1.m36202e(1, "statusBarsIgnoringVisibility");
        this.f18089p = C14084yj1.m36202e(519, "systemBarsIgnoringVisibility");
        this.f18090q = C14084yj1.m36202e(64, "tappableElementIgnoringVisibility");
        this.f18091r = new Fl2(new C10210ax0(0, 0, 0, 0), "imeAnimationTarget");
        this.f18092s = new Fl2(new C10210ax0(0, 0, 0, 0), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(2131362084) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.f18093t = bool != null ? bool.booleanValue() : false;
        this.f18095v = new RunnableC9940Xw0(this);
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        Qt2 m33688a = AbstractC12794qn2.m33688a(view);
        if (m33688a != null) {
            Mt2 mt2 = m33688a.f12764a;
            m36201c.m3236f(mt2.mo2450q(4));
            m36201c2.m3236f(mt2.mo2450q(128));
            m36201c3.m3236f(mt2.mo2450q(8));
            m36201c4.m3236f(mt2.mo2450q(32));
            m36201c5.m3236f(mt2.mo2450q(2));
            m36201c6.m3236f(mt2.mo2450q(1));
            m36201c7.m3236f(mt2.mo2450q(519));
            m36201c8.m3236f(mt2.mo2450q(16));
            m36201c9.m3236f(mt2.mo2450q(64));
        }
    }

    /* renamed from: b */
    public static void m8291b(Xt2 xt2, Qt2 qt2) {
        boolean z = false;
        xt2.f18074a.m3237g(qt2, 0);
        xt2.f18076c.m3237g(qt2, 0);
        xt2.f18075b.m3237g(qt2, 0);
        xt2.f18078e.m3237g(qt2, 0);
        xt2.f18079f.m3237g(qt2, 0);
        xt2.f18080g.m3237g(qt2, 0);
        xt2.f18081h.m3237g(qt2, 0);
        xt2.f18082i.m3237g(qt2, 0);
        xt2.f18077d.m3237g(qt2, 0);
        xt2.f18086m.m2380f(AbstractC10693du2.m28941h(qt2.f12764a.mo2446h(4)));
        xt2.f18087n.m2380f(AbstractC10693du2.m28941h(qt2.f12764a.mo2446h(2)));
        xt2.f18088o.m2380f(AbstractC10693du2.m28941h(qt2.f12764a.mo2446h(1)));
        xt2.f18089p.m2380f(AbstractC10693du2.m28941h(qt2.f12764a.mo2446h(519)));
        xt2.f18090q.m2380f(AbstractC10693du2.m28941h(qt2.f12764a.mo2446h(64)));
        C0706KU mo3332f = qt2.f12764a.mo3332f();
        xt2.f18083j.m2380f(AbstractC10693du2.m28941h(mo3332f != null ? mo3332f.m4133a() : C9670Sw0.f14251e));
        C6768ia c6768ia = null;
        if (mo3332f != null) {
            Path m35486b = Build.VERSION.SDK_INT >= 31 ? AbstractC8381we.m35486b(mo3332f.f7975a) : null;
            if (m35486b != null) {
                c6768ia = new C6768ia(m35486b);
            }
        }
        xt2.f18084k.setValue(c6768ia);
        synchronized (VW1.f16303c) {
            P31 p31 = VW1.f16310j.f14365h;
            if (p31 != null) {
                if (p31.m5526h()) {
                    z = true;
                }
            }
        }
        if (z) {
            VW1.m7641a();
        }
    }

    /* renamed from: a */
    public final void m8292a(View view) {
        if (this.f18094u == 0) {
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            RunnableC9940Xw0 runnableC9940Xw0 = this.f18095v;
            AbstractC12631pn2.m33424m(view, runnableC9940Xw0);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(runnableC9940Xw0);
            AbstractC13935xn2.m35859s(view, runnableC9940Xw0);
        }
        this.f18094u++;
    }
}
