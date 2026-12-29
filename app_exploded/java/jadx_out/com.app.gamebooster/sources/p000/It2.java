package p000;

import android.graphics.Insets;
import android.view.WindowInsets;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class It2 extends Ht2 {

    /* renamed from: o */
    public C9670Sw0 f6673o;

    /* renamed from: p */
    public C9670Sw0 f6674p;

    /* renamed from: q */
    public C9670Sw0 f6675q;

    public It2(Qt2 qt2, WindowInsets windowInsets) {
        super(qt2, windowInsets);
        this.f6673o = null;
        this.f6674p = null;
        this.f6675q = null;
    }

    @Override // p000.Mt2
    /* renamed from: i */
    public C9670Sw0 mo3692i() {
        Insets mandatorySystemGestureInsets;
        if (this.f6674p == null) {
            mandatorySystemGestureInsets = this.f4611c.getMandatorySystemGestureInsets();
            this.f6674p = C9670Sw0.m6814d(mandatorySystemGestureInsets);
        }
        return this.f6674p;
    }

    @Override // p000.Mt2
    /* renamed from: k */
    public C9670Sw0 mo3693k() {
        Insets systemGestureInsets;
        if (this.f6673o == null) {
            systemGestureInsets = this.f4611c.getSystemGestureInsets();
            this.f6673o = C9670Sw0.m6814d(systemGestureInsets);
        }
        return this.f6673o;
    }

    @Override // p000.Mt2
    /* renamed from: m */
    public C9670Sw0 mo3694m() {
        Insets tappableElementInsets;
        if (this.f6675q == null) {
            tappableElementInsets = this.f4611c.getTappableElementInsets();
            this.f6675q = C9670Sw0.m6814d(tappableElementInsets);
        }
        return this.f6675q;
    }

    @Override // p000.Ft2, p000.Mt2
    /* renamed from: n */
    public Qt2 mo2448n(int i, int i2, int i3, int i4) {
        WindowInsets inset;
        inset = this.f4611c.inset(i, i2, i3, i4);
        return Qt2.m6113g(null, inset);
    }

    @Override // p000.Gt2, p000.Mt2
    /* renamed from: u */
    public void mo2809u(C9670Sw0 c9670Sw0) {
    }

    public It2(Qt2 qt2, It2 it2) {
        super(qt2, it2);
        this.f6673o = null;
        this.f6674p = null;
        this.f6675q = null;
    }
}
