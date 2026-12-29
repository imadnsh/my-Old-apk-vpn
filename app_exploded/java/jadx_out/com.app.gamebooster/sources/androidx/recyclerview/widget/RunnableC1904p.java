package androidx.recyclerview.widget;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;
import java.util.WeakHashMap;
import p000.AbstractC13935xn2;

/* renamed from: androidx.recyclerview.widget.p */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class RunnableC1904p implements Runnable {

    /* renamed from: a */
    public int f21475a;

    /* renamed from: b */
    public int f21476b;

    /* renamed from: c */
    public OverScroller f21477c;

    /* renamed from: d */
    public Interpolator f21478d;

    /* renamed from: e */
    public boolean f21479e;

    /* renamed from: f */
    public boolean f21480f;

    /* renamed from: g */
    public final /* synthetic */ RecyclerView f21481g;

    public RunnableC1904p(RecyclerView recyclerView) {
        this.f21481g = recyclerView;
        Interpolator interpolator = RecyclerView.sQuinticInterpolator;
        this.f21478d = interpolator;
        this.f21479e = false;
        this.f21480f = false;
        this.f21477c = new OverScroller(recyclerView.getContext(), interpolator);
    }

    /* renamed from: a */
    public final void m10451a(int i, int i2) {
        RecyclerView recyclerView = this.f21481g;
        recyclerView.setScrollState(2);
        this.f21476b = 0;
        this.f21475a = 0;
        Interpolator interpolator = this.f21478d;
        Interpolator interpolator2 = RecyclerView.sQuinticInterpolator;
        if (interpolator != interpolator2) {
            this.f21478d = interpolator2;
            this.f21477c = new OverScroller(recyclerView.getContext(), interpolator2);
        }
        this.f21477c.fling(0, 0, i, i2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        m10452b();
    }

    /* renamed from: b */
    public final void m10452b() {
        if (this.f21479e) {
            this.f21480f = true;
            return;
        }
        RecyclerView recyclerView = this.f21481g;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        recyclerView.postOnAnimation(this);
    }

    /* renamed from: c */
    public final void m10453c(int i, int i2, Interpolator interpolator, int i3) {
        RecyclerView recyclerView = this.f21481g;
        if (i3 == Integer.MIN_VALUE) {
            int abs = Math.abs(i);
            int abs2 = Math.abs(i2);
            boolean z = abs > abs2;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z) {
                abs = abs2;
            }
            i3 = Math.min((int) (((abs / width) + 1.0f) * 300.0f), 2000);
        }
        int i4 = i3;
        if (interpolator == null) {
            interpolator = RecyclerView.sQuinticInterpolator;
        }
        if (this.f21478d != interpolator) {
            this.f21478d = interpolator;
            this.f21477c = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.f21476b = 0;
        this.f21475a = 0;
        recyclerView.setScrollState(2);
        this.f21477c.startScroll(0, 0, i, i2, i4);
        m10452b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        int i3;
        int i4;
        boolean awakenScrollBars;
        RecyclerView recyclerView = this.f21481g;
        if (recyclerView.mLayout == null) {
            recyclerView.removeCallbacks(this);
            this.f21477c.abortAnimation();
            return;
        }
        this.f21480f = false;
        this.f21479e = true;
        recyclerView.consumePendingUpdateOperations();
        OverScroller overScroller = this.f21477c;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i5 = currX - this.f21475a;
            int i6 = currY - this.f21476b;
            this.f21475a = currX;
            this.f21476b = currY;
            int consumeFlingInHorizontalStretch = recyclerView.consumeFlingInHorizontalStretch(i5);
            int consumeFlingInVerticalStretch = recyclerView.consumeFlingInVerticalStretch(i6);
            int[] iArr = recyclerView.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            if (recyclerView.dispatchNestedPreScroll(consumeFlingInHorizontalStretch, consumeFlingInVerticalStretch, iArr, null, 1)) {
                int[] iArr2 = recyclerView.mReusableIntPair;
                consumeFlingInHorizontalStretch -= iArr2[0];
                consumeFlingInVerticalStretch -= iArr2[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.considerReleasingGlowsOnScroll(consumeFlingInHorizontalStretch, consumeFlingInVerticalStretch);
            }
            if (recyclerView.mAdapter != null) {
                int[] iArr3 = recyclerView.mReusableIntPair;
                iArr3[0] = 0;
                iArr3[1] = 0;
                recyclerView.scrollStep(consumeFlingInHorizontalStretch, consumeFlingInVerticalStretch, iArr3);
                int[] iArr4 = recyclerView.mReusableIntPair;
                int i7 = iArr4[0];
                int i8 = iArr4[1];
                int i9 = consumeFlingInHorizontalStretch - i7;
                int i10 = consumeFlingInVerticalStretch - i8;
                C1895g c1895g = recyclerView.mLayout.f21448e;
                if (c1895g != null && !c1895g.f21422d && c1895g.f21423e) {
                    int m3766b = recyclerView.mState.m3766b();
                    if (m3766b == 0) {
                        c1895g.m10395i();
                    } else if (c1895g.f21419a >= m3766b) {
                        c1895g.f21419a = m3766b - 1;
                        c1895g.m10394g(i7, i8);
                    } else {
                        c1895g.m10394g(i7, i8);
                    }
                }
                i = i9;
                i3 = i7;
                i2 = i10;
                i4 = i8;
            } else {
                i = consumeFlingInHorizontalStretch;
                i2 = consumeFlingInVerticalStretch;
                i3 = 0;
                i4 = 0;
            }
            if (!recyclerView.mItemDecorations.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr5 = recyclerView.mReusableIntPair;
            iArr5[0] = 0;
            iArr5[1] = 0;
            recyclerView.dispatchNestedScroll(i3, i4, i, i2, null, 1, iArr5);
            int[] iArr6 = recyclerView.mReusableIntPair;
            int i11 = i - iArr6[0];
            int i12 = i2 - iArr6[1];
            if (i3 != 0 || i4 != 0) {
                recyclerView.dispatchOnScrolled(i3, i4);
            }
            awakenScrollBars = recyclerView.awakenScrollBars();
            if (!awakenScrollBars) {
                recyclerView.invalidate();
            }
            boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i11 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i12 != 0));
            C1895g c1895g2 = recyclerView.mLayout.f21448e;
            if ((c1895g2 == null || !c1895g2.f21422d) && z) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    int i13 = i11 < 0 ? -currVelocity : i11 > 0 ? currVelocity : 0;
                    if (i12 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i12 <= 0) {
                        currVelocity = 0;
                    }
                    recyclerView.absorbGlows(i13, currVelocity);
                }
                if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                    C1893e c1893e = recyclerView.mPrefetchRegistry;
                    int[] iArr7 = c1893e.f21411c;
                    if (iArr7 != null) {
                        Arrays.fill(iArr7, -1);
                    }
                    c1893e.f21412d = 0;
                }
            } else {
                m10452b();
                RunnableC1894f runnableC1894f = recyclerView.mGapWorker;
                if (runnableC1894f != null) {
                    runnableC1894f.m10391a(recyclerView, i3, i4);
                }
            }
        }
        C1895g c1895g3 = recyclerView.mLayout.f21448e;
        if (c1895g3 != null && c1895g3.f21422d) {
            c1895g3.m10394g(0, 0);
        }
        this.f21479e = false;
        if (!this.f21480f) {
            recyclerView.setScrollState(0);
            recyclerView.stopNestedScroll(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
            recyclerView.postOnAnimation(this);
        }
    }
}
