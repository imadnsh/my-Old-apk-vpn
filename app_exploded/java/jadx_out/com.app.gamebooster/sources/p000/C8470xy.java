package p000;

import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;

/* renamed from: xy */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8470xy extends TC1 {

    /* renamed from: a */
    public final S92 f60839a;

    /* renamed from: b */
    public double f60840b;

    /* renamed from: c */
    public double f60841c;

    /* renamed from: d */
    public int f60842d;

    /* renamed from: e */
    public boolean f60843e;

    public C8470xy(S92 s92) {
        super(s92);
        this.f60839a = s92;
    }

    /* renamed from: k */
    public static ViewGroup m35949k(View view) {
        if ((view instanceof ScrollView) || (view instanceof NestedScrollView)) {
            return (ViewGroup) view;
        }
        ViewGroup viewGroup = null;
        if (view instanceof ViewGroup) {
            int i = 0;
            while (true) {
                ViewGroup viewGroup2 = (ViewGroup) view;
                if (i >= viewGroup2.getChildCount() || viewGroup != null) {
                    break;
                }
                viewGroup = m35949k(viewGroup2.getChildAt(i));
                i++;
            }
        }
        return viewGroup;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean dispatchTouchEvent;
        View childAt;
        boolean z;
        AbstractC10379bz0.m10865q(motionEvent, "event");
        ViewGroup m35949k = m35949k(this);
        if (m35949k == null) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 0) {
            View childAt2 = m35949k.getChildAt(0);
            if (childAt2 != null) {
                boolean z2 = childAt2.getHeight() > (m35949k.getHeight() - m35949k.getPaddingTop()) - m35949k.getPaddingBottom();
                if (m35949k.getScrollY() == 0 && z2 && !m35949k.canScrollVertically(1) && (childAt = m35949k.getChildAt(0)) != null) {
                    getLocationOnScreen(new int[2]);
                    m35949k.getLocationOnScreen(new int[2]);
                    float x = (motionEvent.getX() + r5[0]) - r6[0];
                    float y = (motionEvent.getY() + r5[1]) - r6[1];
                    int scrollY = m35949k.getScrollY();
                    if (y >= childAt.getTop() - scrollY && y < childAt.getBottom() - scrollY && x >= childAt.getLeft() && x < childAt.getRight()) {
                        z = true;
                        this.f60843e = z;
                    }
                }
            }
            z = false;
            this.f60843e = z;
        }
        if (this.f60843e) {
            View childAt3 = m35949k.getChildAt(0);
            int bottom = childAt3 != null ? childAt3.getBottom() : 0;
            int max = Math.max(bottom, m35949k.getScrollY() + m35949k.getHeight() + 2);
            if (childAt3 == null || max == bottom) {
                dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
            } else {
                try {
                    childAt3.setBottom(max);
                    dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
                } finally {
                    childAt3.setBottom(bottom);
                }
            }
        } else {
            dispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() != 1 && motionEvent.getActionMasked() != 3) {
            return dispatchTouchEvent;
        }
        this.f60843e = false;
        return dispatchTouchEvent;
    }

    public final S92 getReactContext() {
        return this.f60839a;
    }

    /* renamed from: i */
    public final void m35950i() {
        ViewGroup m35949k = m35949k(this);
        if (m35949k == null) {
            return;
        }
        m35949k.setClipToPadding(false);
        int i = (int) (((float) this.f60841c) * Resources.getSystem().getDisplayMetrics().density);
        View childAt = m35949k.getChildAt(0);
        ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setTranslationY(i);
        m35949k.setPadding(m35949k.getPaddingLeft(), m35949k.getPaddingTop(), m35949k.getPaddingRight(), (int) (((float) (this.f60840b + this.f60841c)) * Resources.getSystem().getDisplayMetrics().density));
        int i2 = i - this.f60842d;
        if (i2 != 0) {
            m35949k.scrollBy(0, i2);
        }
        this.f60842d = i;
    }

    @Override // p000.TC1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        m35950i();
    }

    public final void setApplyWorkaroundForContentInsetHitTestBug(boolean z) {
    }

    public final void setContentInsetBottom(double d) {
        this.f60840b = d;
        m35950i();
    }

    public final void setContentInsetTop(double d) {
        this.f60841c = d;
        m35950i();
    }
}
