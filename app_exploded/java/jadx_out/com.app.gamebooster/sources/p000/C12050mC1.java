package p000;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Trace;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.Objects;

/* renamed from: mC1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12050mC1 extends EB1 {

    /* renamed from: t */
    public final C11887lC1 f52196t;

    /* renamed from: u */
    public final C9892Wz0 f52197u;

    /* renamed from: v */
    public final C9676Sz0 f52198v;

    /* renamed from: w */
    public boolean f52199w;

    /* renamed from: x */
    public int f52200x;

    /* renamed from: y */
    public int f52201y;

    public C12050mC1(Context context, C11887lC1 c11887lC1) {
        super(context);
        this.f52196t = c11887lC1;
        this.f52197u = new C9892Wz0(this);
        if (ReactFeatureFlags.dispatchPointerEvents) {
            this.f52198v = new C9676Sz0(this);
        }
    }

    private final Point getViewportOffset() {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        Rect rect = new Rect();
        getWindowVisibleDisplayFrame(rect);
        iArr[0] = iArr[0] - rect.left;
        iArr[1] = iArr[1] - rect.top;
        return new Point(iArr[0], iArr[1]);
    }

    @Override // p000.EB1, p000.DJ1
    /* renamed from: a */
    public final void mo1491a(View view, MotionEvent motionEvent) {
        EventDispatcher eventDispatcher;
        C9676Sz0 c9676Sz0;
        AbstractC10379bz0.m10865q(motionEvent, "ev");
        ReactHostImpl m32161c = this.f52196t.m32161c();
        if (m32161c != null) {
            ReactInstance reactInstance = m32161c.f26814l;
            if (reactInstance != null) {
                eventDispatcher = reactInstance.f26835f.getEventDispatcher();
                AbstractC10379bz0.m10864p(eventDispatcher, "<get-eventDispatcher>(...)");
            } else {
                eventDispatcher = Z81.f19034c;
            }
        } else {
            eventDispatcher = null;
        }
        if (eventDispatcher == null) {
            return;
        }
        this.f52197u.m8096c(motionEvent, eventDispatcher);
        if (view == null || (c9676Sz0 = this.f52198v) == null) {
            return;
        }
        c9676Sz0.m6891f(view, motionEvent, eventDispatcher);
    }

    @Override // p000.EB1, p000.DJ1
    /* renamed from: b */
    public final void mo1492b(View view, MotionEvent motionEvent) {
        EventDispatcher eventDispatcher;
        ReactHostImpl m32161c = this.f52196t.m32161c();
        if (m32161c != null) {
            ReactInstance reactInstance = m32161c.f26814l;
            if (reactInstance != null) {
                eventDispatcher = reactInstance.f26835f.getEventDispatcher();
                AbstractC10379bz0.m10864p(eventDispatcher, "<get-eventDispatcher>(...)");
            } else {
                eventDispatcher = Z81.f19034c;
            }
        } else {
            eventDispatcher = null;
        }
        if (eventDispatcher == null) {
            return;
        }
        C9892Wz0 c9892Wz0 = this.f52197u;
        c9892Wz0.getClass();
        c9892Wz0.f17341d = false;
        C9676Sz0 c9676Sz0 = this.f52198v;
        if (c9676Sz0 != null) {
            c9676Sz0.f14287e = -1;
        }
    }

    @Override // p000.EB1
    /* renamed from: d */
    public final void mo1805d(MotionEvent motionEvent, boolean z) {
        EventDispatcher eventDispatcher;
        AbstractC10379bz0.m10865q(motionEvent, "event");
        C9676Sz0 c9676Sz0 = this.f52198v;
        if (c9676Sz0 == null) {
            if (ReactFeatureFlags.dispatchPointerEvents) {
                AbstractC13498v50.m35073s("ReactSurfaceView", "Unable to dispatch pointer events to JS before the dispatcher is available");
                return;
            }
            return;
        }
        ReactHostImpl m32161c = this.f52196t.m32161c();
        if (m32161c != null) {
            ReactInstance reactInstance = m32161c.f26814l;
            if (reactInstance != null) {
                eventDispatcher = reactInstance.f26835f.getEventDispatcher();
                AbstractC10379bz0.m10864p(eventDispatcher, "<get-eventDispatcher>(...)");
            } else {
                eventDispatcher = Z81.f19034c;
            }
        } else {
            eventDispatcher = null;
        }
        if (eventDispatcher != null) {
            c9676Sz0.handleMotionEvent(motionEvent, eventDispatcher, z);
        } else {
            AbstractC13498v50.m35073s("ReactSurfaceView", "Unable to dispatch pointer events to JS as the React instance has not been attached");
        }
    }

    @Override // p000.EB1
    /* renamed from: e */
    public final void mo1806e(MotionEvent motionEvent) {
        EventDispatcher eventDispatcher;
        AbstractC10379bz0.m10865q(motionEvent, "event");
        C11887lC1 c11887lC1 = this.f52196t;
        ReactHostImpl m32161c = c11887lC1.m32161c();
        if (m32161c != null) {
            ReactInstance reactInstance = m32161c.f26814l;
            if (reactInstance != null) {
                eventDispatcher = reactInstance.f26835f.getEventDispatcher();
                AbstractC10379bz0.m10864p(eventDispatcher, "<get-eventDispatcher>(...)");
            } else {
                eventDispatcher = Z81.f19034c;
            }
        } else {
            eventDispatcher = null;
        }
        if (eventDispatcher == null) {
            AbstractC13498v50.m35073s("ReactSurfaceView", "Unable to dispatch touch events to JS as the React instance has not been attached");
        } else {
            ReactHostImpl m32161c2 = c11887lC1.m32161c();
            this.f52197u.m8095b(motionEvent, eventDispatcher, m32161c2 != null ? m32161c2.m16219b() : null);
        }
    }

    @Override // p000.EB1
    /* renamed from: f */
    public final void mo1807f(StackOverflowError stackOverflowError) {
        String objects = Objects.toString(stackOverflowError.getMessage(), "");
        AbstractC10379bz0.m10864p(objects, "toString(...)");
        IllegalViewOperationException illegalViewOperationException = new IllegalViewOperationException(objects, this, stackOverflowError);
        ReactHostImpl m32161c = this.f52196t.m32161c();
        if (m32161c == null) {
            throw illegalViewOperationException;
        }
        m32161c.m16223f(illegalViewOperationException);
    }

    @Override // p000.EB1
    /* renamed from: g */
    public final boolean mo1808g() {
        C11887lC1 c11887lC1 = this.f52196t;
        if (c11887lC1.m32161c() == null) {
            return false;
        }
        ReactHostImpl m32161c = c11887lC1.m32161c();
        return (m32161c != null ? m32161c.m16219b() : null) != null;
    }

    @Override // p000.EB1
    public ReactContext getCurrentReactContext() {
        ReactHostImpl m32161c;
        C11887lC1 c11887lC1 = this.f52196t;
        if (c11887lC1.m32161c() == null || (m32161c = c11887lC1.m32161c()) == null) {
            return null;
        }
        return m32161c.m16219b();
    }

    @Override // p000.EB1, p000.AB1
    public String getJSModuleName() {
        return this.f52196t.f51402a.getModuleName();
    }

    @Override // p000.EB1, p000.AB1
    public int getUIManagerType() {
        return 2;
    }

    @Override // p000.EB1
    /* renamed from: h */
    public final boolean mo1809h() {
        ReactHostImpl m32161c;
        C11887lC1 c11887lC1 = this.f52196t;
        return (c11887lC1.m32161c() == null || (m32161c = c11887lC1.m32161c()) == null || m32161c.f26814l == null) ? false : true;
    }

    @Override // p000.EB1
    /* renamed from: j */
    public final boolean mo1811j() {
        return this.f52196t.m32161c() != null;
    }

    @Override // p000.EB1, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f52199w && z) {
            Point viewportOffset = getViewportOffset();
            this.f52196t.m32163e(this.f52200x, this.f52201y, viewportOffset.x, viewportOffset.y);
        }
    }

    @Override // p000.EB1, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        AbstractC13263th0.m34717h("ReactSurfaceView.onMeasure");
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int childCount = getChildCount();
            int i5 = 0;
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                i5 = Math.max(i5, childAt.getPaddingRight() + childAt.getPaddingLeft() + childAt.getMeasuredWidth() + childAt.getLeft());
            }
            i3 = i5;
        } else {
            i3 = View.MeasureSpec.getSize(i);
        }
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
            int childCount2 = getChildCount();
            int i7 = 0;
            for (int i8 = 0; i8 < childCount2; i8++) {
                View childAt2 = getChildAt(i8);
                i7 = Math.max(i7, childAt2.getPaddingBottom() + childAt2.getPaddingTop() + childAt2.getMeasuredHeight() + childAt2.getTop());
            }
            i4 = i7;
        } else {
            i4 = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(i3, i4);
        this.f52199w = true;
        this.f52200x = i;
        this.f52201y = i2;
        Point viewportOffset = getViewportOffset();
        this.f52196t.m32163e(i, i2, viewportOffset.x, viewportOffset.y);
        Trace.endSection();
    }

    @Override // p000.EB1, android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override // p000.EB1
    public void setIsFabric(boolean z) {
        super.setIsFabric(true);
    }
}
