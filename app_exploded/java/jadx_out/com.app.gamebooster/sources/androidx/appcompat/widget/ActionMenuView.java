package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import com.unity3d.services.UnityAdsConstants;
import p000.AO0;
import p000.AbstractC0804Lz;
import p000.BO0;
import p000.C0331F3;
import p000.C0467H3;
import p000.C0672K3;
import p000.C0809M3;
import p000.C0990Op;
import p000.C13566vZ0;
import p000.HZ0;
import p000.InterfaceC0742L3;
import p000.InterfaceC0873N3;
import p000.InterfaceC12259nZ0;
import p000.InterfaceC12424oZ0;
import p000.K71;
import p000.LZ0;
import p000.MenuC12588pZ0;
import p000.V81;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class ActionMenuView extends BO0 implements InterfaceC12424oZ0, LZ0 {

    /* renamed from: A */
    public InterfaceC0873N3 f20476A;

    /* renamed from: p */
    public MenuC12588pZ0 f20477p;

    /* renamed from: q */
    public Context f20478q;

    /* renamed from: r */
    public int f20479r;

    /* renamed from: s */
    public boolean f20480s;

    /* renamed from: t */
    public C0672K3 f20481t;

    /* renamed from: u */
    public C0990Op f20482u;

    /* renamed from: v */
    public InterfaceC12259nZ0 f20483v;

    /* renamed from: w */
    public boolean f20484w;

    /* renamed from: x */
    public int f20485x;

    /* renamed from: y */
    public final int f20486y;

    /* renamed from: z */
    public final int f20487z;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.f20486y = (int) (56.0f * f);
        this.f20487z = (int) (f * 4.0f);
        this.f20478q = context;
        this.f20479r = 0;
    }

    /* renamed from: j */
    public static C0809M3 m9394j() {
        C0809M3 c0809m3 = new C0809M3(-2, -2);
        c0809m3.f9143a = false;
        ((LinearLayout.LayoutParams) c0809m3).gravity = 16;
        return c0809m3;
    }

    /* renamed from: k */
    public static C0809M3 m9395k(ViewGroup.LayoutParams layoutParams) {
        C0809M3 c0809m3;
        if (layoutParams == null) {
            return m9394j();
        }
        if (layoutParams instanceof C0809M3) {
            C0809M3 c0809m32 = (C0809M3) layoutParams;
            c0809m3 = new C0809M3(c0809m32);
            c0809m3.f9143a = c0809m32.f9143a;
        } else {
            c0809m3 = new C0809M3(layoutParams);
        }
        if (((LinearLayout.LayoutParams) c0809m3).gravity <= 0) {
            ((LinearLayout.LayoutParams) c0809m3).gravity = 16;
        }
        return c0809m3;
    }

    @Override // p000.LZ0
    /* renamed from: a */
    public final void mo4441a(MenuC12588pZ0 menuC12588pZ0) {
        this.f20477p = menuC12588pZ0;
    }

    @Override // p000.InterfaceC12424oZ0
    /* renamed from: c */
    public final boolean mo9378c(C13566vZ0 c13566vZ0) {
        return this.f20477p.m33306q(c13566vZ0, null, 0);
    }

    @Override // p000.BO0, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0809M3;
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // p000.BO0
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ AO0 generateDefaultLayoutParams() {
        return m9394j();
    }

    @Override // p000.BO0
    /* renamed from: g */
    public final AO0 generateLayoutParams(AttributeSet attributeSet) {
        return new C0809M3(getContext(), attributeSet);
    }

    @Override // p000.BO0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return m9394j();
    }

    @Override // p000.BO0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m9395k(layoutParams);
    }

    public Menu getMenu() {
        if (this.f20477p == null) {
            Context context = getContext();
            MenuC12588pZ0 menuC12588pZ0 = new MenuC12588pZ0(context);
            this.f20477p = menuC12588pZ0;
            menuC12588pZ0.f54890e = new K71(this, 2);
            C0672K3 c0672k3 = new C0672K3(context);
            this.f20481t = c0672k3;
            c0672k3.f7580m = true;
            c0672k3.f7581n = true;
            HZ0 hz0 = this.f20482u;
            if (hz0 == null) {
                hz0 = new V81(11);
            }
            c0672k3.f7572e = hz0;
            this.f20477p.m33299b(c0672k3, this.f20478q);
            C0672K3 c0672k32 = this.f20481t;
            c0672k32.f7575h = this;
            this.f20477p = c0672k32.f7570c;
        }
        return this.f20477p;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C0672K3 c0672k3 = this.f20481t;
        C0467H3 c0467h3 = c0672k3.f7577j;
        if (c0467h3 != null) {
            return c0467h3.getDrawable();
        }
        if (c0672k3.f7579l) {
            return c0672k3.f7578k;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f20479r;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // p000.BO0
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ AO0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m9395k(layoutParams);
    }

    /* renamed from: l */
    public final boolean m9396l(int i) {
        boolean z = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof InterfaceC0742L3)) {
            z = ((InterfaceC0742L3) childAt).mo2958a();
        }
        return (i <= 0 || !(childAt2 instanceof InterfaceC0742L3)) ? z : ((InterfaceC0742L3) childAt2).mo2959c() | z;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C0672K3 c0672k3 = this.f20481t;
        if (c0672k3 != null) {
            c0672k3.mo1914h(false);
            if (this.f20481t.m3957m()) {
                this.f20481t.m3956l();
                this.f20481t.m3958n();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0672K3 c0672k3 = this.f20481t;
        if (c0672k3 != null) {
            c0672k3.m3956l();
            C0331F3 c0331f3 = c0672k3.f7588u;
            if (c0331f3 == null || !c0331f3.m1254b()) {
                return;
            }
            c0331f3.f2040j.dismiss();
        }
    }

    @Override // p000.BO0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int width;
        int i5;
        if (!this.f20484w) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i6 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i7 = i3 - i;
        int paddingRight = (i7 - getPaddingRight()) - getPaddingLeft();
        boolean z2 = getLayoutDirection() == 1;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                C0809M3 c0809m3 = (C0809M3) childAt.getLayoutParams();
                if (c0809m3.f9143a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m9396l(i10)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z2) {
                        i5 = getPaddingLeft() + ((LinearLayout.LayoutParams) c0809m3).leftMargin;
                        width = i5 + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c0809m3).rightMargin;
                        i5 = width - measuredWidth;
                    }
                    int i11 = i6 - (measuredHeight / 2);
                    childAt.layout(i5, i11, width, measuredHeight + i11);
                    paddingRight -= measuredWidth;
                    i8 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c0809m3).leftMargin) + ((LinearLayout.LayoutParams) c0809m3).rightMargin;
                    m9396l(i10);
                    i9++;
                }
            }
        }
        if (childCount == 1 && i8 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i12 = (i7 / 2) - (measuredWidth2 / 2);
            int i13 = i6 - (measuredHeight2 / 2);
            childAt2.layout(i12, i13, measuredWidth2 + i12, measuredHeight2 + i13);
            return;
        }
        int i14 = i9 - (i8 ^ 1);
        int max = Math.max(0, i14 > 0 ? paddingRight / i14 : 0);
        if (z2) {
            int width2 = getWidth() - getPaddingRight();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt3 = getChildAt(i15);
                C0809M3 c0809m32 = (C0809M3) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c0809m32.f9143a) {
                    int i16 = width2 - ((LinearLayout.LayoutParams) c0809m32).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i17 = i6 - (measuredHeight3 / 2);
                    childAt3.layout(i16 - measuredWidth3, i17, i16, measuredHeight3 + i17);
                    width2 = i16 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c0809m32).leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt4 = getChildAt(i18);
            C0809M3 c0809m33 = (C0809M3) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c0809m33.f9143a) {
                int i19 = paddingLeft + ((LinearLayout.LayoutParams) c0809m33).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i20 = i6 - (measuredHeight4 / 2);
                childAt4.layout(i19, i20, i19 + measuredWidth4, measuredHeight4 + i20);
                paddingLeft = AbstractC0804Lz.m4608y(measuredWidth4, ((LinearLayout.LayoutParams) c0809m33).rightMargin, max, i19);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v41 */
    @Override // p000.BO0, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        ?? r11;
        int i5;
        int i6;
        MenuC12588pZ0 menuC12588pZ0;
        boolean z = this.f20484w;
        boolean z2 = View.MeasureSpec.getMode(i) == 1073741824;
        this.f20484w = z2;
        if (z != z2) {
            this.f20485x = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.f20484w && (menuC12588pZ0 = this.f20477p) != null && size != this.f20485x) {
            this.f20485x = size;
            menuC12588pZ0.m33305p(true);
        }
        int childCount = getChildCount();
        if (!this.f20484w || childCount <= 0) {
            for (int i7 = 0; i7 < childCount; i7++) {
                C0809M3 c0809m3 = (C0809M3) getChildAt(i7).getLayoutParams();
                ((LinearLayout.LayoutParams) c0809m3).rightMargin = 0;
                ((LinearLayout.LayoutParams) c0809m3).leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingBottom, -2);
        int i8 = size2 - paddingRight;
        int i9 = this.f20486y;
        int i10 = i8 / i9;
        int i11 = i8 % i9;
        if (i10 == 0) {
            setMeasuredDimension(i8, 0);
            return;
        }
        int i12 = (i11 / i10) + i9;
        int childCount2 = getChildCount();
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        boolean z3 = false;
        int i17 = 0;
        long j = 0;
        while (true) {
            i3 = this.f20487z;
            if (i16 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i16);
            int i18 = size3;
            int i19 = paddingBottom;
            if (childAt.getVisibility() == 8) {
                i5 = i12;
            } else {
                boolean z4 = childAt instanceof ActionMenuItemView;
                i14++;
                if (z4) {
                    childAt.setPadding(i3, 0, i3, 0);
                }
                C0809M3 c0809m32 = (C0809M3) childAt.getLayoutParams();
                c0809m32.f9148f = false;
                c0809m32.f9145c = 0;
                c0809m32.f9144b = 0;
                c0809m32.f9146d = false;
                ((LinearLayout.LayoutParams) c0809m32).leftMargin = 0;
                ((LinearLayout.LayoutParams) c0809m32).rightMargin = 0;
                c0809m32.f9147e = z4 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText());
                int i20 = c0809m32.f9143a ? 1 : i10;
                C0809M3 c0809m33 = (C0809M3) childAt.getLayoutParams();
                int i21 = i10;
                i5 = i12;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i19, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z4 ? (ActionMenuItemView) childAt : null;
                boolean z5 = (actionMenuItemView == null || TextUtils.isEmpty(actionMenuItemView.getText())) ? false : true;
                boolean z6 = z5;
                if (i20 <= 0 || (z5 && i20 < 2)) {
                    i6 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i5 * i20, Integer.MIN_VALUE), makeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i6 = measuredWidth / i5;
                    if (measuredWidth % i5 != 0) {
                        i6++;
                    }
                    if (z6 && i6 < 2) {
                        i6 = 2;
                    }
                }
                c0809m33.f9146d = !c0809m33.f9143a && z6;
                c0809m33.f9144b = i6;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i6 * i5, 1073741824), makeMeasureSpec);
                i15 = Math.max(i15, i6);
                if (c0809m32.f9146d) {
                    i17++;
                }
                if (c0809m32.f9143a) {
                    z3 = true;
                }
                i10 = i21 - i6;
                i13 = Math.max(i13, childAt.getMeasuredHeight());
                if (i6 == 1) {
                    j |= 1 << i16;
                }
            }
            i16++;
            size3 = i18;
            paddingBottom = i19;
            i12 = i5;
        }
        int i22 = size3;
        int i23 = i10;
        int i24 = i12;
        boolean z7 = z3 && i14 == 2;
        int i25 = i23;
        boolean z8 = false;
        while (i17 > 0 && i25 > 0) {
            int i26 = Integer.MAX_VALUE;
            long j2 = 0;
            int i27 = 0;
            int i28 = 0;
            while (i28 < childCount2) {
                int i29 = i13;
                C0809M3 c0809m34 = (C0809M3) getChildAt(i28).getLayoutParams();
                boolean z9 = z7;
                if (c0809m34.f9146d) {
                    int i30 = c0809m34.f9144b;
                    if (i30 < i26) {
                        j2 = 1 << i28;
                        i26 = i30;
                        i27 = 1;
                    } else if (i30 == i26) {
                        j2 |= 1 << i28;
                        i27++;
                    }
                }
                i28++;
                z7 = z9;
                i13 = i29;
            }
            i4 = i13;
            boolean z10 = z7;
            j |= j2;
            if (i27 > i25) {
                break;
            }
            int i31 = i26 + 1;
            int i32 = 0;
            while (i32 < childCount2) {
                View childAt2 = getChildAt(i32);
                C0809M3 c0809m35 = (C0809M3) childAt2.getLayoutParams();
                boolean z11 = z3;
                long j3 = 1 << i32;
                if ((j2 & j3) != 0) {
                    if (z10 && c0809m35.f9147e) {
                        r11 = 1;
                        r11 = 1;
                        if (i25 == 1) {
                            childAt2.setPadding(i3 + i24, 0, i3, 0);
                        }
                    } else {
                        r11 = 1;
                    }
                    c0809m35.f9144b += r11;
                    c0809m35.f9148f = r11;
                    i25--;
                } else if (c0809m35.f9144b == i31) {
                    j |= j3;
                }
                i32++;
                z3 = z11;
            }
            z7 = z10;
            i13 = i4;
            z8 = true;
        }
        i4 = i13;
        boolean z12 = !z3 && i14 == 1;
        if (i25 > 0 && j != 0 && (i25 < i14 - 1 || z12 || i15 > 1)) {
            float bitCount = Long.bitCount(j);
            if (!z12) {
                if ((j & 1) != 0 && !((C0809M3) getChildAt(0).getLayoutParams()).f9147e) {
                    bitCount -= 0.5f;
                }
                int i33 = childCount2 - 1;
                if ((j & (1 << i33)) != 0 && !((C0809M3) getChildAt(i33).getLayoutParams()).f9147e) {
                    bitCount -= 0.5f;
                }
            }
            int i34 = bitCount > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? (int) ((i25 * i24) / bitCount) : 0;
            boolean z13 = z8;
            for (int i35 = 0; i35 < childCount2; i35++) {
                if ((j & (1 << i35)) != 0) {
                    View childAt3 = getChildAt(i35);
                    C0809M3 c0809m36 = (C0809M3) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c0809m36.f9145c = i34;
                        c0809m36.f9148f = true;
                        if (i35 == 0 && !c0809m36.f9147e) {
                            ((LinearLayout.LayoutParams) c0809m36).leftMargin = (-i34) / 2;
                        }
                        z13 = true;
                    } else if (c0809m36.f9143a) {
                        c0809m36.f9145c = i34;
                        c0809m36.f9148f = true;
                        ((LinearLayout.LayoutParams) c0809m36).rightMargin = (-i34) / 2;
                        z13 = true;
                    } else {
                        if (i35 != 0) {
                            ((LinearLayout.LayoutParams) c0809m36).leftMargin = i34 / 2;
                        }
                        if (i35 != childCount2 - 1) {
                            ((LinearLayout.LayoutParams) c0809m36).rightMargin = i34 / 2;
                        }
                    }
                }
            }
            z8 = z13;
        }
        if (z8) {
            for (int i36 = 0; i36 < childCount2; i36++) {
                View childAt4 = getChildAt(i36);
                C0809M3 c0809m37 = (C0809M3) childAt4.getLayoutParams();
                if (c0809m37.f9148f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c0809m37.f9144b * i24) + c0809m37.f9145c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i8, mode != 1073741824 ? i4 : i22);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.f20481t.f7585r = z;
    }

    public void setOnMenuItemClickListener(InterfaceC0873N3 interfaceC0873N3) {
        this.f20476A = interfaceC0873N3;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C0672K3 c0672k3 = this.f20481t;
        C0467H3 c0467h3 = c0672k3.f7577j;
        if (c0467h3 != null) {
            c0467h3.setImageDrawable(drawable);
        } else {
            c0672k3.f7579l = true;
            c0672k3.f7578k = drawable;
        }
    }

    public void setOverflowReserved(boolean z) {
        this.f20480s = z;
    }

    public void setPopupTheme(int i) {
        if (this.f20479r != i) {
            this.f20479r = i;
            if (i == 0) {
                this.f20478q = getContext();
            } else {
                this.f20478q = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setPresenter(C0672K3 c0672k3) {
        this.f20481t = c0672k3;
        c0672k3.f7575h = this;
        this.f20477p = c0672k3.f7570c;
    }

    @Override // p000.BO0, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0809M3(getContext(), attributeSet);
    }
}
