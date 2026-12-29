package p000;

import android.view.ViewGroup;
import java.util.WeakHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class HB1 extends ViewGroup {

    /* renamed from: a */
    public final S92 f5548a;

    /* renamed from: b */
    public InterfaceC13159t02 f5549b;

    public HB1(S92 s92) {
        super(s92);
        this.f5548a = s92;
    }

    public final S92 getReactContext() {
        return this.f5548a;
    }

    public final InterfaceC13159t02 getStateWrapper$ReactAndroid_release() {
        return this.f5549b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0367Fb c0367Fb = new C0367Fb(this, 3);
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        AbstractC12631pn2.m33424m(this, c0367Fb);
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void setStateWrapper$ReactAndroid_release(InterfaceC13159t02 interfaceC13159t02) {
        this.f5549b = interfaceC13159t02;
    }
}
