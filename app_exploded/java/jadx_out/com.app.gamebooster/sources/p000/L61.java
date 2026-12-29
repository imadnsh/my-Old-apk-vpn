package p000;

import android.view.MotionEvent;
import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class L61 implements J61 {
    @Override // p000.J61
    /* renamed from: a */
    public final boolean mo2032a() {
        return false;
    }

    @Override // p000.J61
    /* renamed from: b */
    public final boolean mo2033b(MotionEvent motionEvent) {
        return true;
    }

    @Override // p000.J61
    /* renamed from: c */
    public final boolean mo2034c() {
        return false;
    }

    @Override // p000.J61
    /* renamed from: d */
    public final boolean mo2035d() {
        return false;
    }

    @Override // p000.J61
    /* renamed from: e */
    public final boolean mo3741e(View view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        return view instanceof GC1;
    }

    @Override // p000.J61
    /* renamed from: f */
    public final Boolean mo2036f(AbstractC11627jg0 abstractC11627jg0) {
        AbstractC10379bz0.m10865q(abstractC11627jg0, "handler");
        return Boolean.FALSE;
    }

    @Override // p000.J61
    /* renamed from: g */
    public final Boolean mo2037g(View view, MotionEvent motionEvent) {
        if (view != null) {
            return Boolean.valueOf(view.onTouchEvent(motionEvent));
        }
        return null;
    }

    @Override // p000.J61
    /* renamed from: h */
    public final void mo2038h(MotionEvent motionEvent) {
    }

    @Override // p000.J61
    /* renamed from: i */
    public final void mo2039i(MotionEvent motionEvent) {
    }
}
