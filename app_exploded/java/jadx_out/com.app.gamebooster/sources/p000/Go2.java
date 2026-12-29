package p000;

import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.AbstractC1898j;
import androidx.recyclerview.widget.AbstractC1899k;
import androidx.recyclerview.widget.AbstractC1900l;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Go2 extends ViewGroup {

    /* renamed from: a */
    public final Rect f5259a;

    /* renamed from: b */
    public final Rect f5260b;

    /* renamed from: c */
    public final C14100yo2 f5261c;

    /* renamed from: d */
    public int f5262d;

    /* renamed from: e */
    public boolean f5263e;

    /* renamed from: f */
    public final C13938xo2 f5264f;

    /* renamed from: g */
    public final Ao2 f5265g;

    /* renamed from: h */
    public int f5266h;

    /* renamed from: i */
    public Parcelable f5267i;

    /* renamed from: j */
    public final Eo2 f5268j;

    /* renamed from: k */
    public final Do2 f5269k;

    /* renamed from: l */
    public final C13380uN1 f5270l;

    /* renamed from: m */
    public final C14100yo2 f5271m;

    /* renamed from: n */
    public final C0941O5 f5272n;

    /* renamed from: o */
    public final C13925xk1 f5273o;

    /* renamed from: p */
    public AbstractC1899k f5274p;

    /* renamed from: q */
    public boolean f5275q;

    /* renamed from: r */
    public boolean f5276r;

    /* renamed from: s */
    public int f5277s;

    /* renamed from: t */
    public final RQ1 f5278t;

    public Go2(S92 s92) {
        super(s92);
        this.f5259a = new Rect();
        this.f5260b = new Rect();
        C14100yo2 c14100yo2 = new C14100yo2();
        this.f5261c = c14100yo2;
        this.f5263e = false;
        this.f5264f = new C13938xo2(this, 0);
        this.f5266h = -1;
        this.f5274p = null;
        this.f5275q = false;
        this.f5276r = true;
        this.f5277s = -1;
        this.f5278t = new RQ1(this);
        Eo2 eo2 = new Eo2(this, s92);
        this.f5268j = eo2;
        eo2.setId(View.generateViewId());
        this.f5268j.setDescendantFocusability(131072);
        Ao2 ao2 = new Ao2(this);
        this.f5265g = ao2;
        this.f5268j.setLayoutManager(ao2);
        this.f5268j.setScrollingTouchSlop(1);
        int[] iArr = AbstractC9507Pv1.f12041a;
        TypedArray obtainStyledAttributes = s92.obtainStyledAttributes((AttributeSet) null, iArr);
        AbstractC13935xn2.m35856p(this, s92, iArr, null, obtainStyledAttributes, 0, 0);
        try {
            setOrientation(obtainStyledAttributes.getInt(0, 0));
            obtainStyledAttributes.recycle();
            this.f5268j.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.f5268j.addOnChildAttachStateChangeListener(new C14262zo2());
            C13380uN1 c13380uN1 = new C13380uN1(this);
            this.f5270l = c13380uN1;
            this.f5272n = new C0941O5(c13380uN1, 16);
            Do2 do2 = new Do2(this);
            this.f5269k = do2;
            do2.m10454a(this.f5268j);
            this.f5268j.addOnScrollListener(this.f5270l);
            C14100yo2 c14100yo22 = new C14100yo2();
            this.f5271m = c14100yo22;
            this.f5270l.f58391a = c14100yo22;
            C14100yo2 c14100yo23 = new C14100yo2(0, this);
            C14100yo2 c14100yo24 = new C14100yo2(1, this);
            ((ArrayList) c14100yo22.f61429b).add(c14100yo23);
            ((ArrayList) this.f5271m.f61429b).add(c14100yo24);
            RQ1 rq1 = this.f5278t;
            Eo2 eo22 = this.f5268j;
            rq1.getClass();
            eo22.setImportantForAccessibility(2);
            rq1.f13111c = new C13938xo2(rq1, 1);
            Go2 go2 = (Go2) rq1.f13112d;
            if (go2.getImportantForAccessibility() == 0) {
                go2.setImportantForAccessibility(1);
            }
            ((ArrayList) this.f5271m.f61429b).add(c14100yo2);
            C13925xk1 c13925xk1 = new C13925xk1(this.f5265g);
            this.f5273o = c13925xk1;
            ((ArrayList) this.f5271m.f61429b).add(c13925xk1);
            Eo2 eo23 = this.f5268j;
            attachViewToParent(eo23, 0, eo23.getLayoutParams());
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* renamed from: a */
    public final void m2792a() {
        AbstractC1898j adapter;
        if (this.f5266h == -1 || (adapter = getAdapter()) == null) {
            return;
        }
        if (this.f5267i != null) {
            this.f5267i = null;
        }
        int max = Math.max(0, Math.min(this.f5266h, adapter.getItemCount() - 1));
        this.f5262d = max;
        this.f5266h = -1;
        this.f5268j.scrollToPosition(max);
        this.f5278t.m6395s();
    }

    /* renamed from: b */
    public final void m2793b(int i, boolean z) {
        Object obj = this.f5272n.f10640b;
        m2794c(i, z);
    }

    /* renamed from: c */
    public final void m2794c(int i, boolean z) {
        C14100yo2 c14100yo2;
        AbstractC1898j adapter = getAdapter();
        if (adapter == null) {
            if (this.f5266h != -1) {
                this.f5266h = Math.max(i, 0);
                return;
            }
            return;
        }
        if (adapter.getItemCount() <= 0) {
            return;
        }
        int min = Math.min(Math.max(i, 0), adapter.getItemCount() - 1);
        int i2 = this.f5262d;
        if (min == i2 && this.f5270l.f58396f == 0) {
            return;
        }
        if (min == i2 && z) {
            return;
        }
        double d = i2;
        this.f5262d = min;
        this.f5278t.m6395s();
        C13380uN1 c13380uN1 = this.f5270l;
        if (c13380uN1.f58396f != 0) {
            c13380uN1.m34880c();
            C13217tN1 c13217tN1 = c13380uN1.f58397g;
            d = c13217tN1.f57680b + c13217tN1.f57679a;
        }
        C13380uN1 c13380uN12 = this.f5270l;
        c13380uN12.getClass();
        c13380uN12.f58395e = z ? 2 : 3;
        boolean z2 = c13380uN12.f58399i != min;
        c13380uN12.f58399i = min;
        c13380uN12.m34878a(2);
        if (z2 && (c14100yo2 = c13380uN12.f58391a) != null) {
            c14100yo2.onPageSelected(min);
        }
        if (!z) {
            this.f5268j.scrollToPosition(min);
            return;
        }
        double d2 = min;
        if (Math.abs(d2 - d) <= 3.0d) {
            this.f5268j.smoothScrollToPosition(min);
            return;
        }
        this.f5268j.scrollToPosition(d2 > d ? min - 3 : min + 3);
        Eo2 eo2 = this.f5268j;
        eo2.post(new RunnableC8598zt(min, eo2));
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.f5268j.canScrollHorizontally(i);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.f5268j.canScrollVertically(i);
    }

    /* renamed from: d */
    public final void m2795d() {
        Do2 do2 = this.f5269k;
        if (do2 == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        View mo1645c = do2.mo1645c(this.f5265g);
        if (mo1645c == null) {
            return;
        }
        this.f5265g.getClass();
        int m10401H = AbstractC1900l.m10401H(mo1645c);
        if (m10401H != this.f5262d && getScrollState() == 0) {
            this.f5271m.onPageSelected(m10401H);
        }
        this.f5263e = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        Parcelable parcelable = (Parcelable) sparseArray.get(getId());
        if (parcelable instanceof Fo2) {
            int i = ((Fo2) parcelable).f4531a;
            sparseArray.put(this.f5268j.getId(), (Parcelable) sparseArray.get(i));
            sparseArray.remove(i);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        m2792a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.f5278t.getClass();
        this.f5278t.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public AbstractC1898j getAdapter() {
        return this.f5268j.getAdapter();
    }

    public int getCurrentItem() {
        return this.f5262d;
    }

    public int getItemDecorationCount() {
        return this.f5268j.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.f5277s;
    }

    public int getOrientation() {
        return this.f5265g.f21334p == 1 ? 1 : 0;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        int orientation = getOrientation();
        Eo2 eo2 = this.f5268j;
        if (orientation == 0) {
            height = eo2.getWidth() - eo2.getPaddingLeft();
            paddingBottom = eo2.getPaddingRight();
        } else {
            height = eo2.getHeight() - eo2.getPaddingTop();
            paddingBottom = eo2.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f5270l.f58396f;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        int i2;
        int itemCount;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        Go2 go2 = (Go2) this.f5278t.f13112d;
        if (go2.getAdapter() == null) {
            i = 0;
            i2 = 0;
        } else if (go2.getOrientation() == 1) {
            i = go2.getAdapter().getItemCount();
            i2 = 1;
        } else {
            i2 = go2.getAdapter().getItemCount();
            i = 1;
        }
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) C13132sr2.m34438Q(i, i2, 0).f57279b);
        AbstractC1898j adapter = go2.getAdapter();
        if (adapter == null || (itemCount = adapter.getItemCount()) == 0 || !go2.f5276r) {
            return;
        }
        if (go2.f5262d > 0) {
            accessibilityNodeInfo.addAction(8192);
        }
        if (go2.f5262d < itemCount - 1) {
            accessibilityNodeInfo.addAction(4096);
        }
        accessibilityNodeInfo.setScrollable(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = this.f5268j.getMeasuredWidth();
        int measuredHeight = this.f5268j.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.f5259a;
        rect.left = paddingLeft;
        rect.right = (i3 - i) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i4 - i2) - getPaddingBottom();
        Rect rect2 = this.f5260b;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.f5268j.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.f5263e) {
            m2795d();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        measureChild(this.f5268j, i, i2);
        int measuredWidth = this.f5268j.getMeasuredWidth();
        int measuredHeight = this.f5268j.getMeasuredHeight();
        int measuredState = this.f5268j.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Fo2)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Fo2 fo2 = (Fo2) parcelable;
        super.onRestoreInstanceState(fo2.getSuperState());
        this.f5266h = fo2.f4532b;
        this.f5267i = fo2.f4533c;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Fo2 fo2 = new Fo2(super.onSaveInstanceState());
        fo2.f4531a = this.f5268j.getId();
        int i = this.f5266h;
        if (i == -1) {
            i = this.f5262d;
        }
        fo2.f4532b = i;
        Parcelable parcelable = this.f5267i;
        if (parcelable != null) {
            fo2.f4533c = parcelable;
            return fo2;
        }
        this.f5268j.getAdapter();
        return fo2;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException(Go2.class.getSimpleName().concat(" does not support direct child views"));
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        this.f5278t.getClass();
        if (i != 8192 && i != 4096) {
            return super.performAccessibilityAction(i, bundle);
        }
        RQ1 rq1 = this.f5278t;
        Go2 go2 = (Go2) rq1.f13112d;
        if (i != 8192 && i != 4096) {
            throw new IllegalStateException();
        }
        int currentItem = i == 8192 ? go2.getCurrentItem() - 1 : go2.getCurrentItem() + 1;
        Go2 go22 = (Go2) rq1.f13112d;
        if (go22.f5276r) {
            go22.m2794c(currentItem, true);
        }
        return true;
    }

    public void setAdapter(AbstractC1898j abstractC1898j) {
        AbstractC1898j adapter = this.f5268j.getAdapter();
        RQ1 rq1 = this.f5278t;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver((C13938xo2) rq1.f13111c);
        } else {
            rq1.getClass();
        }
        C13938xo2 c13938xo2 = this.f5264f;
        if (adapter != null) {
            adapter.unregisterAdapterDataObserver(c13938xo2);
        }
        this.f5268j.setAdapter(abstractC1898j);
        this.f5262d = 0;
        m2792a();
        RQ1 rq12 = this.f5278t;
        rq12.m6395s();
        if (abstractC1898j != null) {
            abstractC1898j.registerAdapterDataObserver((C13938xo2) rq12.f13111c);
        }
        if (abstractC1898j != null) {
            abstractC1898j.registerAdapterDataObserver(c13938xo2);
        }
    }

    public void setCurrentItem(int i) {
        m2793b(i, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        super.setLayoutDirection(i);
        this.f5278t.m6395s();
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1 && i != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.f5277s = i;
        this.f5268j.requestLayout();
    }

    public void setOrientation(int i) {
        this.f5265g.m10316d1(i);
        this.f5278t.m6395s();
    }

    public void setPageTransformer(Co2 co2) {
        if (co2 != null) {
            if (!this.f5275q) {
                this.f5274p = this.f5268j.getItemAnimator();
                this.f5275q = true;
            }
            this.f5268j.setItemAnimator(null);
        } else if (this.f5275q) {
            this.f5268j.setItemAnimator(this.f5274p);
            this.f5274p = null;
            this.f5275q = false;
        }
        C13925xk1 c13925xk1 = this.f5273o;
        if (co2 == ((Co2) c13925xk1.f60566c)) {
            return;
        }
        c13925xk1.f60566c = co2;
        if (co2 == null) {
            return;
        }
        C13380uN1 c13380uN1 = this.f5270l;
        c13380uN1.m34880c();
        C13217tN1 c13217tN1 = c13380uN1.f58397g;
        double d = c13217tN1.f57680b + c13217tN1.f57679a;
        int i = (int) d;
        float f = (float) (d - i);
        this.f5273o.onPageScrolled(i, f, Math.round(getPageSize() * f));
    }

    public void setUserInputEnabled(boolean z) {
        this.f5276r = z;
        this.f5278t.m6395s();
    }
}
