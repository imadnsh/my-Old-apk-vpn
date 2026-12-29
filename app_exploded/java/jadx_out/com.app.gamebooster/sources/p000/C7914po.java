package p000;

import android.os.Looper;
import java.util.concurrent.Executor;

/* renamed from: po */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C7914po extends AbstractC12305no2 {

    /* renamed from: a */
    public Executor f55082a;

    /* renamed from: b */
    public AbstractC0677K8 f55083b;

    /* renamed from: c */
    public C7632lo f55084c;

    /* renamed from: d */
    public C1320Ts f55085d;

    /* renamed from: e */
    public C0495HS f55086e;

    /* renamed from: f */
    public C11197gz2 f55087f;

    /* renamed from: g */
    public DialogInterfaceOnClickListenerC7838oo f55088g;

    /* renamed from: h */
    public String f55089h;

    /* renamed from: j */
    public boolean f55091j;

    /* renamed from: k */
    public boolean f55092k;

    /* renamed from: l */
    public boolean f55093l;

    /* renamed from: m */
    public boolean f55094m;

    /* renamed from: n */
    public boolean f55095n;

    /* renamed from: o */
    public C13330u31 f55096o;

    /* renamed from: p */
    public C13330u31 f55097p;

    /* renamed from: q */
    public C13330u31 f55098q;

    /* renamed from: r */
    public C13330u31 f55099r;

    /* renamed from: s */
    public C13330u31 f55100s;

    /* renamed from: u */
    public C13330u31 f55102u;

    /* renamed from: w */
    public C13330u31 f55104w;

    /* renamed from: x */
    public C13330u31 f55105x;

    /* renamed from: i */
    public int f55090i = 0;

    /* renamed from: t */
    public boolean f55101t = true;

    /* renamed from: v */
    public int f55103v = 0;

    /* renamed from: f */
    public static void m33427f(C13330u31 c13330u31, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            c13330u31.mo6708i(obj);
        } else {
            c13330u31.m34838j(obj);
        }
    }

    /* renamed from: a */
    public final int m33428a() {
        C7632lo c7632lo = this.f55084c;
        if (c7632lo == null) {
            return 0;
        }
        C1320Ts c1320Ts = this.f55085d;
        int i = c7632lo.f51838f;
        return i != 0 ? i : c1320Ts != null ? 15 : 255;
    }

    /* renamed from: b */
    public final void m33429b(C1378Un c1378Un) {
        if (this.f55097p == null) {
            this.f55097p = new C13330u31();
        }
        m33427f(this.f55097p, c1378Un);
    }

    /* renamed from: c */
    public final void m33430c(CharSequence charSequence) {
        if (this.f55105x == null) {
            this.f55105x = new C13330u31();
        }
        m33427f(this.f55105x, charSequence);
    }

    /* renamed from: d */
    public final void m33431d(int i) {
        if (this.f55104w == null) {
            this.f55104w = new C13330u31();
        }
        m33427f(this.f55104w, Integer.valueOf(i));
    }

    /* renamed from: e */
    public final void m33432e(boolean z) {
        if (this.f55100s == null) {
            this.f55100s = new C13330u31();
        }
        m33427f(this.f55100s, Boolean.valueOf(z));
    }
}
