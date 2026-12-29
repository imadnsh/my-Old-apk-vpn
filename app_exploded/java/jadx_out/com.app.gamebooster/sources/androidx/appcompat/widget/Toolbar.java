package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayList;
import java.util.Iterator;
import p000.AbstractC10535cw1;
import p000.AbstractC12269nc2;
import p000.AbstractC12602pe0;
import p000.AbstractC13739wc2;
import p000.AbstractC13935xn2;
import p000.C0672K3;
import p000.C0990Op;
import p000.C10966fd0;
import p000.C11381i62;
import p000.C12230nK1;
import p000.C12434oc2;
import p000.C12555pI1;
import p000.C12598pc2;
import p000.C12924rc2;
import p000.C13168t32;
import p000.C13240tZ0;
import p000.C13566vZ0;
import p000.C13576vc2;
import p000.C1634Yf;
import p000.C8251uf;
import p000.C8318vf;
import p000.CY1;
import p000.InterfaceC0893NM;
import p000.InterfaceC12761qc2;
import p000.InterfaceC12914rZ0;
import p000.JZ0;
import p000.K82;
import p000.MenuC12588pZ0;
import p000.QU1;
import p000.RunnableC12106mc2;
import p000.ViewOnClickListenerC8212u3;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class Toolbar extends ViewGroup implements InterfaceC12914rZ0 {

    /* renamed from: A */
    public ColorStateList f20504A;

    /* renamed from: B */
    public boolean f20505B;

    /* renamed from: C */
    public boolean f20506C;

    /* renamed from: D */
    public final ArrayList f20507D;

    /* renamed from: E */
    public final ArrayList f20508E;

    /* renamed from: F */
    public final int[] f20509F;

    /* renamed from: G */
    public final C13240tZ0 f20510G;

    /* renamed from: H */
    public ArrayList f20511H;

    /* renamed from: I */
    public InterfaceC12761qc2 f20512I;

    /* renamed from: J */
    public final QU1 f20513J;

    /* renamed from: K */
    public C13576vc2 f20514K;

    /* renamed from: L */
    public C0672K3 f20515L;

    /* renamed from: M */
    public C12434oc2 f20516M;

    /* renamed from: N */
    public C0990Op f20517N;

    /* renamed from: O */
    public C11381i62 f20518O;

    /* renamed from: P */
    public boolean f20519P;

    /* renamed from: Q */
    public OnBackInvokedCallback f20520Q;

    /* renamed from: R */
    public OnBackInvokedDispatcher f20521R;

    /* renamed from: S */
    public boolean f20522S;

    /* renamed from: T */
    public final K82 f20523T;

    /* renamed from: a */
    public ActionMenuView f20524a;

    /* renamed from: b */
    public C1634Yf f20525b;

    /* renamed from: c */
    public C1634Yf f20526c;

    /* renamed from: d */
    public C8251uf f20527d;

    /* renamed from: e */
    public C8318vf f20528e;

    /* renamed from: f */
    public final Drawable f20529f;

    /* renamed from: g */
    public final CharSequence f20530g;

    /* renamed from: h */
    public C8251uf f20531h;

    /* renamed from: i */
    public View f20532i;

    /* renamed from: j */
    public Context f20533j;

    /* renamed from: k */
    public int f20534k;

    /* renamed from: l */
    public int f20535l;

    /* renamed from: m */
    public int f20536m;

    /* renamed from: n */
    public final int f20537n;

    /* renamed from: o */
    public final int f20538o;

    /* renamed from: p */
    public int f20539p;

    /* renamed from: q */
    public int f20540q;

    /* renamed from: r */
    public int f20541r;

    /* renamed from: s */
    public int f20542s;

    /* renamed from: t */
    public C12230nK1 f20543t;

    /* renamed from: u */
    public int f20544u;

    /* renamed from: v */
    public int f20545v;

    /* renamed from: w */
    public final int f20546w;

    /* renamed from: x */
    public CharSequence f20547x;

    /* renamed from: y */
    public CharSequence f20548y;

    /* renamed from: z */
    public ColorStateList f20549z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new C13168t32(getContext());
    }

    /* renamed from: h */
    public static C12598pc2 m9399h() {
        return new C12598pc2(-2);
    }

    /* renamed from: i */
    public static C12598pc2 m9400i(ViewGroup.LayoutParams layoutParams) {
        boolean z = layoutParams instanceof C12598pc2;
        if (z) {
            C12598pc2 c12598pc2 = (C12598pc2) layoutParams;
            C12598pc2 c12598pc22 = new C12598pc2(c12598pc2);
            c12598pc22.f54939b = 0;
            c12598pc22.f54939b = c12598pc2.f54939b;
            return c12598pc22;
        }
        if (z) {
            C12598pc2 c12598pc23 = new C12598pc2((C12598pc2) layoutParams);
            c12598pc23.f54939b = 0;
            return c12598pc23;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            C12598pc2 c12598pc24 = new C12598pc2(layoutParams);
            c12598pc24.f54939b = 0;
            return c12598pc24;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        C12598pc2 c12598pc25 = new C12598pc2(marginLayoutParams);
        c12598pc25.f54939b = 0;
        ((ViewGroup.MarginLayoutParams) c12598pc25).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) c12598pc25).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) c12598pc25).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) c12598pc25).bottomMargin = marginLayoutParams.bottomMargin;
        return c12598pc25;
    }

    /* renamed from: k */
    public static int m9401k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    /* renamed from: l */
    public static int m9402l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* renamed from: a */
    public final void m9403a(int i, ArrayList arrayList) {
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i, getLayoutDirection());
        arrayList.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                C12598pc2 c12598pc2 = (C12598pc2) childAt.getLayoutParams();
                if (c12598pc2.f54939b == 0 && m9418t(childAt)) {
                    int i3 = c12598pc2.f54938a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i3, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i4 = childCount - 1; i4 >= 0; i4--) {
            View childAt2 = getChildAt(i4);
            C12598pc2 c12598pc22 = (C12598pc2) childAt2.getLayoutParams();
            if (c12598pc22.f54939b == 0 && m9418t(childAt2)) {
                int i5 = c12598pc22.f54938a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i5, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    @Override // p000.InterfaceC12914rZ0
    public final void addMenuProvider(JZ0 jz0) {
        C13240tZ0 c13240tZ0 = this.f20510G;
        c13240tZ0.f57806b.add(jz0);
        c13240tZ0.f57805a.run();
    }

    /* renamed from: b */
    public final void m9404b(View view, boolean z) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C12598pc2 m9399h = layoutParams == null ? m9399h() : !checkLayoutParams(layoutParams) ? m9400i(layoutParams) : (C12598pc2) layoutParams;
        m9399h.f54939b = 1;
        if (!z || this.f20532i == null) {
            addView(view, m9399h);
        } else {
            view.setLayoutParams(m9399h);
            this.f20508E.add(view);
        }
    }

    /* renamed from: c */
    public final void m9405c() {
        if (this.f20531h == null) {
            C8251uf c8251uf = new C8251uf(getContext(), null, 2130970116);
            this.f20531h = c8251uf;
            c8251uf.setImageDrawable(this.f20529f);
            this.f20531h.setContentDescription(this.f20530g);
            C12598pc2 m9399h = m9399h();
            m9399h.f54938a = (this.f20537n & 112) | 8388611;
            m9399h.f54939b = 2;
            this.f20531h.setLayoutParams(m9399h);
            this.f20531h.setOnClickListener(new ViewOnClickListenerC8212u3(this, 5));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C12598pc2);
    }

    /* renamed from: d */
    public final void m9406d() {
        if (this.f20543t == null) {
            C12230nK1 c12230nK1 = new C12230nK1();
            c12230nK1.f53119a = 0;
            c12230nK1.f53120b = 0;
            c12230nK1.f53121c = Integer.MIN_VALUE;
            c12230nK1.f53122d = Integer.MIN_VALUE;
            c12230nK1.f53123e = 0;
            c12230nK1.f53124f = 0;
            c12230nK1.f53125g = false;
            c12230nK1.f53126h = false;
            this.f20543t = c12230nK1;
        }
    }

    /* renamed from: e */
    public final void m9407e() {
        m9408f();
        ActionMenuView actionMenuView = this.f20524a;
        if (actionMenuView.f20477p == null) {
            MenuC12588pZ0 menuC12588pZ0 = (MenuC12588pZ0) actionMenuView.getMenu();
            if (this.f20516M == null) {
                this.f20516M = new C12434oc2(this);
            }
            this.f20524a.setExpandedActionViewsExclusive(true);
            menuC12588pZ0.m33299b(this.f20516M, this.f20533j);
            m9420v();
        }
    }

    /* renamed from: f */
    public final void m9408f() {
        if (this.f20524a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.f20524a = actionMenuView;
            actionMenuView.setPopupTheme(this.f20534k);
            this.f20524a.setOnMenuItemClickListener(this.f20513J);
            ActionMenuView actionMenuView2 = this.f20524a;
            C0990Op c0990Op = this.f20517N;
            CY1 cy1 = new CY1(this);
            actionMenuView2.f20482u = c0990Op;
            actionMenuView2.f20483v = cy1;
            C12598pc2 m9399h = m9399h();
            m9399h.f54938a = (this.f20537n & 112) | 8388613;
            this.f20524a.setLayoutParams(m9399h);
            m9404b(this.f20524a, false);
        }
    }

    /* renamed from: g */
    public final void m9409g() {
        if (this.f20527d == null) {
            this.f20527d = new C8251uf(getContext(), null, 2130970116);
            C12598pc2 m9399h = m9399h();
            m9399h.f54938a = (this.f20537n & 112) | 8388611;
            this.f20527d.setLayoutParams(m9399h);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m9399h();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m9400i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        C8251uf c8251uf = this.f20531h;
        if (c8251uf != null) {
            return c8251uf.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        C8251uf c8251uf = this.f20531h;
        if (c8251uf != null) {
            return c8251uf.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C12230nK1 c12230nK1 = this.f20543t;
        if (c12230nK1 != null) {
            return c12230nK1.f53125g ? c12230nK1.f53119a : c12230nK1.f53120b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.f20545v;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C12230nK1 c12230nK1 = this.f20543t;
        if (c12230nK1 != null) {
            return c12230nK1.f53119a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        C12230nK1 c12230nK1 = this.f20543t;
        if (c12230nK1 != null) {
            return c12230nK1.f53120b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        C12230nK1 c12230nK1 = this.f20543t;
        if (c12230nK1 != null) {
            return c12230nK1.f53125g ? c12230nK1.f53120b : c12230nK1.f53119a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.f20544u;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        MenuC12588pZ0 menuC12588pZ0;
        ActionMenuView actionMenuView = this.f20524a;
        return (actionMenuView == null || (menuC12588pZ0 = actionMenuView.f20477p) == null || !menuC12588pZ0.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f20545v, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f20544u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        C8318vf c8318vf = this.f20528e;
        if (c8318vf != null) {
            return c8318vf.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        C8318vf c8318vf = this.f20528e;
        if (c8318vf != null) {
            return c8318vf.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        m9407e();
        return this.f20524a.getMenu();
    }

    public View getNavButtonView() {
        return this.f20527d;
    }

    public CharSequence getNavigationContentDescription() {
        C8251uf c8251uf = this.f20527d;
        if (c8251uf != null) {
            return c8251uf.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        C8251uf c8251uf = this.f20527d;
        if (c8251uf != null) {
            return c8251uf.getDrawable();
        }
        return null;
    }

    public C0672K3 getOuterActionMenuPresenter() {
        return this.f20515L;
    }

    public Drawable getOverflowIcon() {
        m9407e();
        return this.f20524a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f20533j;
    }

    public int getPopupTheme() {
        return this.f20534k;
    }

    public CharSequence getSubtitle() {
        return this.f20548y;
    }

    public final TextView getSubtitleTextView() {
        return this.f20526c;
    }

    public CharSequence getTitle() {
        return this.f20547x;
    }

    public int getTitleMarginBottom() {
        return this.f20542s;
    }

    public int getTitleMarginEnd() {
        return this.f20540q;
    }

    public int getTitleMarginStart() {
        return this.f20539p;
    }

    public int getTitleMarginTop() {
        return this.f20541r;
    }

    public final TextView getTitleTextView() {
        return this.f20525b;
    }

    public InterfaceC0893NM getWrapper() {
        if (this.f20514K == null) {
            this.f20514K = new C13576vc2(this, true);
        }
        return this.f20514K;
    }

    /* renamed from: j */
    public final int m9410j(int i, View view) {
        C12598pc2 c12598pc2 = (C12598pc2) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int i3 = c12598pc2.f54938a & 112;
        if (i3 != 16 && i3 != 48 && i3 != 80) {
            i3 = this.f20546w & 112;
        }
        if (i3 == 48) {
            return getPaddingTop() - i2;
        }
        if (i3 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c12598pc2).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i4 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i5 = ((ViewGroup.MarginLayoutParams) c12598pc2).topMargin;
        if (i4 < i5) {
            i4 = i5;
        } else {
            int i6 = (((height - paddingBottom) - measuredHeight) - i4) - paddingTop;
            int i7 = ((ViewGroup.MarginLayoutParams) c12598pc2).bottomMargin;
            if (i6 < i7) {
                i4 = Math.max(0, i4 - (i7 - i6));
            }
        }
        return paddingTop + i4;
    }

    /* renamed from: m */
    public final void m9411m() {
        Iterator it = this.f20511H.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        MenuInflater menuInflater = getMenuInflater();
        Iterator it2 = this.f20510G.f57806b.iterator();
        while (it2.hasNext()) {
            ((C10966fd0) ((JZ0) it2.next())).f45081a.m9883k(menu, menuInflater);
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f20511H = currentMenuItems2;
    }

    /* renamed from: n */
    public final boolean m9412n(View view) {
        return view.getParent() == this || this.f20508E.contains(view);
    }

    /* renamed from: o */
    public final boolean m9413o() {
        C0672K3 c0672k3;
        ActionMenuView actionMenuView = this.f20524a;
        return (actionMenuView == null || (c0672k3 = actionMenuView.f20481t) == null || !c0672k3.m3957m()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m9420v();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f20523T);
        m9420v();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f20506C = false;
        }
        if (!this.f20506C) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f20506C = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f20506C = false;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x028f A[LOOP:0: B:39:0x028d->B:40:0x028f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02a7 A[LOOP:1: B:43:0x02a5->B:44:0x02a7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02c7 A[LOOP:2: B:47:0x02c5->B:48:0x02c7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x031a A[LOOP:3: B:56:0x0318->B:57:0x031a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0218  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 811
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        char c;
        Object[] objArr;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = 0;
        if (getLayoutDirection() == 1) {
            objArr = true;
            c = 0;
        } else {
            c = 1;
            objArr = false;
        }
        if (m9418t(this.f20527d)) {
            m9417s(this.f20527d, i, 0, i2, this.f20538o);
            i3 = m9401k(this.f20527d) + this.f20527d.getMeasuredWidth();
            i4 = Math.max(0, m9402l(this.f20527d) + this.f20527d.getMeasuredHeight());
            i5 = View.combineMeasuredStates(0, this.f20527d.getMeasuredState());
        } else {
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        if (m9418t(this.f20531h)) {
            m9417s(this.f20531h, i, 0, i2, this.f20538o);
            i3 = m9401k(this.f20531h) + this.f20531h.getMeasuredWidth();
            i4 = Math.max(i4, m9402l(this.f20531h) + this.f20531h.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.f20531h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i3);
        int max2 = Math.max(0, currentContentInsetStart - i3);
        Object[] objArr2 = objArr;
        int[] iArr = this.f20509F;
        iArr[objArr2 == true ? 1 : 0] = max2;
        if (m9418t(this.f20524a)) {
            m9417s(this.f20524a, i, max, i2, this.f20538o);
            i6 = m9401k(this.f20524a) + this.f20524a.getMeasuredWidth();
            i4 = Math.max(i4, m9402l(this.f20524a) + this.f20524a.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.f20524a.getMeasuredState());
        } else {
            i6 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max3 = max + Math.max(currentContentInsetEnd, i6);
        iArr[c] = Math.max(0, currentContentInsetEnd - i6);
        if (m9418t(this.f20532i)) {
            max3 += m9416r(this.f20532i, i, max3, i2, 0, iArr);
            i4 = Math.max(i4, m9402l(this.f20532i) + this.f20532i.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.f20532i.getMeasuredState());
        }
        if (m9418t(this.f20528e)) {
            max3 += m9416r(this.f20528e, i, max3, i2, 0, iArr);
            i4 = Math.max(i4, m9402l(this.f20528e) + this.f20528e.getMeasuredHeight());
            i5 = View.combineMeasuredStates(i5, this.f20528e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (((C12598pc2) childAt.getLayoutParams()).f54939b == 0 && m9418t(childAt)) {
                max3 += m9416r(childAt, i, max3, i2, 0, iArr);
                int max4 = Math.max(i4, m9402l(childAt) + childAt.getMeasuredHeight());
                i5 = View.combineMeasuredStates(i5, childAt.getMeasuredState());
                i4 = max4;
            } else {
                max3 = max3;
            }
        }
        int i12 = max3;
        int i13 = this.f20541r + this.f20542s;
        int i14 = this.f20539p + this.f20540q;
        if (m9418t(this.f20525b)) {
            m9416r(this.f20525b, i, i12 + i14, i2, i13, iArr);
            int m9401k = m9401k(this.f20525b) + this.f20525b.getMeasuredWidth();
            i7 = m9402l(this.f20525b) + this.f20525b.getMeasuredHeight();
            i8 = View.combineMeasuredStates(i5, this.f20525b.getMeasuredState());
            i9 = m9401k;
        } else {
            i7 = 0;
            i8 = i5;
            i9 = 0;
        }
        if (m9418t(this.f20526c)) {
            i9 = Math.max(i9, m9416r(this.f20526c, i, i12 + i14, i2, i13 + i7, iArr));
            i7 += m9402l(this.f20526c) + this.f20526c.getMeasuredHeight();
            i8 = View.combineMeasuredStates(i8, this.f20526c.getMeasuredState());
        }
        int max5 = Math.max(i4, i7);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i12 + i9;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + max5;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i, (-16777216) & i8);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i2, i8 << 16);
        if (this.f20519P) {
            int childCount2 = getChildCount();
            for (int i15 = 0; i15 < childCount2; i15++) {
                View childAt2 = getChildAt(i15);
                if (!m9418t(childAt2) || childAt2.getMeasuredWidth() <= 0 || childAt2.getMeasuredHeight() <= 0) {
                }
            }
            setMeasuredDimension(resolveSizeAndState, i10);
        }
        i10 = resolveSizeAndState2;
        setMeasuredDimension(resolveSizeAndState, i10);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem findItem;
        if (!(parcelable instanceof C12924rc2)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C12924rc2 c12924rc2 = (C12924rc2) parcelable;
        super.onRestoreInstanceState(c12924rc2.f58132a);
        ActionMenuView actionMenuView = this.f20524a;
        MenuC12588pZ0 menuC12588pZ0 = actionMenuView != null ? actionMenuView.f20477p : null;
        int i = c12924rc2.f56254c;
        if (i != 0 && this.f20516M != null && menuC12588pZ0 != null && (findItem = menuC12588pZ0.findItem(i)) != null) {
            findItem.expandActionView();
        }
        if (c12924rc2.f56255d) {
            K82 k82 = this.f20523T;
            removeCallbacks(k82);
            post(k82);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        m9406d();
        C12230nK1 c12230nK1 = this.f20543t;
        boolean z = i == 1;
        if (z == c12230nK1.f53125g) {
            return;
        }
        c12230nK1.f53125g = z;
        if (!c12230nK1.f53126h) {
            c12230nK1.f53119a = c12230nK1.f53123e;
            c12230nK1.f53120b = c12230nK1.f53124f;
            return;
        }
        if (z) {
            int i2 = c12230nK1.f53122d;
            if (i2 == Integer.MIN_VALUE) {
                i2 = c12230nK1.f53123e;
            }
            c12230nK1.f53119a = i2;
            int i3 = c12230nK1.f53121c;
            if (i3 == Integer.MIN_VALUE) {
                i3 = c12230nK1.f53124f;
            }
            c12230nK1.f53120b = i3;
            return;
        }
        int i4 = c12230nK1.f53121c;
        if (i4 == Integer.MIN_VALUE) {
            i4 = c12230nK1.f53123e;
        }
        c12230nK1.f53119a = i4;
        int i5 = c12230nK1.f53122d;
        if (i5 == Integer.MIN_VALUE) {
            i5 = c12230nK1.f53124f;
        }
        c12230nK1.f53120b = i5;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C13566vZ0 c13566vZ0;
        C12924rc2 c12924rc2 = new C12924rc2(super.onSaveInstanceState());
        C12434oc2 c12434oc2 = this.f20516M;
        if (c12434oc2 != null && (c13566vZ0 = c12434oc2.f54102b) != null) {
            c12924rc2.f56254c = c13566vZ0.f59115a;
        }
        c12924rc2.f56255d = m9413o();
        return c12924rc2;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f20505B = false;
        }
        if (!this.f20505B) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f20505B = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f20505B = false;
        return true;
    }

    /* renamed from: p */
    public final int m9414p(View view, int i, int i2, int[] iArr) {
        C12598pc2 c12598pc2 = (C12598pc2) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) c12598pc2).leftMargin - iArr[0];
        int max = Math.max(0, i3) + i;
        iArr[0] = Math.max(0, -i3);
        int m9410j = m9410j(i2, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, m9410j, max + measuredWidth, view.getMeasuredHeight() + m9410j);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) c12598pc2).rightMargin + max;
    }

    /* renamed from: q */
    public final int m9415q(View view, int i, int i2, int[] iArr) {
        C12598pc2 c12598pc2 = (C12598pc2) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) c12598pc2).rightMargin - iArr[1];
        int max = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int m9410j = m9410j(i2, view);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, m9410j, max, view.getMeasuredHeight() + m9410j);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) c12598pc2).leftMargin);
    }

    /* renamed from: r */
    public final int m9416r(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i6) + Math.max(0, i5);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + max + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    @Override // p000.InterfaceC12914rZ0
    public final void removeMenuProvider(JZ0 jz0) {
        this.f20510G.m34653b(jz0);
    }

    /* renamed from: s */
    public final void m9417s(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i4 >= 0) {
            if (mode != 0) {
                i4 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i4);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.f20522S != z) {
            this.f20522S = z;
            m9420v();
        }
    }

    public void setCollapseContentDescription(int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(int i) {
        setCollapseIcon(AbstractC12602pe0.m33386y(i, getContext()));
    }

    public void setCollapsible(boolean z) {
        this.f20519P = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f20545v) {
            this.f20545v = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.f20544u) {
            this.f20544u = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i) {
        setLogo(AbstractC12602pe0.m33386y(i, getContext()));
    }

    public void setLogoDescription(int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationIcon(int i) {
        setNavigationIcon(AbstractC12602pe0.m33386y(i, getContext()));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        m9409g();
        this.f20527d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(InterfaceC12761qc2 interfaceC12761qc2) {
        this.f20512I = interfaceC12761qc2;
    }

    public void setOverflowIcon(Drawable drawable) {
        m9407e();
        this.f20524a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i) {
        if (this.f20534k != i) {
            this.f20534k = i;
            if (i == 0) {
                this.f20533j = getContext();
            } else {
                this.f20533j = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitleTextColor(int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitle(int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitleMarginBottom(int i) {
        this.f20542s = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.f20540q = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.f20539p = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.f20541r = i;
        requestLayout();
    }

    public void setTitleTextColor(int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    /* renamed from: t */
    public final boolean m9418t(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    /* renamed from: u */
    public final boolean m9419u() {
        C0672K3 c0672k3;
        ActionMenuView actionMenuView = this.f20524a;
        return (actionMenuView == null || (c0672k3 = actionMenuView.f20481t) == null || !c0672k3.m3958n()) ? false : true;
    }

    /* renamed from: v */
    public final void m9420v() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher m32764a = AbstractC12269nc2.m32764a(this);
            C12434oc2 c12434oc2 = this.f20516M;
            boolean z = (c12434oc2 == null || c12434oc2.f54102b == null || m32764a == null || !isAttachedToWindow() || !this.f20522S) ? false : true;
            if (z && this.f20521R == null) {
                if (this.f20520Q == null) {
                    this.f20520Q = AbstractC12269nc2.m32765b(new RunnableC12106mc2(this, 0));
                }
                AbstractC12269nc2.m32766c(m32764a, this.f20520Q);
                this.f20521R = m32764a;
                return;
            }
            if (z || (onBackInvokedDispatcher = this.f20521R) == null) {
                return;
            }
            AbstractC12269nc2.m32767d(onBackInvokedDispatcher, this.f20520Q);
            this.f20521R = null;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 2130970117);
        this.f20546w = 8388627;
        this.f20507D = new ArrayList();
        this.f20508E = new ArrayList();
        this.f20509F = new int[2];
        this.f20510G = new C13240tZ0(new RunnableC12106mc2(this, 1));
        this.f20511H = new ArrayList();
        this.f20513J = new QU1(this);
        this.f20523T = new K82(this, 3);
        Context context2 = getContext();
        int[] iArr = AbstractC10535cw1.f42943y;
        C12555pI1 m33194n = C12555pI1.m33194n(2130970117, 0, context2, attributeSet, iArr);
        AbstractC13935xn2.m35856p(this, context, iArr, attributeSet, (TypedArray) m33194n.f54707c, 2130970117, 0);
        TypedArray typedArray = (TypedArray) m33194n.f54707c;
        this.f20535l = typedArray.getResourceId(28, 0);
        this.f20536m = typedArray.getResourceId(19, 0);
        this.f20546w = typedArray.getInteger(0, 8388627);
        this.f20537n = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f20542s = dimensionPixelOffset;
        this.f20541r = dimensionPixelOffset;
        this.f20540q = dimensionPixelOffset;
        this.f20539p = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f20539p = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f20540q = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f20541r = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f20542s = dimensionPixelOffset5;
        }
        this.f20538o = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        m9406d();
        C12230nK1 c12230nK1 = this.f20543t;
        c12230nK1.f53126h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            c12230nK1.f53123e = dimensionPixelSize;
            c12230nK1.f53119a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            c12230nK1.f53124f = dimensionPixelSize2;
            c12230nK1.f53120b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            c12230nK1.m32675a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f20544u = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f20545v = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f20529f = m33194n.m33197h(4);
        this.f20530g = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f20533j = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable m33197h = m33194n.m33197h(16);
        if (m33197h != null) {
            setNavigationIcon(m33197h);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable m33197h2 = m33194n.m33197h(11);
        if (m33197h2 != null) {
            setLogo(m33197h2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(m33194n.m33196f(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(m33194n.m33196f(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        m33194n.m33204p();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C12598pc2 c12598pc2 = new C12598pc2(context, attributeSet);
        c12598pc2.f54938a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC10535cw1.f42920b);
        c12598pc2.f54938a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        c12598pc2.f54939b = 0;
        return c12598pc2;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m9405c();
        }
        C8251uf c8251uf = this.f20531h;
        if (c8251uf != null) {
            c8251uf.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            m9405c();
            this.f20531h.setImageDrawable(drawable);
        } else {
            C8251uf c8251uf = this.f20531h;
            if (c8251uf != null) {
                c8251uf.setImageDrawable(this.f20529f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f20528e == null) {
                this.f20528e = new C8318vf(getContext());
            }
            if (!m9412n(this.f20528e)) {
                m9404b(this.f20528e, true);
            }
        } else {
            C8318vf c8318vf = this.f20528e;
            if (c8318vf != null && m9412n(c8318vf)) {
                removeView(this.f20528e);
                this.f20508E.remove(this.f20528e);
            }
        }
        C8318vf c8318vf2 = this.f20528e;
        if (c8318vf2 != null) {
            c8318vf2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f20528e == null) {
            this.f20528e = new C8318vf(getContext());
        }
        C8318vf c8318vf = this.f20528e;
        if (c8318vf != null) {
            c8318vf.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            m9409g();
        }
        C8251uf c8251uf = this.f20527d;
        if (c8251uf != null) {
            c8251uf.setContentDescription(charSequence);
            AbstractC13739wc2.m35482a(this.f20527d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            m9409g();
            if (!m9412n(this.f20527d)) {
                m9404b(this.f20527d, true);
            }
        } else {
            C8251uf c8251uf = this.f20527d;
            if (c8251uf != null && m9412n(c8251uf)) {
                removeView(this.f20527d);
                this.f20508E.remove(this.f20527d);
            }
        }
        C8251uf c8251uf2 = this.f20527d;
        if (c8251uf2 != null) {
            c8251uf2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C1634Yf c1634Yf = this.f20526c;
            if (c1634Yf != null && m9412n(c1634Yf)) {
                removeView(this.f20526c);
                this.f20508E.remove(this.f20526c);
            }
        } else {
            if (this.f20526c == null) {
                Context context = getContext();
                C1634Yf c1634Yf2 = new C1634Yf(context, null);
                this.f20526c = c1634Yf2;
                c1634Yf2.setSingleLine();
                this.f20526c.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f20536m;
                if (i != 0) {
                    this.f20526c.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f20504A;
                if (colorStateList != null) {
                    this.f20526c.setTextColor(colorStateList);
                }
            }
            if (!m9412n(this.f20526c)) {
                m9404b(this.f20526c, true);
            }
        }
        C1634Yf c1634Yf3 = this.f20526c;
        if (c1634Yf3 != null) {
            c1634Yf3.setText(charSequence);
        }
        this.f20548y = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f20504A = colorStateList;
        C1634Yf c1634Yf = this.f20526c;
        if (c1634Yf != null) {
            c1634Yf.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            C1634Yf c1634Yf = this.f20525b;
            if (c1634Yf != null && m9412n(c1634Yf)) {
                removeView(this.f20525b);
                this.f20508E.remove(this.f20525b);
            }
        } else {
            if (this.f20525b == null) {
                Context context = getContext();
                C1634Yf c1634Yf2 = new C1634Yf(context, null);
                this.f20525b = c1634Yf2;
                c1634Yf2.setSingleLine();
                this.f20525b.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.f20535l;
                if (i != 0) {
                    this.f20525b.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.f20549z;
                if (colorStateList != null) {
                    this.f20525b.setTextColor(colorStateList);
                }
            }
            if (!m9412n(this.f20525b)) {
                m9404b(this.f20525b, true);
            }
        }
        C1634Yf c1634Yf3 = this.f20525b;
        if (c1634Yf3 != null) {
            c1634Yf3.setText(charSequence);
        }
        this.f20547x = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f20549z = colorStateList;
        C1634Yf c1634Yf = this.f20525b;
        if (c1634Yf != null) {
            c1634Yf.setTextColor(colorStateList);
        }
    }
}
