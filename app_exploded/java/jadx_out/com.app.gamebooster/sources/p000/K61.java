package p000;

import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.NoSuchElementException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class K61 implements J61 {

    /* renamed from: a */
    public final M61 f7659a;

    /* renamed from: b */
    public final C12213nC1 f7660b;

    public K61(M61 m61, C12213nC1 c12213nC1) {
        AbstractC10379bz0.m10865q(c12213nC1, "swipeRefreshLayout");
        this.f7659a = m61;
        this.f7660b = c12213nC1;
    }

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
        return null;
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
        ArrayList<AbstractC11627jg0> m4856e;
        View childAt = this.f7660b.getChildAt(0);
        AbstractC11627jg0 abstractC11627jg0 = null;
        ScrollView scrollView = childAt instanceof ScrollView ? (ScrollView) childAt : null;
        if (scrollView == null) {
            return;
        }
        M61 m61 = this.f7659a;
        C11953lg0 c11953lg0 = m61.f50225z;
        if (c11953lg0 != null && (m4856e = c11953lg0.f51711b.m4856e(scrollView)) != null) {
            for (AbstractC11627jg0 abstractC11627jg02 : m4856e) {
                if (abstractC11627jg02 instanceof M61) {
                    abstractC11627jg0 = abstractC11627jg02;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        if (abstractC11627jg0 == null || abstractC11627jg0.f50205f != 4 || scrollView.getScrollY() <= 0) {
            return;
        }
        m61.m31720m();
    }

    @Override // p000.J61
    /* renamed from: i */
    public final void mo2039i(MotionEvent motionEvent) {
    }
}
