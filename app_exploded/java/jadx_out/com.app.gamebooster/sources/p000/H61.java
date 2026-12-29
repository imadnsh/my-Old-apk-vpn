package p000;

import android.view.MotionEvent;
import android.view.View;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class H61 implements J61 {

    /* renamed from: a */
    public final /* synthetic */ int f5465a;

    public /* synthetic */ H61(int i) {
        this.f5465a = i;
    }

    /* renamed from: j */
    private final void m2968j(MotionEvent motionEvent) {
    }

    /* renamed from: k */
    private final void m2969k(MotionEvent motionEvent) {
    }

    /* renamed from: l */
    private final void m2970l(MotionEvent motionEvent) {
    }

    /* renamed from: m */
    private final void m2971m(MotionEvent motionEvent) {
    }

    /* renamed from: n */
    private final void m2972n(MotionEvent motionEvent) {
    }

    /* renamed from: o */
    private final void m2973o(MotionEvent motionEvent) {
    }

    @Override // p000.J61
    /* renamed from: a */
    public final boolean mo2032a() {
        switch (this.f5465a) {
            case 0:
                return false;
            case 1:
                return false;
            default:
                return true;
        }
    }

    @Override // p000.J61
    /* renamed from: b */
    public final boolean mo2033b(MotionEvent motionEvent) {
        switch (this.f5465a) {
        }
        return true;
    }

    @Override // p000.J61
    /* renamed from: c */
    public final boolean mo2034c() {
        switch (this.f5465a) {
        }
        return false;
    }

    @Override // p000.J61
    /* renamed from: d */
    public final boolean mo2035d() {
        switch (this.f5465a) {
            case 0:
                return false;
            case 1:
                return false;
            default:
                return true;
        }
    }

    @Override // p000.J61
    /* renamed from: f */
    public final Boolean mo2036f(AbstractC11627jg0 abstractC11627jg0) {
        switch (this.f5465a) {
            case 0:
                AbstractC10379bz0.m10865q(abstractC11627jg0, "handler");
                break;
            case 1:
                AbstractC10379bz0.m10865q(abstractC11627jg0, "handler");
                break;
            default:
                AbstractC10379bz0.m10865q(abstractC11627jg0, "handler");
                break;
        }
        return null;
    }

    @Override // p000.J61
    /* renamed from: g */
    public final Boolean mo2037g(View view, MotionEvent motionEvent) {
        switch (this.f5465a) {
            case 0:
                if (view != null) {
                    return Boolean.valueOf(view.onTouchEvent(motionEvent));
                }
                return null;
            case 1:
                if (view != null) {
                    return Boolean.valueOf(view.dispatchTouchEvent(motionEvent));
                }
                return null;
            default:
                if (view != null) {
                    return Boolean.valueOf(view.onTouchEvent(motionEvent));
                }
                return null;
        }
    }

    @Override // p000.J61
    /* renamed from: h */
    public final void mo2038h(MotionEvent motionEvent) {
        int i = this.f5465a;
    }

    @Override // p000.J61
    /* renamed from: i */
    public final void mo2039i(MotionEvent motionEvent) {
        int i = this.f5465a;
    }
}
