package p000;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class I61 implements J61 {

    /* renamed from: a */
    public final M61 f6191a;

    /* renamed from: b */
    public final C13155sz1 f6192b;

    /* renamed from: c */
    public float f6193c;

    /* renamed from: d */
    public float f6194d;

    /* renamed from: e */
    public final int f6195e;

    public I61(M61 m61, C13155sz1 c13155sz1) {
        AbstractC10379bz0.m10865q(c13155sz1, "editText");
        this.f6191a = m61;
        this.f6192b = c13155sz1;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(c13155sz1.getContext());
        this.f6195e = viewConfiguration.getScaledTouchSlop() * viewConfiguration.getScaledTouchSlop();
    }

    @Override // p000.J61
    /* renamed from: a */
    public final boolean mo2032a() {
        return true;
    }

    @Override // p000.J61
    /* renamed from: b */
    public final boolean mo2033b(MotionEvent motionEvent) {
        return true;
    }

    @Override // p000.J61
    /* renamed from: c */
    public final boolean mo2034c() {
        return true;
    }

    @Override // p000.J61
    /* renamed from: d */
    public final boolean mo2035d() {
        return false;
    }

    @Override // p000.J61
    /* renamed from: f */
    public final Boolean mo2036f(AbstractC11627jg0 abstractC11627jg0) {
        AbstractC10379bz0.m10865q(abstractC11627jg0, "handler");
        return Boolean.valueOf(abstractC11627jg0.f50203d > 0 && !(abstractC11627jg0 instanceof M61));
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
        this.f6191a.mo4104a(false);
        this.f6192b.onTouchEvent(motionEvent);
        this.f6193c = motionEvent.getX();
        this.f6194d = motionEvent.getY();
    }

    @Override // p000.J61
    /* renamed from: i */
    public final void mo2039i(MotionEvent motionEvent) {
        if (AbstractC0804Lz.m4586c(motionEvent.getY(), this.f6194d, motionEvent.getY() - this.f6194d, (motionEvent.getX() - this.f6193c) * (motionEvent.getX() - this.f6193c)) < this.f6195e) {
            this.f6192b.m34526i();
        }
    }
}
