package p000;

import android.view.WindowInsets;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class Gt2 extends Ft2 {

    /* renamed from: n */
    public C9670Sw0 f5339n;

    public Gt2(Qt2 qt2, WindowInsets windowInsets) {
        super(qt2, windowInsets);
        this.f5339n = null;
    }

    @Override // p000.Mt2
    /* renamed from: b */
    public Qt2 mo2805b() {
        return Qt2.m6113g(null, this.f4611c.consumeStableInsets());
    }

    @Override // p000.Mt2
    /* renamed from: c */
    public Qt2 mo2806c() {
        return Qt2.m6113g(null, this.f4611c.consumeSystemWindowInsets());
    }

    @Override // p000.Mt2
    /* renamed from: j */
    public final C9670Sw0 mo2807j() {
        if (this.f5339n == null) {
            WindowInsets windowInsets = this.f4611c;
            this.f5339n = C9670Sw0.m6813c(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f5339n;
    }

    @Override // p000.Mt2
    /* renamed from: o */
    public boolean mo2808o() {
        return this.f4611c.isConsumed();
    }

    @Override // p000.Mt2
    /* renamed from: u */
    public void mo2809u(C9670Sw0 c9670Sw0) {
        this.f5339n = c9670Sw0;
    }

    public Gt2(Qt2 qt2, Gt2 gt2) {
        super(qt2, gt2);
        this.f5339n = null;
        this.f5339n = gt2.f5339n;
    }
}
