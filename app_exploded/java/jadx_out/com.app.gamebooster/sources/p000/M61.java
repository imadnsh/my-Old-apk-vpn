package p000;

import android.content.Context;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class M61 extends AbstractC11627jg0 {

    /* renamed from: O */
    public static final H61 f9175O = new H61(0);

    /* renamed from: L */
    public boolean f9176L;

    /* renamed from: M */
    public boolean f9177M;

    /* renamed from: N */
    public J61 f9178N;

    @Override // p000.AbstractC11627jg0
    /* renamed from: A */
    public final void mo636A() {
        super.mo636A();
        this.f9176L = false;
        this.f9177M = false;
        this.f50224y = true;
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: D */
    public final boolean mo4629D(AbstractC11627jg0 abstractC11627jg0) {
        AbstractC10379bz0.m10865q(abstractC11627jg0, "handler");
        return !this.f9177M;
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: E */
    public final boolean mo4630E(AbstractC11627jg0 abstractC11627jg0) {
        AbstractC10379bz0.m10865q(abstractC11627jg0, "handler");
        Boolean mo2036f = this.f9178N.mo2036f(abstractC11627jg0);
        if (mo2036f != null) {
            return mo2036f.booleanValue();
        }
        if (super.mo4630E(abstractC11627jg0)) {
            return true;
        }
        if ((abstractC11627jg0 instanceof M61) && abstractC11627jg0.f50205f == 4 && ((M61) abstractC11627jg0).f9177M) {
            return false;
        }
        boolean z = this.f9177M;
        int i = abstractC11627jg0.f50205f;
        int i2 = this.f50205f;
        if ((i2 == 4 && i == 4 && !z) || i2 != 4 || z) {
            return false;
        }
        return !this.f9178N.mo2032a() || abstractC11627jg0.f50203d > 0;
    }

    /* renamed from: J */
    public final void m4631J() {
        View view;
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
        obtain.setAction(3);
        this.f9178N.mo2037g(this.f50204e, obtain);
        if (this.f50205f == 4 && this.f9178N.mo2035d() && (view = this.f50204e) != null) {
            view.stopNestedScroll();
        }
        obtain.recycle();
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: t */
    public final void mo4632t() {
        m4631J();
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: u */
    public final void mo4633u() {
        m4631J();
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: v */
    public final void mo639v(MotionEvent motionEvent, MotionEvent motionEvent2) {
        AbstractC10379bz0.m10865q(motionEvent2, "sourceEvent");
        View view = this.f50204e;
        AbstractC10379bz0.m10862n(view);
        Context context = view.getContext();
        AbstractC10379bz0.m10864p(context, "getContext(...)");
        Object systemService = context.getSystemService("accessibility");
        AbstractC10379bz0.m10863o(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        boolean isTouchExplorationEnabled = ((AccessibilityManager) systemService).isTouchExplorationEnabled();
        if ((view instanceof C8915Ew1) && isTouchExplorationEnabled) {
            return;
        }
        if (motionEvent.getActionMasked() == 1) {
            if (this.f50205f != 0 || this.f9178N.mo2033b(motionEvent)) {
                this.f9178N.mo2037g(view, motionEvent);
                if (this.f50205f == 4 && this.f9178N.mo2035d()) {
                    view.stopNestedScroll();
                }
                int i = this.f50205f;
                if ((i == 0 || i == 2) && this.f9178N.mo3741e(view)) {
                    mo4104a(false);
                }
                if (this.f50205f == 0) {
                    m31715e();
                } else {
                    m31718k();
                }
            } else {
                m31715e();
            }
            this.f9178N.mo2039i(motionEvent);
            return;
        }
        int i2 = this.f50205f;
        if (i2 != 0 && i2 != 2) {
            if (i2 == 4) {
                this.f9178N.mo2037g(view, motionEvent);
                return;
            }
            return;
        }
        if (this.f9176L) {
            if (view instanceof ViewGroup) {
                ((ViewGroup) view).onInterceptTouchEvent(motionEvent);
            }
            this.f9178N.mo2037g(view, motionEvent);
            mo4104a(false);
            return;
        }
        if ((view instanceof ViewGroup) && ((ViewGroup) view).onInterceptTouchEvent(motionEvent)) {
            this.f9178N.mo2037g(view, motionEvent);
            mo4104a(false);
        } else if (this.f9178N.mo2034c()) {
            this.f9178N.mo2038h(motionEvent);
        } else {
            if (this.f50205f == 2 || !this.f9178N.mo2033b(motionEvent)) {
                return;
            }
            m31714d();
        }
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: x */
    public final void mo4634x() {
        KeyEvent.Callback callback = this.f50204e;
        if (callback instanceof J61) {
            this.f9178N = (J61) callback;
            return;
        }
        if (callback instanceof C13155sz1) {
            this.f9178N = new I61(this, (C13155sz1) callback);
            return;
        }
        if (callback instanceof C12213nC1) {
            this.f9178N = new K61(this, (C12213nC1) callback);
            return;
        }
        if (callback instanceof KB1) {
            this.f9178N = new H61(2);
            return;
        }
        if (callback instanceof ViewGroupOnHierarchyChangeListenerC8867Dz1) {
            this.f9178N = new H61(2);
        } else if (callback instanceof GC1) {
            this.f9178N = new L61();
        } else if (callback instanceof TC1) {
            this.f9178N = new H61(1);
        }
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: y */
    public final void mo640y() {
        this.f9178N = f9175O;
    }
}
