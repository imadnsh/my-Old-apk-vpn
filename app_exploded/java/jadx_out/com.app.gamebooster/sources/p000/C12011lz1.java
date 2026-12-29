package p000;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: lz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12011lz1 extends AbstractC7541kX {

    /* renamed from: I */
    public int f51997I;

    /* renamed from: J */
    public int f51998J;

    /* renamed from: K */
    public boolean f51999K;

    @Override // p000.AbstractC7541kX, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "ev");
        try {
            if (!super.onInterceptTouchEvent(motionEvent)) {
                return false;
            }
            Uv2.m7489X(this, motionEvent);
            this.f51999K = true;
            return true;
        } catch (IllegalArgumentException e) {
            AbstractC13498v50.m35074t("ReactNative", "Error intercepting touch event.", e);
            return false;
        }
    }

    @Override // p000.AbstractC7541kX, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC10379bz0.m10865q(motionEvent, "ev");
        if (motionEvent.getActionMasked() == 1 && this.f51999K) {
            Uv2.m7488W(this, motionEvent);
            this.f51999K = false;
        }
        super.onTouchEvent(motionEvent);
        return true;
    }

    /* renamed from: r */
    public final void m32342r() {
        int i = this.f51997I;
        View m31977d = m31977d(i);
        if (m31977d != null) {
            m31975b(m31977d);
        } else {
            throw new IllegalArgumentException("No drawer view found with gravity " + AbstractC7541kX.m31969h(i));
        }
    }

    /* renamed from: s */
    public final void m32343s() {
        int i = this.f51997I;
        View m31977d = m31977d(i);
        if (m31977d != null) {
            m31981m(m31977d);
        } else {
            throw new IllegalArgumentException("No drawer view found with gravity " + AbstractC7541kX.m31969h(i));
        }
    }

    public final void setDrawerPosition$ReactAndroid_release(int i) {
        this.f51997I = i;
        m32344t();
    }

    public final void setDrawerWidth$ReactAndroid_release(int i) {
        this.f51998J = i;
        m32344t();
    }

    /* renamed from: t */
    public final void m32344t() {
        if (getChildCount() == 2) {
            View childAt = getChildAt(1);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            AbstractC10379bz0.m10863o(layoutParams, "null cannot be cast to non-null type androidx.drawerlayout.widget.DrawerLayout.LayoutParams");
            C6700hX c6700hX = (C6700hX) layoutParams;
            c6700hX.f46334a = this.f51997I;
            ((ViewGroup.MarginLayoutParams) c6700hX).width = this.f51998J;
            childAt.setLayoutParams(c6700hX);
            childAt.setClickable(true);
        }
    }
}
