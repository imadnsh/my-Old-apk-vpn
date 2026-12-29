package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import java.util.WeakHashMap;
import p000.AbstractC12302nn2;
import p000.AbstractC12602pe0;
import p000.AbstractC12631pn2;
import p000.AbstractC13935xn2;
import p000.At2;
import p000.Bt2;
import p000.C0672K3;
import p000.C11342ht2;
import p000.C12434oc2;
import p000.C13576vc2;
import p000.C14115yt2;
import p000.C8189ti;
import p000.C8277v3;
import p000.C8477y3;
import p000.C8545z3;
import p000.C9670Sw0;
import p000.Ct2;
import p000.Dt2;
import p000.Et2;
import p000.F71;
import p000.G71;
import p000.HZ0;
import p000.InterfaceC0829MM;
import p000.InterfaceC0893NM;
import p000.InterfaceC8413x3;
import p000.Lo2;
import p000.MenuC12588pZ0;
import p000.Mt2;
import p000.Qt2;
import p000.RunnableC8344w3;

@SuppressLint({"UnknownNullness"})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class ActionBarOverlayLayout extends ViewGroup implements InterfaceC0829MM, F71, G71 {

    /* renamed from: C */
    public static final int[] f20445C = {2130968581, R.attr.windowContentOverlay};

    /* renamed from: D */
    public static final Qt2 f20446D;

    /* renamed from: E */
    public static final Rect f20447E;

    /* renamed from: A */
    public final C8189ti f20448A;

    /* renamed from: B */
    public final C8545z3 f20449B;

    /* renamed from: a */
    public int f20450a;

    /* renamed from: b */
    public int f20451b;

    /* renamed from: c */
    public ContentFrameLayout f20452c;

    /* renamed from: d */
    public ActionBarContainer f20453d;

    /* renamed from: e */
    public InterfaceC0893NM f20454e;

    /* renamed from: f */
    public Drawable f20455f;

    /* renamed from: g */
    public boolean f20456g;

    /* renamed from: h */
    public boolean f20457h;

    /* renamed from: i */
    public boolean f20458i;

    /* renamed from: j */
    public boolean f20459j;

    /* renamed from: k */
    public int f20460k;

    /* renamed from: l */
    public int f20461l;

    /* renamed from: m */
    public final Rect f20462m;

    /* renamed from: n */
    public final Rect f20463n;

    /* renamed from: o */
    public final Rect f20464o;

    /* renamed from: p */
    public final Rect f20465p;

    /* renamed from: q */
    public Qt2 f20466q;

    /* renamed from: r */
    public Qt2 f20467r;

    /* renamed from: s */
    public Qt2 f20468s;

    /* renamed from: t */
    public Qt2 f20469t;

    /* renamed from: u */
    public InterfaceC8413x3 f20470u;

    /* renamed from: v */
    public OverScroller f20471v;

    /* renamed from: w */
    public ViewPropertyAnimator f20472w;

    /* renamed from: x */
    public final C8277v3 f20473x;

    /* renamed from: y */
    public final RunnableC8344w3 f20474y;

    /* renamed from: z */
    public final RunnableC8344w3 f20475z;

    static {
        int i = Build.VERSION.SDK_INT;
        Et2 dt2 = i >= 34 ? new Dt2() : i >= 31 ? new Ct2() : i >= 30 ? new Bt2() : i >= 29 ? new At2() : new C14115yt2();
        dt2.mo357g(C9670Sw0.m6813c(0, 1, 0, 1));
        f20446D = dt2.mo353b();
        f20447E = new Rect();
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20451b = 0;
        this.f20462m = new Rect();
        this.f20463n = new Rect();
        this.f20464o = new Rect();
        this.f20465p = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        Qt2 qt2 = Qt2.f12763b;
        this.f20466q = qt2;
        this.f20467r = qt2;
        this.f20468s = qt2;
        this.f20469t = qt2;
        this.f20473x = new C8277v3(this, 0);
        this.f20474y = new RunnableC8344w3(this, 0);
        this.f20475z = new RunnableC8344w3(this, 1);
        m9390f(context);
        this.f20448A = new C8189ti();
        C8545z3 c8545z3 = new C8545z3(context);
        c8545z3.setWillNotDraw(true);
        this.f20449B = c8545z3;
        addView(c8545z3);
    }

    /* renamed from: a */
    public static boolean m9388a(View view, Rect rect, boolean z) {
        boolean z2;
        C8477y3 c8477y3 = (C8477y3) view.getLayoutParams();
        int i = ((ViewGroup.MarginLayoutParams) c8477y3).leftMargin;
        int i2 = rect.left;
        if (i != i2) {
            ((ViewGroup.MarginLayoutParams) c8477y3).leftMargin = i2;
            z2 = true;
        } else {
            z2 = false;
        }
        int i3 = ((ViewGroup.MarginLayoutParams) c8477y3).topMargin;
        int i4 = rect.top;
        if (i3 != i4) {
            ((ViewGroup.MarginLayoutParams) c8477y3).topMargin = i4;
            z2 = true;
        }
        int i5 = ((ViewGroup.MarginLayoutParams) c8477y3).rightMargin;
        int i6 = rect.right;
        if (i5 != i6) {
            ((ViewGroup.MarginLayoutParams) c8477y3).rightMargin = i6;
            z2 = true;
        }
        if (z) {
            int i7 = ((ViewGroup.MarginLayoutParams) c8477y3).bottomMargin;
            int i8 = rect.bottom;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) c8477y3).bottomMargin = i8;
                return true;
            }
        }
        return z2;
    }

    @Override // p000.F71
    /* renamed from: b */
    public final void mo2110b(int i, View view) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // p000.F71
    /* renamed from: c */
    public final void mo2111c(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C8477y3;
    }

    @Override // p000.F71
    /* renamed from: d */
    public final void mo2112d(View view, int i, int i2, int[] iArr, int i3) {
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        super.draw(canvas);
        if (this.f20455f != null) {
            if (this.f20453d.getVisibility() == 0) {
                i = (int) (this.f20453d.getTranslationY() + this.f20453d.getBottom() + 0.5f);
            } else {
                i = 0;
            }
            this.f20455f.setBounds(0, i, getWidth(), this.f20455f.getIntrinsicHeight() + i);
            this.f20455f.draw(canvas);
        }
    }

    /* renamed from: e */
    public final void m9389e() {
        removeCallbacks(this.f20474y);
        removeCallbacks(this.f20475z);
        ViewPropertyAnimator viewPropertyAnimator = this.f20472w;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* renamed from: f */
    public final void m9390f(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f20445C);
        this.f20450a = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f20455f = drawable;
        setWillNotDraw(drawable == null);
        obtainStyledAttributes.recycle();
        this.f20471v = new OverScroller(context);
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // p000.G71
    /* renamed from: g */
    public final void mo2491g(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        mo2113h(view, i, i2, i3, i4, i5);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C8477y3(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C8477y3(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f20453d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C8189ti c8189ti = this.f20448A;
        return c8189ti.f57947b | c8189ti.f57946a;
    }

    public CharSequence getTitle() {
        m9392k();
        return ((C13576vc2) this.f20454e).f59204a.getTitle();
    }

    @Override // p000.F71
    /* renamed from: h */
    public final void mo2113h(View view, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            onNestedScroll(view, i, i2, i3, i4);
        }
    }

    @Override // p000.F71
    /* renamed from: i */
    public final boolean mo2114i(View view, View view2, int i, int i2) {
        return i2 == 0 && onStartNestedScroll(view, view2, i);
    }

    /* renamed from: j */
    public final void m9391j(int i) {
        m9392k();
        if (i == 2) {
            ((C13576vc2) this.f20454e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i == 5) {
            ((C13576vc2) this.f20454e).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    /* renamed from: k */
    public final void m9392k() {
        InterfaceC0893NM wrapper;
        if (this.f20452c == null) {
            this.f20452c = (ContentFrameLayout) findViewById(2131361858);
            this.f20453d = (ActionBarContainer) findViewById(2131361859);
            KeyEvent.Callback findViewById = findViewById(2131361857);
            if (findViewById instanceof InterfaceC0893NM) {
                wrapper = (InterfaceC0893NM) findViewById;
            } else {
                if (!(findViewById instanceof Toolbar)) {
                    throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
                }
                wrapper = ((Toolbar) findViewById).getWrapper();
            }
            this.f20454e = wrapper;
        }
    }

    /* renamed from: l */
    public final void m9393l(Menu menu, HZ0 hz0) {
        m9392k();
        C13576vc2 c13576vc2 = (C13576vc2) this.f20454e;
        Toolbar toolbar = c13576vc2.f59204a;
        if (c13576vc2.f59216m == null) {
            C0672K3 c0672k3 = new C0672K3(toolbar.getContext());
            c13576vc2.f59216m = c0672k3;
            c0672k3.f7576i = 2131361870;
        }
        C0672K3 c0672k32 = c13576vc2.f59216m;
        c0672k32.f7572e = hz0;
        MenuC12588pZ0 menuC12588pZ0 = (MenuC12588pZ0) menu;
        if (menuC12588pZ0 == null && toolbar.f20524a == null) {
            return;
        }
        toolbar.m9408f();
        MenuC12588pZ0 menuC12588pZ02 = toolbar.f20524a.f20477p;
        if (menuC12588pZ02 == menuC12588pZ0) {
            return;
        }
        if (menuC12588pZ02 != null) {
            menuC12588pZ02.m33307r(toolbar.f20515L);
            menuC12588pZ02.m33307r(toolbar.f20516M);
        }
        if (toolbar.f20516M == null) {
            toolbar.f20516M = new C12434oc2(toolbar);
        }
        c0672k32.f7585r = true;
        if (menuC12588pZ0 != null) {
            menuC12588pZ0.m33299b(c0672k32, toolbar.f20533j);
            menuC12588pZ0.m33299b(toolbar.f20516M, toolbar.f20533j);
        } else {
            c0672k32.mo212k(toolbar.f20533j, null);
            toolbar.f20516M.mo212k(toolbar.f20533j, null);
            c0672k32.mo1914h(true);
            toolbar.f20516M.mo1914h(true);
        }
        toolbar.f20524a.setPopupTheme(toolbar.f20534k);
        toolbar.f20524a.setPresenter(c0672k32);
        toolbar.f20515L = c0672k32;
        toolbar.m9420v();
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        m9392k();
        Qt2 m6113g = Qt2.m6113g(this, windowInsets);
        boolean m9388a = m9388a(this.f20453d, new Rect(m6113g.m6115b(), m6113g.m6117d(), m6113g.m6116c(), m6113g.m6114a()), false);
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        Rect rect = this.f20462m;
        AbstractC12631pn2.m33413b(this, m6113g, rect);
        int i = rect.left;
        int i2 = rect.top;
        int i3 = rect.right;
        int i4 = rect.bottom;
        Mt2 mt2 = m6113g.f12764a;
        Qt2 mo2448n = mt2.mo2448n(i, i2, i3, i4);
        this.f20466q = mo2448n;
        boolean z = true;
        if (!this.f20467r.equals(mo2448n)) {
            this.f20467r = this.f20466q;
            m9388a = true;
        }
        Rect rect2 = this.f20463n;
        if (rect2.equals(rect)) {
            z = m9388a;
        } else {
            rect2.set(rect);
        }
        if (z) {
            requestLayout();
        }
        return mt2.mo3331a().f12764a.mo2806c().f12764a.mo2805b().m6118f();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m9390f(getContext());
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        AbstractC12302nn2.m32815c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m9389e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                C8477y3 c8477y3 = (C8477y3) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = ((ViewGroup.MarginLayoutParams) c8477y3).leftMargin + paddingLeft;
                int i7 = ((ViewGroup.MarginLayoutParams) c8477y3).topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0110  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r13, int r14) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.f20458i || !z) {
            return false;
        }
        this.f20471v.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (this.f20471v.getFinalY() > this.f20453d.getHeight()) {
            m9389e();
            this.f20475z.run();
        } else {
            m9389e();
            this.f20474y.run();
        }
        this.f20459j = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5 = this.f20460k + i2;
        this.f20460k = i5;
        setActionBarHideOffset(i5);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        C11342ht2 c11342ht2;
        Lo2 lo2;
        this.f20448A.f57946a = i;
        this.f20460k = getActionBarHideOffset();
        m9389e();
        InterfaceC8413x3 interfaceC8413x3 = this.f20470u;
        if (interfaceC8413x3 == null || (lo2 = (c11342ht2 = (C11342ht2) interfaceC8413x3).f46670O) == null) {
            return;
        }
        lo2.m4546a();
        c11342ht2.f46670O = null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.f20453d.getVisibility() != 0) {
            return false;
        }
        return this.f20458i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (!this.f20458i || this.f20459j) {
            return;
        }
        if (this.f20460k <= this.f20453d.getHeight()) {
            m9389e();
            postDelayed(this.f20474y, 600L);
        } else {
            m9389e();
            postDelayed(this.f20475z, 600L);
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i) {
        super.onWindowSystemUiVisibilityChanged(i);
        m9392k();
        int i2 = this.f20461l ^ i;
        this.f20461l = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        InterfaceC8413x3 interfaceC8413x3 = this.f20470u;
        if (interfaceC8413x3 != null) {
            C11342ht2 c11342ht2 = (C11342ht2) interfaceC8413x3;
            c11342ht2.f46666K = !z2;
            if (z || !z2) {
                if (c11342ht2.f46667L) {
                    c11342ht2.f46667L = false;
                    c11342ht2.m30141J0(true);
                }
            } else if (!c11342ht2.f46667L) {
                c11342ht2.f46667L = true;
                c11342ht2.m30141J0(true);
            }
        }
        if ((i2 & 256) == 0 || this.f20470u == null) {
            return;
        }
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        AbstractC12302nn2.m32815c(this);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.f20451b = i;
        InterfaceC8413x3 interfaceC8413x3 = this.f20470u;
        if (interfaceC8413x3 != null) {
            ((C11342ht2) interfaceC8413x3).f46665J = i;
        }
    }

    public void setActionBarHideOffset(int i) {
        m9389e();
        this.f20453d.setTranslationY(-Math.max(0, Math.min(i, this.f20453d.getHeight())));
    }

    public void setActionBarVisibilityCallback(InterfaceC8413x3 interfaceC8413x3) {
        this.f20470u = interfaceC8413x3;
        if (getWindowToken() != null) {
            ((C11342ht2) this.f20470u).f46665J = this.f20451b;
            int i = this.f20461l;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                AbstractC12302nn2.m32815c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.f20457h = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.f20458i) {
            this.f20458i = z;
            if (z) {
                return;
            }
            m9389e();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i) {
        m9392k();
        C13576vc2 c13576vc2 = (C13576vc2) this.f20454e;
        c13576vc2.f59207d = i != 0 ? AbstractC12602pe0.m33386y(i, c13576vc2.f59204a.getContext()) : null;
        c13576vc2.m35175c();
    }

    public void setLogo(int i) {
        m9392k();
        C13576vc2 c13576vc2 = (C13576vc2) this.f20454e;
        c13576vc2.f59208e = i != 0 ? AbstractC12602pe0.m33386y(i, c13576vc2.f59204a.getContext()) : null;
        c13576vc2.m35175c();
    }

    public void setOverlayMode(boolean z) {
        this.f20456g = z;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    @Override // p000.InterfaceC0829MM
    public void setWindowCallback(Window.Callback callback) {
        m9392k();
        ((C13576vc2) this.f20454e).f59214k = callback;
    }

    @Override // p000.InterfaceC0829MM
    public void setWindowTitle(CharSequence charSequence) {
        m9392k();
        C13576vc2 c13576vc2 = (C13576vc2) this.f20454e;
        if (c13576vc2.f59210g) {
            return;
        }
        Toolbar toolbar = c13576vc2.f59204a;
        c13576vc2.f59211h = charSequence;
        if ((c13576vc2.f59205b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (c13576vc2.f59210g) {
                AbstractC13935xn2.m35858r(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C8477y3(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        m9392k();
        C13576vc2 c13576vc2 = (C13576vc2) this.f20454e;
        c13576vc2.f59207d = drawable;
        c13576vc2.m35175c();
    }
}
