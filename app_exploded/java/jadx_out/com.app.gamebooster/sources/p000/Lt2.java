package p000;

import android.graphics.Insets;
import android.view.WindowInsets;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Lt2 extends Kt2 {

    /* renamed from: s */
    public static final Qt2 f9003s;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        f9003s = Qt2.m6113g(null, windowInsets);
    }

    public Lt2(Qt2 qt2, WindowInsets windowInsets) {
        super(qt2, windowInsets);
    }

    @Override // p000.Jt2, p000.Ft2, p000.Mt2
    /* renamed from: g */
    public C9670Sw0 mo2445g(int i) {
        Insets insets;
        insets = this.f4611c.getInsets(Pt2.m5745a(i));
        return C9670Sw0.m6814d(insets);
    }

    @Override // p000.Jt2, p000.Ft2, p000.Mt2
    /* renamed from: h */
    public C9670Sw0 mo2446h(int i) {
        Insets insetsIgnoringVisibility;
        insetsIgnoringVisibility = this.f4611c.getInsetsIgnoringVisibility(Pt2.m5745a(i));
        return C9670Sw0.m6814d(insetsIgnoringVisibility);
    }

    @Override // p000.Jt2, p000.Ft2, p000.Mt2
    /* renamed from: q */
    public boolean mo2450q(int i) {
        boolean isVisible;
        isVisible = this.f4611c.isVisible(Pt2.m5745a(i));
        return isVisible;
    }

    public Lt2(Qt2 qt2, Lt2 lt2) {
        super(qt2, lt2);
    }
}
