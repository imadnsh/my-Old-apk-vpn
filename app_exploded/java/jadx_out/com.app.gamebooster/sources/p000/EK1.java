package p000;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EK1 extends TC1 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a */
    public InterfaceC9040He0 f3293a;

    /* renamed from: b */
    public C1363UY f3294b;

    /* renamed from: c */
    public C11240hE1 f3295c;

    /* renamed from: i */
    public final void m1851i() {
        C1363UY m2903B;
        InterfaceC9040He0 interfaceC9040He0 = this.f3293a;
        if (interfaceC9040He0 == null || (m2903B = H02.m2903B(this)) == null) {
            return;
        }
        View rootView = getRootView();
        AbstractC10379bz0.m10863o(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        C11240hE1 m2951z = H02.m2951z((ViewGroup) rootView, this);
        if (m2951z == null) {
            return;
        }
        if (AbstractC10379bz0.m10859k(this.f3294b, m2903B) && AbstractC10379bz0.m10859k(this.f3295c, m2951z)) {
            return;
        }
        interfaceC9040He0.invoke(this, m2903B, m2951z);
        this.f3294b = m2903B;
        this.f3295c = m2951z;
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this);
        m1851i();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        m1851i();
        return true;
    }

    public final void setOnInsetsChangeHandler(InterfaceC9040He0 interfaceC9040He0) {
        this.f3293a = interfaceC9040He0;
        m1851i();
    }
}
