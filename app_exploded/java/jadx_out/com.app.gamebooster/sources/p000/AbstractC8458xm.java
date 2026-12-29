package p000;

import android.view.animation.Interpolator;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;

/* renamed from: xm */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8458xm {

    /* renamed from: c */
    public final InterfaceC8325vm f60587c;

    /* renamed from: e */
    public C9076Hw0 f60589e;

    /* renamed from: a */
    public final ArrayList f60585a = new ArrayList(1);

    /* renamed from: b */
    public boolean f60586b = false;

    /* renamed from: d */
    public float f60588d = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* renamed from: f */
    public Object f60590f = null;

    /* renamed from: g */
    public float f60591g = -1.0f;

    /* renamed from: h */
    public float f60592h = -1.0f;

    public AbstractC8458xm(List list) {
        InterfaceC8325vm c0797Ls;
        if (list.isEmpty()) {
            c0797Ls = new C10381bz2(12);
        } else {
            c0797Ls = list.size() == 1 ? new C0797Ls(list) : new C8389wm(list);
        }
        this.f60587c = c0797Ls;
    }

    /* renamed from: a */
    public final void m35837a(InterfaceC8258um interfaceC8258um) {
        this.f60585a.add(interfaceC8258um);
    }

    /* renamed from: b */
    public float mo35835b() {
        if (this.f60592h == -1.0f) {
            this.f60592h = this.f60587c.mo4562r();
        }
        return this.f60592h;
    }

    /* renamed from: c */
    public final float m35838c() {
        Interpolator interpolator;
        RG0 mo4559f = this.f60587c.mo4559f();
        return (mo4559f == null || mo4559f.m6320c() || (interpolator = mo4559f.f12992d) == null) ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : interpolator.getInterpolation(m35839d());
    }

    /* renamed from: d */
    public final float m35839d() {
        if (this.f60586b) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        RG0 mo4559f = this.f60587c.mo4559f();
        return mo4559f.m6320c() ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : (this.f60588d - mo4559f.m6319b()) / (mo4559f.m6318a() - mo4559f.m6319b());
    }

    /* renamed from: e */
    public Object mo1903e() {
        float m35839d = m35839d();
        C9076Hw0 c9076Hw0 = this.f60589e;
        InterfaceC8325vm interfaceC8325vm = this.f60587c;
        if (c9076Hw0 == null && interfaceC8325vm.mo4558e(m35839d) && !mo5206k()) {
            return this.f60590f;
        }
        RG0 mo4559f = interfaceC8325vm.mo4559f();
        Interpolator interpolator = mo4559f.f12993e;
        Interpolator interpolator2 = mo4559f.f12994f;
        Object mo1904f = (interpolator == null || interpolator2 == null) ? mo1904f(mo4559f, m35838c()) : mo30099g(mo4559f, m35839d, interpolator.getInterpolation(m35839d), interpolator2.getInterpolation(m35839d));
        this.f60590f = mo1904f;
        return mo1904f;
    }

    /* renamed from: f */
    public abstract Object mo1904f(RG0 rg0, float f);

    /* renamed from: g */
    public Object mo30099g(RG0 rg0, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    /* renamed from: h */
    public void mo35836h() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f60585a;
            if (i >= arrayList.size()) {
                return;
            }
            ((InterfaceC8258um) arrayList.get(i)).mo1932a();
            i++;
        }
    }

    /* renamed from: i */
    public void mo1905i(float f) {
        InterfaceC8325vm interfaceC8325vm = this.f60587c;
        if (interfaceC8325vm.isEmpty()) {
            return;
        }
        if (this.f60591g == -1.0f) {
            this.f60591g = interfaceC8325vm.mo4561l();
        }
        float f2 = this.f60591g;
        if (f < f2) {
            if (f2 == -1.0f) {
                this.f60591g = interfaceC8325vm.mo4561l();
            }
            f = this.f60591g;
        } else if (f > mo35835b()) {
            f = mo35835b();
        }
        if (f == this.f60588d) {
            return;
        }
        this.f60588d = f;
        if (interfaceC8325vm.mo4560h(f)) {
            mo35836h();
        }
    }

    /* renamed from: j */
    public final void m35840j(C9076Hw0 c9076Hw0) {
        C9076Hw0 c9076Hw02 = this.f60589e;
        if (c9076Hw02 != null) {
            c9076Hw02.getClass();
        }
        this.f60589e = c9076Hw0;
    }

    /* renamed from: k */
    public boolean mo5206k() {
        return false;
    }
}
