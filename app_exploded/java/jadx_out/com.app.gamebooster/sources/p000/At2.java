package p000;

import android.view.WindowInsets;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class At2 extends Et2 {

    /* renamed from: c */
    public final WindowInsets.Builder f637c;

    public At2() {
        this.f637c = BB1.m476m();
    }

    @Override // p000.Et2
    /* renamed from: b */
    public Qt2 mo353b() {
        WindowInsets build;
        m2022a();
        build = this.f637c.build();
        Qt2 m6113g = Qt2.m6113g(null, build);
        m6113g.f12764a.mo2451r(this.f3793b);
        return m6113g;
    }

    @Override // p000.Et2
    /* renamed from: d */
    public void mo354d(C9670Sw0 c9670Sw0) {
        this.f637c.setMandatorySystemGestureInsets(c9670Sw0.m6815e());
    }

    @Override // p000.Et2
    /* renamed from: e */
    public void mo355e(C9670Sw0 c9670Sw0) {
        this.f637c.setStableInsets(c9670Sw0.m6815e());
    }

    @Override // p000.Et2
    /* renamed from: f */
    public void mo356f(C9670Sw0 c9670Sw0) {
        this.f637c.setSystemGestureInsets(c9670Sw0.m6815e());
    }

    @Override // p000.Et2
    /* renamed from: g */
    public void mo357g(C9670Sw0 c9670Sw0) {
        this.f637c.setSystemWindowInsets(c9670Sw0.m6815e());
    }

    @Override // p000.Et2
    /* renamed from: h */
    public void mo358h(C9670Sw0 c9670Sw0) {
        this.f637c.setTappableElementInsets(c9670Sw0.m6815e());
    }

    public At2(Qt2 qt2) {
        super(qt2);
        WindowInsets.Builder m476m;
        WindowInsets m6118f = qt2.m6118f();
        if (m6118f != null) {
            m476m = AbstractC14277zt2.m36374f(m6118f);
        } else {
            m476m = BB1.m476m();
        }
        this.f637c = m476m;
    }
}
