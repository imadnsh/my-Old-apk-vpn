package p000;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class Jt2 extends It2 {

    /* renamed from: r */
    public static final Qt2 f7498r;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        f7498r = Qt2.m6113g(null, windowInsets);
    }

    public Jt2(Qt2 qt2, WindowInsets windowInsets) {
        super(qt2, windowInsets);
    }

    @Override // p000.Ft2, p000.Mt2
    /* renamed from: d */
    public final void mo2443d(View view) {
    }

    @Override // p000.Ft2, p000.Mt2
    /* renamed from: g */
    public C9670Sw0 mo2445g(int i) {
        Insets insets;
        insets = this.f4611c.getInsets(Ot2.m5428a(i));
        return C9670Sw0.m6814d(insets);
    }

    @Override // p000.Ft2, p000.Mt2
    /* renamed from: h */
    public C9670Sw0 mo2446h(int i) {
        Insets insetsIgnoringVisibility;
        insetsIgnoringVisibility = this.f4611c.getInsetsIgnoringVisibility(Ot2.m5428a(i));
        return C9670Sw0.m6814d(insetsIgnoringVisibility);
    }

    @Override // p000.Ft2, p000.Mt2
    /* renamed from: q */
    public boolean mo2450q(int i) {
        boolean isVisible;
        isVisible = this.f4611c.isVisible(Ot2.m5428a(i));
        return isVisible;
    }

    public Jt2(Qt2 qt2, Jt2 jt2) {
        super(qt2, jt2);
    }
}
