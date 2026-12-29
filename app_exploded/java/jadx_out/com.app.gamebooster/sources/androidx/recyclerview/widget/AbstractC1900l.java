package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p000.AE1;
import p000.AbstractC10208aw1;
import p000.AbstractC13935xn2;
import p000.AbstractC8323vk;
import p000.C10456cU1;
import p000.C13132sr2;
import p000.C13893xZ1;
import p000.C14175zE1;
import p000.C1592Y2;
import p000.C8069rw;
import p000.HU1;
import p000.JE1;
import p000.K71;
import p000.Kn2;

/* renamed from: androidx.recyclerview.widget.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1900l {

    /* renamed from: a */
    public C1890b f21444a;

    /* renamed from: b */
    public RecyclerView f21445b;

    /* renamed from: c */
    public final HU1 f21446c;

    /* renamed from: d */
    public final HU1 f21447d;

    /* renamed from: e */
    public C1895g f21448e;

    /* renamed from: f */
    public boolean f21449f;

    /* renamed from: g */
    public boolean f21450g;

    /* renamed from: h */
    public final boolean f21451h;

    /* renamed from: i */
    public final boolean f21452i;

    /* renamed from: j */
    public int f21453j;

    /* renamed from: k */
    public boolean f21454k;

    /* renamed from: l */
    public int f21455l;

    /* renamed from: m */
    public int f21456m;

    /* renamed from: n */
    public int f21457n;

    /* renamed from: o */
    public int f21458o;

    public AbstractC1900l() {
        C13893xZ1 c13893xZ1 = new C13893xZ1(this, 27);
        C13132sr2 c13132sr2 = new C13132sr2(this, 27);
        this.f21446c = new HU1(c13893xZ1);
        this.f21447d = new HU1(c13132sr2);
        this.f21449f = false;
        this.f21450g = false;
        this.f21451h = true;
        this.f21452i = true;
    }

    /* renamed from: A */
    public static int m10400A(View view) {
        Rect rect = ((AE1) view.getLayoutParams()).f123b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    /* renamed from: H */
    public static int m10401H(View view) {
        return ((AE1) view.getLayoutParams()).f122a.getLayoutPosition();
    }

    /* renamed from: I */
    public static C14175zE1 m10402I(Context context, AttributeSet attributeSet, int i, int i2) {
        C14175zE1 c14175zE1 = new C14175zE1();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC10208aw1.f21582a, i, i2);
        c14175zE1.f61720a = obtainStyledAttributes.getInt(0, 1);
        c14175zE1.f61721b = obtainStyledAttributes.getInt(10, 1);
        c14175zE1.f61722c = obtainStyledAttributes.getBoolean(9, false);
        c14175zE1.f61723d = obtainStyledAttributes.getBoolean(11, false);
        obtainStyledAttributes.recycle();
        return c14175zE1;
    }

    /* renamed from: M */
    public static boolean m10403M(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    /* renamed from: N */
    public static void m10404N(View view, int i, int i2, int i3, int i4) {
        AE1 ae1 = (AE1) view.getLayoutParams();
        Rect rect = ae1.f123b;
        view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) ae1).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) ae1).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) ae1).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) ae1).bottomMargin);
    }

    /* renamed from: g */
    public static int m10405g(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i2, i3) : size : Math.min(size, Math.max(i2, i3));
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0018, code lost:
    
        if (r5 == 1073741824) goto L14;
     */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m10406w(int r4, int r5, int r6, int r7, boolean r8) {
        /*
            int r4 = r4 - r6
            r6 = 0
            int r4 = java.lang.Math.max(r6, r4)
            r0 = -2
            r1 = -1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            if (r8 == 0) goto L1d
            if (r7 < 0) goto L12
        L10:
            r5 = r3
            goto L30
        L12:
            if (r7 != r1) goto L1a
            if (r5 == r2) goto L22
            if (r5 == 0) goto L1a
            if (r5 == r3) goto L22
        L1a:
            r5 = r6
            r7 = r5
            goto L30
        L1d:
            if (r7 < 0) goto L20
            goto L10
        L20:
            if (r7 != r1) goto L24
        L22:
            r7 = r4
            goto L30
        L24:
            if (r7 != r0) goto L1a
            if (r5 == r2) goto L2e
            if (r5 != r3) goto L2b
            goto L2e
        L2b:
            r7 = r4
            r5 = r6
            goto L30
        L2e:
            r7 = r4
            r5 = r2
        L30:
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AbstractC1900l.m10406w(int, int, int, int, boolean):int");
    }

    /* renamed from: z */
    public static int m10407z(View view) {
        Rect rect = ((AE1) view.getLayoutParams()).f123b;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    /* renamed from: A0 */
    public abstract void mo1900A0(RecyclerView recyclerView, int i);

    /* renamed from: B */
    public final int m10408B() {
        RecyclerView recyclerView = this.f21445b;
        AbstractC1898j adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.getItemCount();
        }
        return 0;
    }

    /* renamed from: B0 */
    public final void m10409B0(C1895g c1895g) {
        C1895g c1895g2 = this.f21448e;
        if (c1895g2 != null && c1895g != c1895g2 && c1895g2.f21423e) {
            c1895g2.m10395i();
        }
        this.f21448e = c1895g;
        RecyclerView recyclerView = this.f21445b;
        RunnableC1904p runnableC1904p = recyclerView.mViewFlinger;
        runnableC1904p.f21481g.removeCallbacks(runnableC1904p);
        runnableC1904p.f21477c.abortAnimation();
        if (c1895g.f21426h) {
            AbstractC6925S.m30769z("RecyclerView", "An instance of " + c1895g.getClass().getSimpleName() + " was started more than once. Each instance of" + c1895g.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        c1895g.f21420b = recyclerView;
        c1895g.f21421c = this;
        int i = c1895g.f21419a;
        if (i == -1) {
            throw new IllegalArgumentException("Invalid target position");
        }
        recyclerView.mState.f6974a = i;
        c1895g.f21423e = true;
        c1895g.f21422d = true;
        c1895g.f21424f = recyclerView.mLayout.mo10327q(i);
        c1895g.f21420b.mViewFlinger.m10452b();
        c1895g.f21426h = true;
    }

    /* renamed from: C */
    public final int m10410C() {
        RecyclerView recyclerView = this.f21445b;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        return recyclerView.getLayoutDirection();
    }

    /* renamed from: C0 */
    public boolean mo10254C0() {
        return false;
    }

    /* renamed from: D */
    public final int m10411D() {
        RecyclerView recyclerView = this.f21445b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    /* renamed from: E */
    public final int m10412E() {
        RecyclerView recyclerView = this.f21445b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    /* renamed from: F */
    public final int m10413F() {
        RecyclerView recyclerView = this.f21445b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    /* renamed from: G */
    public final int m10414G() {
        RecyclerView recyclerView = this.f21445b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    /* renamed from: J */
    public int mo10256J(C1901m c1901m, JE1 je1) {
        return -1;
    }

    /* renamed from: K */
    public final void m10415K(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((AE1) view.getLayoutParams()).f123b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.f21445b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.f21445b.mTempRectF;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    /* renamed from: L */
    public abstract boolean mo10296L();

    /* renamed from: O */
    public void mo10342O(int i) {
        RecyclerView recyclerView = this.f21445b;
        if (recyclerView != null) {
            recyclerView.offsetChildrenHorizontal(i);
        }
    }

    /* renamed from: P */
    public void mo10344P(int i) {
        RecyclerView recyclerView = this.f21445b;
        if (recyclerView != null) {
            recyclerView.offsetChildrenVertical(i);
        }
    }

    /* renamed from: Q */
    public void mo10346Q() {
    }

    /* renamed from: R */
    public void mo10416R(RecyclerView recyclerView) {
    }

    /* renamed from: S */
    public abstract void mo10303S(RecyclerView recyclerView);

    /* renamed from: T */
    public abstract View mo10258T(View view, int i, C1901m c1901m, JE1 je1);

    /* renamed from: U */
    public void mo10306U(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f21445b;
        C1901m c1901m = recyclerView.mRecycler;
        JE1 je1 = recyclerView.mState;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z = true;
        if (!recyclerView.canScrollVertically(1) && !this.f21445b.canScrollVertically(-1) && !this.f21445b.canScrollHorizontally(-1) && !this.f21445b.canScrollHorizontally(1)) {
            z = false;
        }
        accessibilityEvent.setScrollable(z);
        AbstractC1898j abstractC1898j = this.f21445b.mAdapter;
        if (abstractC1898j != null) {
            accessibilityEvent.setItemCount(abstractC1898j.getItemCount());
        }
    }

    /* renamed from: V */
    public void mo317V(C1901m c1901m, JE1 je1, C1592Y2 c1592y2) {
        if (this.f21445b.canScrollVertically(-1) || this.f21445b.canScrollHorizontally(-1)) {
            c1592y2.m8360a(8192);
            c1592y2.m8378u(true);
        }
        if (this.f21445b.canScrollVertically(1) || this.f21445b.canScrollHorizontally(1)) {
            c1592y2.m8360a(4096);
            c1592y2.m8378u(true);
        }
        c1592y2.m8373p(C13132sr2.m34438Q(mo10256J(c1901m, je1), mo10289x(c1901m, je1), 0));
    }

    /* renamed from: W */
    public final void m10417W(C1592Y2 c1592y2, View view) {
        AbstractC1905q childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt == null || childViewHolderInt.isRemoved()) {
            return;
        }
        C1890b c1890b = this.f21444a;
        if (c1890b.f21375c.contains(childViewHolderInt.itemView)) {
            return;
        }
        RecyclerView recyclerView = this.f21445b;
        mo318X(recyclerView.mRecycler, recyclerView.mState, view, c1592y2);
    }

    /* renamed from: X */
    public void mo318X(C1901m c1901m, JE1 je1, View view, C1592Y2 c1592y2) {
    }

    /* renamed from: Y */
    public void mo10260Y(int i, int i2) {
    }

    /* renamed from: Z */
    public void mo10262Z() {
    }

    /* renamed from: a0 */
    public void mo10263a0(int i, int i2) {
    }

    /* renamed from: b */
    public final void m10418b(View view, int i, boolean z) {
        AbstractC1905q childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (z || childViewHolderInt.isRemoved()) {
            C10456cU1 c10456cU1 = this.f21445b.mViewInfoStore.f9635a;
            Kn2 kn2 = (Kn2) c10456cU1.get(childViewHolderInt);
            if (kn2 == null) {
                kn2 = Kn2.m4189a();
                c10456cU1.put(childViewHolderInt, kn2);
            }
            kn2.f8197a |= 1;
        } else {
            this.f21445b.mViewInfoStore.m4822c(childViewHolderInt);
        }
        AE1 ae1 = (AE1) view.getLayoutParams();
        if (childViewHolderInt.wasReturnedFromScrap() || childViewHolderInt.isScrap()) {
            if (childViewHolderInt.isScrap()) {
                childViewHolderInt.unScrap();
            } else {
                childViewHolderInt.clearReturnedFromScrapFlag();
            }
            this.f21444a.m10374b(view, i, view.getLayoutParams(), false);
        } else if (view.getParent() == this.f21445b) {
            C1890b c1890b = this.f21444a;
            C8069rw c8069rw = c1890b.f21374b;
            int indexOfChild = ((RecyclerView) c1890b.f21373a.f7670b).indexOfChild(view);
            int m33996c = (indexOfChild == -1 || c8069rw.m33998e(indexOfChild)) ? -1 : indexOfChild - c8069rw.m33996c(indexOfChild);
            if (i == -1) {
                i = this.f21444a.m10377e();
            }
            if (m33996c == -1) {
                StringBuilder sb = new StringBuilder("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                sb.append(this.f21445b.indexOfChild(view));
                throw new IllegalStateException(AbstractC8323vk.m35200k(this.f21445b, sb));
            }
            if (m33996c != i) {
                AbstractC1900l abstractC1900l = this.f21445b.mLayout;
                View m10427u = abstractC1900l.m10427u(m33996c);
                if (m10427u == null) {
                    throw new IllegalArgumentException("Cannot move a child from non-existing index:" + m33996c + abstractC1900l.f21445b.toString());
                }
                abstractC1900l.m10427u(m33996c);
                abstractC1900l.f21444a.m10375c(m33996c);
                AE1 ae12 = (AE1) m10427u.getLayoutParams();
                AbstractC1905q childViewHolderInt2 = RecyclerView.getChildViewHolderInt(m10427u);
                if (childViewHolderInt2.isRemoved()) {
                    C10456cU1 c10456cU12 = abstractC1900l.f21445b.mViewInfoStore.f9635a;
                    Kn2 kn22 = (Kn2) c10456cU12.get(childViewHolderInt2);
                    if (kn22 == null) {
                        kn22 = Kn2.m4189a();
                        c10456cU12.put(childViewHolderInt2, kn22);
                    }
                    kn22.f8197a = 1 | kn22.f8197a;
                } else {
                    abstractC1900l.f21445b.mViewInfoStore.m4822c(childViewHolderInt2);
                }
                abstractC1900l.f21444a.m10374b(m10427u, i, ae12, childViewHolderInt2.isRemoved());
            }
        } else {
            this.f21444a.m10373a(view, i, false);
            ae1.f124c = true;
            C1895g c1895g = this.f21448e;
            if (c1895g != null && c1895g.f21423e && c1895g.f21420b.getChildLayoutPosition(view) == c1895g.f21419a) {
                c1895g.f21424f = view;
                if (RecyclerView.sVerboseLoggingEnabled) {
                    Log.d("RecyclerView", "smooth scroll target view has been attached");
                }
            }
        }
        if (ae1.f125d) {
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d("RecyclerView", "consuming pending invalidate on child " + ae1.f122a);
            }
            childViewHolderInt.itemView.invalidate();
            ae1.f125d = false;
        }
    }

    /* renamed from: b0 */
    public void mo10264b0(int i, int i2) {
    }

    /* renamed from: c */
    public void mo10313c(String str) {
        RecyclerView recyclerView = this.f21445b;
        if (recyclerView != null) {
            recyclerView.assertNotInLayoutOrScroll(str);
        }
    }

    /* renamed from: c0 */
    public void mo10265c0(int i, int i2) {
    }

    /* renamed from: d */
    public abstract boolean mo10315d();

    /* renamed from: d0 */
    public abstract void mo10266d0(C1901m c1901m, JE1 je1);

    /* renamed from: e */
    public abstract boolean mo10317e();

    /* renamed from: e0 */
    public abstract void mo10267e0(JE1 je1);

    /* renamed from: f */
    public boolean mo10269f(AE1 ae1) {
        return ae1 != null;
    }

    /* renamed from: f0 */
    public void mo10318f0(Parcelable parcelable) {
    }

    /* renamed from: g0 */
    public Parcelable mo10320g0() {
        return null;
    }

    /* renamed from: h */
    public void mo10322h(int i, int i2, JE1 je1, C1893e c1893e) {
    }

    /* renamed from: h0 */
    public void mo10360h0(int i) {
    }

    /* renamed from: i */
    public void mo10324i(int i, C1893e c1893e) {
    }

    /* renamed from: i0 */
    public boolean mo319i0(C1901m c1901m, JE1 je1, int i, Bundle bundle) {
        int m10414G;
        int m10412E;
        int i2;
        int i3;
        if (this.f21445b == null) {
            return false;
        }
        int i4 = this.f21458o;
        int i5 = this.f21457n;
        Rect rect = new Rect();
        if (this.f21445b.getMatrix().isIdentity() && this.f21445b.getGlobalVisibleRect(rect)) {
            i4 = rect.height();
            i5 = rect.width();
        }
        if (i == 4096) {
            m10414G = this.f21445b.canScrollVertically(1) ? (i4 - m10414G()) - m10411D() : 0;
            if (this.f21445b.canScrollHorizontally(1)) {
                m10412E = (i5 - m10412E()) - m10413F();
                i2 = m10414G;
                i3 = m10412E;
            }
            i2 = m10414G;
            i3 = 0;
        } else if (i != 8192) {
            i3 = 0;
            i2 = 0;
        } else {
            m10414G = this.f21445b.canScrollVertically(-1) ? -((i4 - m10414G()) - m10411D()) : 0;
            if (this.f21445b.canScrollHorizontally(-1)) {
                m10412E = -((i5 - m10412E()) - m10413F());
                i2 = m10414G;
                i3 = m10412E;
            }
            i2 = m10414G;
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return false;
        }
        this.f21445b.smoothScrollBy(i3, i2, null, Integer.MIN_VALUE, true);
        return true;
    }

    /* renamed from: j */
    public abstract int mo10325j(JE1 je1);

    /* renamed from: j0 */
    public final void m10419j0(C1901m c1901m) {
        for (int m10428v = m10428v() - 1; m10428v >= 0; m10428v--) {
            if (!RecyclerView.getChildViewHolderInt(m10427u(m10428v)).shouldIgnore()) {
                View m10427u = m10427u(m10428v);
                m10422m0(m10428v);
                c1901m.m10443j(m10427u);
            }
        }
    }

    /* renamed from: k */
    public abstract int mo10272k(JE1 je1);

    /* renamed from: k0 */
    public final void m10420k0(C1901m c1901m) {
        ArrayList arrayList = c1901m.f21459a;
        int size = arrayList.size();
        for (int i = size - 1; i >= 0; i--) {
            View view = ((AbstractC1905q) arrayList.get(i)).itemView;
            AbstractC1905q childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.setIsRecyclable(false);
                if (childViewHolderInt.isTmpDetached()) {
                    this.f21445b.removeDetachedView(view, false);
                }
                AbstractC1899k abstractC1899k = this.f21445b.mItemAnimator;
                if (abstractC1899k != null) {
                    abstractC1899k.mo5609d(childViewHolderInt);
                }
                childViewHolderInt.setIsRecyclable(true);
                AbstractC1905q childViewHolderInt2 = RecyclerView.getChildViewHolderInt(view);
                childViewHolderInt2.mScrapContainer = null;
                childViewHolderInt2.mInChangeScrap = false;
                childViewHolderInt2.clearReturnedFromScrapFlag();
                c1901m.m10444k(childViewHolderInt2);
            }
        }
        arrayList.clear();
        ArrayList arrayList2 = c1901m.f21460b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.f21445b.invalidate();
        }
    }

    /* renamed from: l */
    public abstract int mo10274l(JE1 je1);

    /* renamed from: l0 */
    public final void m10421l0(View view, C1901m c1901m) {
        C1890b c1890b = this.f21444a;
        K71 k71 = c1890b.f21373a;
        int i = c1890b.f21376d;
        if (i == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            c1890b.f21376d = 1;
            c1890b.f21377e = view;
            int indexOfChild = ((RecyclerView) k71.f7670b).indexOfChild(view);
            if (indexOfChild >= 0) {
                if (c1890b.f21374b.m34002i(indexOfChild)) {
                    c1890b.m10382j(view);
                }
                k71.m3997y(indexOfChild);
            }
            c1890b.f21376d = 0;
            c1890b.f21377e = null;
            c1901m.m10443j(view);
        } catch (Throwable th) {
            c1890b.f21376d = 0;
            c1890b.f21377e = null;
            throw th;
        }
    }

    /* renamed from: m */
    public abstract int mo10326m(JE1 je1);

    /* renamed from: m0 */
    public final void m10422m0(int i) {
        if (m10427u(i) != null) {
            C1890b c1890b = this.f21444a;
            K71 k71 = c1890b.f21373a;
            int i2 = c1890b.f21376d;
            if (i2 == 1) {
                throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
            }
            if (i2 == 2) {
                throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
            }
            try {
                int m10378f = c1890b.m10378f(i);
                View childAt = ((RecyclerView) k71.f7670b).getChildAt(m10378f);
                if (childAt != null) {
                    c1890b.f21376d = 1;
                    c1890b.f21377e = childAt;
                    if (c1890b.f21374b.m34002i(m10378f)) {
                        c1890b.m10382j(childAt);
                    }
                    k71.m3997y(m10378f);
                }
                c1890b.f21376d = 0;
                c1890b.f21377e = null;
            } catch (Throwable th) {
                c1890b.f21376d = 0;
                c1890b.f21377e = null;
                throw th;
            }
        }
    }

    /* renamed from: n */
    public abstract int mo10277n(JE1 je1);

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ab, code lost:
    
        if ((r5.bottom - r10) > r2) goto L28;
     */
    /* renamed from: n0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo320n0(androidx.recyclerview.widget.RecyclerView r9, android.view.View r10, android.graphics.Rect r11, boolean r12, boolean r13) {
        /*
            r8 = this;
            int r0 = r8.m10412E()
            int r1 = r8.m10414G()
            int r2 = r8.f21457n
            int r3 = r8.m10413F()
            int r2 = r2 - r3
            int r3 = r8.f21458o
            int r4 = r8.m10411D()
            int r3 = r3 - r4
            int r4 = r10.getLeft()
            int r5 = r11.left
            int r4 = r4 + r5
            int r5 = r10.getScrollX()
            int r4 = r4 - r5
            int r5 = r10.getTop()
            int r6 = r11.top
            int r5 = r5 + r6
            int r10 = r10.getScrollY()
            int r5 = r5 - r10
            int r10 = r11.width()
            int r10 = r10 + r4
            int r11 = r11.height()
            int r11 = r11 + r5
            int r4 = r4 - r0
            r0 = 0
            int r6 = java.lang.Math.min(r0, r4)
            int r5 = r5 - r1
            int r1 = java.lang.Math.min(r0, r5)
            int r10 = r10 - r2
            int r2 = java.lang.Math.max(r0, r10)
            int r11 = r11 - r3
            int r11 = java.lang.Math.max(r0, r11)
            int r3 = r8.m10410C()
            r7 = 1
            if (r3 != r7) goto L5c
            if (r2 == 0) goto L57
            goto L64
        L57:
            int r2 = java.lang.Math.max(r6, r10)
            goto L64
        L5c:
            if (r6 == 0) goto L5f
            goto L63
        L5f:
            int r6 = java.lang.Math.min(r4, r2)
        L63:
            r2 = r6
        L64:
            if (r1 == 0) goto L67
            goto L6b
        L67:
            int r1 = java.lang.Math.min(r5, r11)
        L6b:
            int[] r10 = new int[]{r2, r1}
            r11 = r10[r0]
            r10 = r10[r7]
            if (r13 == 0) goto Lae
            android.view.View r13 = r9.getFocusedChild()
            if (r13 != 0) goto L7c
            goto Lb3
        L7c:
            int r1 = r8.m10412E()
            int r2 = r8.m10414G()
            int r3 = r8.f21457n
            int r4 = r8.m10413F()
            int r3 = r3 - r4
            int r4 = r8.f21458o
            int r5 = r8.m10411D()
            int r4 = r4 - r5
            androidx.recyclerview.widget.RecyclerView r5 = r8.f21445b
            android.graphics.Rect r5 = r5.mTempRect
            r8.mo10432y(r13, r5)
            int r13 = r5.left
            int r13 = r13 - r11
            if (r13 >= r3) goto Lb3
            int r13 = r5.right
            int r13 = r13 - r11
            if (r13 <= r1) goto Lb3
            int r13 = r5.top
            int r13 = r13 - r10
            if (r13 >= r4) goto Lb3
            int r13 = r5.bottom
            int r13 = r13 - r10
            if (r13 > r2) goto Lae
            goto Lb3
        Lae:
            if (r11 != 0) goto Lb4
            if (r10 == 0) goto Lb3
            goto Lb4
        Lb3:
            return r0
        Lb4:
            if (r12 == 0) goto Lba
            r9.scrollBy(r11, r10)
            return r7
        Lba:
            r9.smoothScrollBy(r11, r10)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AbstractC1900l.mo320n0(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
    }

    /* renamed from: o */
    public abstract int mo10279o(JE1 je1);

    /* renamed from: o0 */
    public final void m10423o0() {
        RecyclerView recyclerView = this.f21445b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    /* renamed from: p */
    public final void m10424p(C1901m c1901m) {
        for (int m10428v = m10428v() - 1; m10428v >= 0; m10428v--) {
            View m10427u = m10427u(m10428v);
            AbstractC1905q childViewHolderInt = RecyclerView.getChildViewHolderInt(m10427u);
            if (childViewHolderInt.shouldIgnore()) {
                if (RecyclerView.sVerboseLoggingEnabled) {
                    Log.d("RecyclerView", "ignoring view " + childViewHolderInt);
                }
            } else if (!childViewHolderInt.isInvalid() || childViewHolderInt.isRemoved() || this.f21445b.mAdapter.hasStableIds()) {
                m10427u(m10428v);
                this.f21444a.m10375c(m10428v);
                c1901m.m10445l(m10427u);
                this.f21445b.mViewInfoStore.m4822c(childViewHolderInt);
            } else {
                m10422m0(m10428v);
                c1901m.m10444k(childViewHolderInt);
            }
        }
    }

    /* renamed from: p0 */
    public abstract int mo10281p0(int i, JE1 je1, C1901m c1901m);

    /* renamed from: q */
    public View mo10327q(int i) {
        int m10428v = m10428v();
        for (int i2 = 0; i2 < m10428v; i2++) {
            View m10427u = m10427u(i2);
            AbstractC1905q childViewHolderInt = RecyclerView.getChildViewHolderInt(m10427u);
            if (childViewHolderInt != null && childViewHolderInt.getLayoutPosition() == i && !childViewHolderInt.shouldIgnore() && (this.f21445b.mState.f6980g || !childViewHolderInt.isRemoved())) {
                return m10427u;
            }
        }
        return null;
    }

    /* renamed from: q0 */
    public abstract void mo10328q0(int i);

    /* renamed from: r */
    public abstract AE1 mo10284r();

    /* renamed from: r0 */
    public abstract int mo10285r0(int i, JE1 je1, C1901m c1901m);

    /* renamed from: s */
    public AE1 mo10286s(Context context, AttributeSet attributeSet) {
        return new AE1(context, attributeSet);
    }

    /* renamed from: s0 */
    public final void m10425s0(RecyclerView recyclerView) {
        m10426t0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    /* renamed from: t */
    public AE1 mo10287t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof AE1 ? new AE1((AE1) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new AE1((ViewGroup.MarginLayoutParams) layoutParams) : new AE1(layoutParams);
    }

    /* renamed from: t0 */
    public final void m10426t0(int i, int i2) {
        this.f21457n = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.f21455l = mode;
        if (mode == 0 && !RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
            this.f21457n = 0;
        }
        this.f21458o = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.f21456m = mode2;
        if (mode2 != 0 || RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
            return;
        }
        this.f21458o = 0;
    }

    /* renamed from: u */
    public final View m10427u(int i) {
        C1890b c1890b = this.f21444a;
        if (c1890b != null) {
            return c1890b.m10376d(i);
        }
        return null;
    }

    /* renamed from: u0 */
    public void mo10288u0(Rect rect, int i, int i2) {
        int m10413F = m10413F() + m10412E() + rect.width();
        int m10411D = m10411D() + m10414G() + rect.height();
        RecyclerView recyclerView = this.f21445b;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        this.f21445b.setMeasuredDimension(m10405g(i, m10413F, recyclerView.getMinimumWidth()), m10405g(i2, m10411D, this.f21445b.getMinimumHeight()));
    }

    /* renamed from: v */
    public final int m10428v() {
        C1890b c1890b = this.f21444a;
        if (c1890b != null) {
            return c1890b.m10377e();
        }
        return 0;
    }

    /* renamed from: v0 */
    public final void m10429v0(int i, int i2) {
        int m10428v = m10428v();
        if (m10428v == 0) {
            this.f21445b.defaultOnMeasure(i, i2);
            return;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < m10428v; i7++) {
            View m10427u = m10427u(i7);
            Rect rect = this.f21445b.mTempRect;
            mo10432y(m10427u, rect);
            int i8 = rect.left;
            if (i8 < i6) {
                i6 = i8;
            }
            int i9 = rect.right;
            if (i9 > i3) {
                i3 = i9;
            }
            int i10 = rect.top;
            if (i10 < i4) {
                i4 = i10;
            }
            int i11 = rect.bottom;
            if (i11 > i5) {
                i5 = i11;
            }
        }
        this.f21445b.mTempRect.set(i6, i4, i3, i5);
        mo10288u0(this.f21445b.mTempRect, i, i2);
    }

    /* renamed from: w0 */
    public final void m10430w0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f21445b = null;
            this.f21444a = null;
            this.f21457n = 0;
            this.f21458o = 0;
        } else {
            this.f21445b = recyclerView;
            this.f21444a = recyclerView.mChildHelper;
            this.f21457n = recyclerView.getWidth();
            this.f21458o = recyclerView.getHeight();
        }
        this.f21455l = 1073741824;
        this.f21456m = 1073741824;
    }

    /* renamed from: x */
    public int mo10289x(C1901m c1901m, JE1 je1) {
        return -1;
    }

    /* renamed from: x0 */
    public final boolean m10431x0(View view, int i, int i2, AE1 ae1) {
        return (!view.isLayoutRequested() && this.f21451h && m10403M(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) ae1).width) && m10403M(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) ae1).height)) ? false : true;
    }

    /* renamed from: y */
    public void mo10432y(View view, Rect rect) {
        RecyclerView.getDecoratedBoundsWithMarginsInt(view, rect);
    }

    /* renamed from: y0 */
    public boolean mo10329y0() {
        return false;
    }

    /* renamed from: z0 */
    public final boolean m10433z0(View view, int i, int i2, AE1 ae1) {
        return (this.f21451h && m10403M(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) ae1).width) && m10403M(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) ae1).height)) ? false : true;
    }
}
