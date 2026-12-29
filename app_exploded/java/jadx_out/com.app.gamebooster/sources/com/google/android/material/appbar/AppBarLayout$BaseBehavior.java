package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p000.AbstractC0822MF;
import p000.AbstractC13612vo2;
import p000.AbstractC13935xn2;
import p000.AbstractC7547kd;
import p000.AbstractC8208u;
import p000.C0780Le;
import p000.C0847Me;
import p000.C0912Ne;
import p000.C0977Oe;
import p000.C0997Ow;
import p000.C1017PF;
import p000.C10456cU1;
import p000.C7786o8;
import p000.C90;
import p000.D71;
import p000.RunnableC8478y4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class AppBarLayout$BaseBehavior<T extends C0977Oe> extends AbstractC13612vo2 {

    /* renamed from: c */
    public RunnableC8478y4 f26919c;

    /* renamed from: d */
    public OverScroller f26920d;

    /* renamed from: e */
    public boolean f26921e;

    /* renamed from: f */
    public int f26922f;

    /* renamed from: g */
    public int f26923g;

    /* renamed from: h */
    public int f26924h;

    /* renamed from: i */
    public VelocityTracker f26925i;

    /* renamed from: j */
    public int f26926j;

    /* renamed from: k */
    public int f26927k;

    /* renamed from: l */
    public ValueAnimator f26928l;

    /* renamed from: m */
    public C0847Me f26929m;

    /* renamed from: n */
    public WeakReference f26930n;

    public AppBarLayout$BaseBehavior() {
        this.f26922f = -1;
        this.f26924h = -1;
    }

    /* renamed from: D */
    public static void m16361D(CoordinatorLayout coordinatorLayout, C0977Oe c0977Oe, int i, int i2, boolean z) {
        View view;
        boolean z2;
        int abs = Math.abs(i);
        int childCount = c0977Oe.getChildCount();
        int i3 = 0;
        while (true) {
            if (i3 >= childCount) {
                view = null;
                break;
            }
            view = c0977Oe.getChildAt(i3);
            if (abs >= view.getTop() && abs <= view.getBottom()) {
                break;
            } else {
                i3++;
            }
        }
        if (view != null) {
            int i4 = ((C0912Ne) view.getLayoutParams()).f10349a;
            if ((i4 & 1) != 0) {
                int minimumHeight = view.getMinimumHeight();
                z2 = true;
                if (i2 > 0) {
                }
            }
        }
        z2 = false;
        if (c0977Oe.f11022k) {
            z2 = c0977Oe.m5303f(m16363w(coordinatorLayout));
        }
        boolean m5302e = c0977Oe.m5302e(z2);
        if (!z) {
            if (m5302e) {
                ArrayList arrayList = (ArrayList) ((C10456cU1) coordinatorLayout.f20806b.f15039c).get(c0977Oe);
                List arrayList2 = arrayList != null ? new ArrayList(arrayList) : null;
                if (arrayList2 == null) {
                    arrayList2 = Collections.EMPTY_LIST;
                }
                int size = arrayList2.size();
                for (int i5 = 0; i5 < size; i5++) {
                    AbstractC0822MF abstractC0822MF = ((C1017PF) ((View) arrayList2.get(i5)).getLayoutParams()).f11431a;
                    if (abstractC0822MF instanceof AppBarLayout$ScrollingViewBehavior) {
                        if (((AppBarLayout$ScrollingViewBehavior) abstractC0822MF).f26934f == 0) {
                            return;
                        }
                    }
                }
                return;
            }
            return;
        }
        if (c0977Oe.getBackground() != null) {
            c0977Oe.getBackground().jumpToCurrentState();
        }
        if (c0977Oe.getForeground() != null) {
            c0977Oe.getForeground().jumpToCurrentState();
        }
        if (c0977Oe.getStateListAnimator() != null) {
            c0977Oe.getStateListAnimator().jumpToCurrentState();
        }
    }

    /* renamed from: u */
    public static View m16362u(AppBarLayout$BaseBehavior appBarLayout$BaseBehavior, CoordinatorLayout coordinatorLayout) {
        int childCount = coordinatorLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = coordinatorLayout.getChildAt(i);
            if (((C1017PF) childAt.getLayoutParams()).f11431a instanceof AppBarLayout$ScrollingViewBehavior) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: w */
    public static View m16363w(CoordinatorLayout coordinatorLayout) {
        int childCount = coordinatorLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = coordinatorLayout.getChildAt(i);
            if ((childAt instanceof D71) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0193  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int m16364A(androidx.coordinatorlayout.widget.CoordinatorLayout r18, android.view.View r19, int r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout$BaseBehavior.m16364A(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, int, int, int):int");
    }

    /* renamed from: B */
    public final void m16365B(CoordinatorLayout coordinatorLayout, View view, int i) {
        m16364A(coordinatorLayout, view, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /* renamed from: C */
    public final void m16366C(CoordinatorLayout coordinatorLayout, C0977Oe c0977Oe) {
        int paddingTop = c0977Oe.getPaddingTop() + c0977Oe.getTopInset();
        int m16368x = m16368x() - paddingTop;
        int childCount = c0977Oe.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                i = -1;
                break;
            }
            View childAt = c0977Oe.getChildAt(i);
            int top = childAt.getTop();
            int bottom = childAt.getBottom();
            C0912Ne c0912Ne = (C0912Ne) childAt.getLayoutParams();
            if ((c0912Ne.f10349a & 32) == 32) {
                top -= ((LinearLayout.LayoutParams) c0912Ne).topMargin;
                bottom += ((LinearLayout.LayoutParams) c0912Ne).bottomMargin;
            }
            int i2 = -m16368x;
            if (top <= i2 && bottom >= i2) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            View childAt2 = c0977Oe.getChildAt(i);
            C0912Ne c0912Ne2 = (C0912Ne) childAt2.getLayoutParams();
            int i3 = c0912Ne2.f10349a;
            if ((i3 & 17) == 17) {
                int i4 = -childAt2.getTop();
                int i5 = -childAt2.getBottom();
                if (i == 0 && c0977Oe.getFitsSystemWindows() && childAt2.getFitsSystemWindows()) {
                    i4 -= c0977Oe.getTopInset();
                }
                if ((i3 & 2) == 2) {
                    i5 += childAt2.getMinimumHeight();
                } else if ((i3 & 5) == 5) {
                    int minimumHeight = childAt2.getMinimumHeight() + i5;
                    if (m16368x < minimumHeight) {
                        i4 = minimumHeight;
                    } else {
                        i5 = minimumHeight;
                    }
                }
                if ((i3 & 32) == 32) {
                    i4 += ((LinearLayout.LayoutParams) c0912Ne2).topMargin;
                    i5 -= ((LinearLayout.LayoutParams) c0912Ne2).bottomMargin;
                }
                if (m16368x < (i5 + i4) / 2) {
                    i4 = i5;
                }
                m16367v(coordinatorLayout, c0977Oe, C90.m1104q(i4 + paddingTop, -c0977Oe.getTotalScrollRange(), 0));
            }
        }
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: g */
    public final boolean mo4690g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        View view2;
        int findPointerIndex;
        if (this.f26924h < 0) {
            this.f26924h = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f26921e) {
            int i = this.f26922f;
            if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                int y = (int) motionEvent.getY(findPointerIndex);
                if (Math.abs(y - this.f26923g) > this.f26924h) {
                    this.f26923g = y;
                    return true;
                }
            }
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f26922f = -1;
            int x = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            WeakReference weakReference = this.f26930n;
            boolean z = (weakReference == null || !((view2 = (View) weakReference.get()) == null || !view2.isShown() || view2.canScrollVertically(-1))) && coordinatorLayout.m9566o(view, x, y2);
            this.f26921e = z;
            if (z) {
                this.f26923g = y2;
                this.f26922f = motionEvent.getPointerId(0);
                if (this.f26925i == null) {
                    this.f26925i = VelocityTracker.obtain();
                }
                OverScroller overScroller = this.f26920d;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f26920d.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f26925i;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    @Override // p000.AbstractC13612vo2, p000.AbstractC0822MF
    /* renamed from: h */
    public final boolean mo4691h(CoordinatorLayout coordinatorLayout, View view, int i) {
        C0977Oe c0977Oe = (C0977Oe) view;
        super.mo4691h(coordinatorLayout, c0977Oe, i);
        int pendingAction = c0977Oe.getPendingAction();
        C0847Me c0847Me = this.f26929m;
        if (c0847Me == null || (pendingAction & 8) != 0) {
            if (pendingAction != 0) {
                boolean z = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i2 = -c0977Oe.getUpNestedPreScrollRange();
                    if (z) {
                        m16367v(coordinatorLayout, c0977Oe, i2);
                    } else {
                        m16365B(coordinatorLayout, c0977Oe, i2);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z) {
                        m16367v(coordinatorLayout, c0977Oe, 0);
                    } else {
                        m16365B(coordinatorLayout, c0977Oe, 0);
                    }
                }
            }
        } else if (c0847Me.f9462c) {
            m16365B(coordinatorLayout, c0977Oe, -c0977Oe.getTotalScrollRange());
        } else if (c0847Me.f9463d) {
            m16365B(coordinatorLayout, c0977Oe, 0);
        } else {
            View childAt = c0977Oe.getChildAt(c0847Me.f9464e);
            int i3 = -childAt.getBottom();
            m16365B(coordinatorLayout, c0977Oe, this.f26929m.f9466g ? c0977Oe.getTopInset() + childAt.getMinimumHeight() + i3 : Math.round(childAt.getHeight() * this.f26929m.f9465f) + i3);
        }
        c0977Oe.f11017f = 0;
        this.f26929m = null;
        int m1104q = C90.m1104q(m35224s(), -c0977Oe.getTotalScrollRange(), 0);
        C0997Ow c0997Ow = this.f59348a;
        if (c0997Ow == null) {
            this.f59349b = m1104q;
        } else if (c0997Ow.f11262d != m1104q) {
            c0997Ow.f11262d = m1104q;
            c0997Ow.m5446c();
        }
        m16361D(coordinatorLayout, c0977Oe, m35224s(), 0, true);
        c0977Oe.f11012a = m35224s();
        if (!c0977Oe.willNotDraw()) {
            c0977Oe.postInvalidateOnAnimation();
        }
        if (AbstractC13935xn2.m35846f(coordinatorLayout) != null) {
            return true;
        }
        AbstractC13935xn2.m35857q(coordinatorLayout, new C7786o8(c0977Oe, coordinatorLayout, this));
        return true;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: i */
    public final boolean mo4692i(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3) {
        C0977Oe c0977Oe = (C0977Oe) view;
        if (((ViewGroup.MarginLayoutParams) ((C1017PF) c0977Oe.getLayoutParams())).height != -2) {
            return false;
        }
        coordinatorLayout.m9569r(c0977Oe, i, i2, View.MeasureSpec.makeMeasureSpec(0, 0));
        return true;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ void mo4694k(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        m16369y(coordinatorLayout, (C0977Oe) view, view2, i2, iArr);
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: l */
    public final void mo4695l(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
        CoordinatorLayout coordinatorLayout2;
        C0977Oe c0977Oe = (C0977Oe) view;
        if (i3 < 0) {
            coordinatorLayout2 = coordinatorLayout;
            iArr[1] = m16364A(coordinatorLayout2, c0977Oe, m16368x() - i3, -c0977Oe.getDownNestedScrollRange(), 0);
        } else {
            coordinatorLayout2 = coordinatorLayout;
        }
        if (i3 == 0 && AbstractC13935xn2.m35846f(coordinatorLayout2) == null) {
            AbstractC13935xn2.m35857q(coordinatorLayout2, new C7786o8(c0977Oe, coordinatorLayout2, this));
        }
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: n */
    public final void mo4697n(View view, Parcelable parcelable) {
        if (parcelable instanceof C0847Me) {
            this.f26929m = (C0847Me) parcelable;
        } else {
            this.f26929m = null;
        }
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: o */
    public final Parcelable mo4698o(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        C0847Me m16370z = m16370z(absSavedState, (C0977Oe) view);
        return m16370z == null ? absSavedState : m16370z;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: p */
    public final boolean mo4699p(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2) {
        ValueAnimator valueAnimator;
        C0977Oe c0977Oe = (C0977Oe) view;
        boolean z = (i & 2) != 0 && (c0977Oe.f11022k || c0977Oe.f11021j || (c0977Oe.getTotalScrollRange() != 0 && coordinatorLayout.getHeight() - view2.getHeight() <= c0977Oe.getHeight()));
        if (z && (valueAnimator = this.f26928l) != null) {
            valueAnimator.cancel();
        }
        this.f26930n = null;
        this.f26927k = i2;
        return z;
    }

    @Override // p000.AbstractC0822MF
    /* renamed from: q */
    public final void mo4700q(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        C0977Oe c0977Oe = (C0977Oe) view;
        if (this.f26927k == 0 || i == 1) {
            m16366C(coordinatorLayout, c0977Oe);
            if (c0977Oe.f11022k) {
                c0977Oe.m5302e(c0977Oe.m5303f(view2));
            }
        }
        this.f26930n = new WeakReference(view2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e8  */
    @Override // p000.AbstractC0822MF
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo4701r(androidx.coordinatorlayout.widget.CoordinatorLayout r21, android.view.View r22, android.view.MotionEvent r23) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout$BaseBehavior.mo4701r(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* renamed from: v */
    public final void m16367v(CoordinatorLayout coordinatorLayout, C0977Oe c0977Oe, int i) {
        int abs = Math.abs(m16368x() - i);
        float abs2 = Math.abs(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        int round = abs2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? Math.round((abs / abs2) * 1000.0f) * 3 : (int) (((abs / c0977Oe.getHeight()) + 1.0f) * 150.0f);
        int m16368x = m16368x();
        if (m16368x == i) {
            ValueAnimator valueAnimator = this.f26928l;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                return;
            }
            this.f26928l.cancel();
            return;
        }
        ValueAnimator valueAnimator2 = this.f26928l;
        if (valueAnimator2 == null) {
            ValueAnimator valueAnimator3 = new ValueAnimator();
            this.f26928l = valueAnimator3;
            valueAnimator3.setInterpolator(AbstractC7547kd.f51031e);
            this.f26928l.addUpdateListener(new C0780Le(c0977Oe, coordinatorLayout, this));
        } else {
            valueAnimator2.cancel();
        }
        this.f26928l.setDuration(Math.min(round, 600));
        this.f26928l.setIntValues(m16368x, i);
        this.f26928l.start();
    }

    /* renamed from: x */
    public final int m16368x() {
        return m35224s() + this.f26926j;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m16369y(androidx.coordinatorlayout.widget.CoordinatorLayout r9, p000.C0977Oe r10, android.view.View r11, int r12, int[] r13) {
        /*
            r8 = this;
            if (r12 == 0) goto L2b
            if (r12 >= 0) goto L11
            int r0 = r10.getTotalScrollRange()
            int r0 = -r0
            int r1 = r10.getDownNestedPreScrollRange()
            int r1 = r1 + r0
        Le:
            r6 = r0
            r7 = r1
            goto L18
        L11:
            int r0 = r10.getUpNestedPreScrollRange()
            int r0 = -r0
            r1 = 0
            goto Le
        L18:
            if (r6 == r7) goto L2b
            int r0 = r8.m16368x()
            int r5 = r0 - r12
            r2 = r8
            r3 = r9
            r4 = r10
            int r9 = r2.m16364A(r3, r4, r5, r6, r7)
            r10 = 1
            r13[r10] = r9
            goto L2c
        L2b:
            r4 = r10
        L2c:
            boolean r9 = r4.f11022k
            if (r9 == 0) goto L37
            boolean r9 = r4.m5303f(r11)
            r4.m5302e(r9)
        L37:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout$BaseBehavior.m16369y(androidx.coordinatorlayout.widget.CoordinatorLayout, Oe, android.view.View, int, int[]):void");
    }

    /* renamed from: z */
    public final C0847Me m16370z(Parcelable parcelable, C0977Oe c0977Oe) {
        int m35224s = m35224s();
        int childCount = c0977Oe.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = c0977Oe.getChildAt(i);
            int bottom = childAt.getBottom() + m35224s;
            if (childAt.getTop() + m35224s <= 0 && bottom >= 0) {
                if (parcelable == null) {
                    parcelable = AbstractC8208u.f58131b;
                }
                C0847Me c0847Me = new C0847Me(parcelable);
                boolean z = m35224s == 0;
                c0847Me.f9463d = z;
                c0847Me.f9462c = !z && (-m35224s) >= c0977Oe.getTotalScrollRange();
                c0847Me.f9464e = i;
                c0847Me.f9466g = bottom == c0977Oe.getTopInset() + childAt.getMinimumHeight();
                c0847Me.f9465f = bottom / childAt.getHeight();
                return c0847Me;
            }
        }
        return null;
    }

    public AppBarLayout$BaseBehavior(Context context, AttributeSet attributeSet) {
        super(0);
        this.f26922f = -1;
        this.f26924h = -1;
    }
}
