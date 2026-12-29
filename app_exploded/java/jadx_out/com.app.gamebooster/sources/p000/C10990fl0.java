package p000;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* renamed from: fl0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10990fl0 extends AbstractC11627jg0 {

    /* renamed from: L */
    public Handler f45178L;

    /* renamed from: M */
    public RunnableC1027PP f45179M;

    /* renamed from: N */
    public K12 f45180N;

    /* renamed from: L */
    public static Boolean m29619L(View view, View view2, View view3) {
        if (view3.equals(view2)) {
            return Boolean.TRUE;
        }
        if (view3.equals(view)) {
            return Boolean.FALSE;
        }
        if (!(view3 instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view3;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            AbstractC10379bz0.m10862n(childAt);
            Boolean m29619L = m29619L(view, view2, childAt);
            if (m29619L != null) {
                return m29619L;
            }
        }
        return null;
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: D */
    public final boolean mo4629D(AbstractC11627jg0 abstractC11627jg0) {
        AbstractC10379bz0.m10865q(abstractC11627jg0, "handler");
        if (!(abstractC11627jg0 instanceof C10990fl0) || ((C10990fl0) abstractC11627jg0).m29622K(this)) {
            return super.mo4629D(abstractC11627jg0);
        }
        View view = abstractC11627jg0.f50204e;
        AbstractC10379bz0.m10862n(view);
        View view2 = this.f50204e;
        AbstractC10379bz0.m10862n(view2);
        View rootView = view.getRootView();
        AbstractC10379bz0.m10864p(rootView, "getRootView(...)");
        Boolean m29619L = m29619L(view, view2, rootView);
        AbstractC10379bz0.m10862n(m29619L);
        return m29619L.booleanValue();
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: E */
    public final boolean mo4630E(AbstractC11627jg0 abstractC11627jg0) {
        AbstractC10379bz0.m10865q(abstractC11627jg0, "handler");
        if (((abstractC11627jg0 instanceof C10990fl0) && (m29622K(abstractC11627jg0) || ((C10990fl0) abstractC11627jg0).m29622K(this))) || (abstractC11627jg0 instanceof C9401Nw1)) {
            return true;
        }
        return super.mo4630E(abstractC11627jg0);
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: F */
    public final boolean mo29620F(AbstractC11627jg0 abstractC11627jg0) {
        AbstractC10379bz0.m10865q(abstractC11627jg0, "handler");
        if ((abstractC11627jg0 instanceof C10990fl0) && !m29622K(abstractC11627jg0) && !((C10990fl0) abstractC11627jg0).m29622K(this)) {
            View view = this.f50204e;
            AbstractC10379bz0.m10862n(view);
            View view2 = abstractC11627jg0.f50204e;
            AbstractC10379bz0.m10862n(view2);
            View rootView = view.getRootView();
            AbstractC10379bz0.m10864p(rootView, "getRootView(...)");
            Boolean m29619L = m29619L(view, view2, rootView);
            if (m29619L != null) {
                return m29619L.booleanValue();
            }
        }
        return super.mo29620F(abstractC11627jg0);
    }

    /* renamed from: J */
    public final void m29621J() {
        int i = this.f50205f;
        if (i == 0) {
            m31715e();
        } else if (i == 2) {
            m31720m();
        } else {
            if (i != 4) {
                return;
            }
            m31718k();
        }
    }

    /* renamed from: K */
    public final boolean m29622K(AbstractC11627jg0 abstractC11627jg0) {
        View view = abstractC11627jg0.f50204e;
        while (view != null) {
            if (view.equals(this.f50204e)) {
                return true;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return false;
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: v */
    public final void mo639v(MotionEvent motionEvent, MotionEvent motionEvent2) {
        AbstractC10379bz0.m10865q(motionEvent2, "sourceEvent");
        if (motionEvent.getAction() == 0) {
            Handler handler = this.f45178L;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.f45178L = null;
            return;
        }
        if (motionEvent.getAction() != 1 || this.f50207h) {
            return;
        }
        m29621J();
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: w */
    public final void mo5068w(MotionEvent motionEvent, MotionEvent motionEvent2) {
        AbstractC10379bz0.m10865q(motionEvent2, "sourceEvent");
        if (motionEvent.getAction() == 10) {
            if (this.f45178L == null) {
                this.f45178L = new Handler(Looper.getMainLooper());
            }
            Handler handler = this.f45178L;
            AbstractC10379bz0.m10862n(handler);
            handler.postDelayed(this.f45179M, 4L);
            return;
        }
        if (!this.f50207h) {
            m29621J();
            return;
        }
        if (this.f50205f == 4 && motionEvent.getToolType(0) == 2) {
            this.f45180N = LV1.m4408v(motionEvent);
            return;
        }
        if (this.f50205f == 0) {
            if (motionEvent.getAction() == 7 || motionEvent.getAction() == 9) {
                m31714d();
                mo4104a(false);
            }
        }
    }

    @Override // p000.AbstractC11627jg0
    /* renamed from: y */
    public final void mo640y() {
        this.f45180N = new K12();
    }
}
