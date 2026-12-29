package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.unity3d.services.UnityAdsConstants;
import p000.AbstractC0804Lz;
import p000.AbstractC0939O3;
import p000.AbstractC10535cw1;
import p000.AbstractC12602pe0;
import p000.AbstractC13935xn2;
import p000.C0331F3;
import p000.C0672K3;
import p000.C8073s;
import p000.Ko2;
import p000.LZ0;
import p000.MenuC12588pZ0;
import p000.ViewOnClickListenerC8212u3;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class ActionBarContextView extends ViewGroup {

    /* renamed from: a */
    public final C8073s f20425a;

    /* renamed from: b */
    public final Context f20426b;

    /* renamed from: c */
    public ActionMenuView f20427c;

    /* renamed from: d */
    public C0672K3 f20428d;

    /* renamed from: e */
    public int f20429e;

    /* renamed from: f */
    public Ko2 f20430f;

    /* renamed from: g */
    public boolean f20431g;

    /* renamed from: h */
    public boolean f20432h;

    /* renamed from: i */
    public CharSequence f20433i;

    /* renamed from: j */
    public CharSequence f20434j;

    /* renamed from: k */
    public View f20435k;

    /* renamed from: l */
    public View f20436l;

    /* renamed from: m */
    public View f20437m;

    /* renamed from: n */
    public LinearLayout f20438n;

    /* renamed from: o */
    public TextView f20439o;

    /* renamed from: p */
    public TextView f20440p;

    /* renamed from: q */
    public final int f20441q;

    /* renamed from: r */
    public final int f20442r;

    /* renamed from: s */
    public boolean f20443s;

    /* renamed from: t */
    public final int f20444t;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968606);
        int resourceId;
        this.f20425a = new C8073s(this);
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(2130968580, typedValue, true) || typedValue.resourceId == 0) {
            this.f20426b = context;
        } else {
            this.f20426b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC10535cw1.f42922d, 2130968606, 0);
        setBackground((!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) ? obtainStyledAttributes.getDrawable(0) : AbstractC12602pe0.m33386y(resourceId, context));
        this.f20441q = obtainStyledAttributes.getResourceId(5, 0);
        this.f20442r = obtainStyledAttributes.getResourceId(4, 0);
        this.f20429e = obtainStyledAttributes.getLayoutDimension(3, 0);
        this.f20444t = obtainStyledAttributes.getResourceId(2, 2131558405);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: f */
    public static int m9381f(View view, int i, int i2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, i - view.getMeasuredWidth());
    }

    /* renamed from: g */
    public static int m9382g(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int m4587d = AbstractC0804Lz.m4587d(i3, measuredHeight, 2, i2);
        if (z) {
            view.layout(i - measuredWidth, m4587d, i, measuredHeight + m4587d);
        } else {
            view.layout(i, m4587d, i + measuredWidth, measuredHeight + m4587d);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    /* renamed from: c */
    public final void m9383c(AbstractC0939O3 abstractC0939O3) {
        View view = this.f20435k;
        if (view == null) {
            View inflate = LayoutInflater.from(getContext()).inflate(this.f20444t, (ViewGroup) this, false);
            this.f20435k = inflate;
            addView(inflate);
        } else if (view.getParent() == null) {
            addView(this.f20435k);
        }
        View findViewById = this.f20435k.findViewById(2131361873);
        this.f20436l = findViewById;
        findViewById.setOnClickListener(new ViewOnClickListenerC8212u3(abstractC0939O3, 0));
        MenuC12588pZ0 mo5116e = abstractC0939O3.mo5116e();
        C0672K3 c0672k3 = this.f20428d;
        if (c0672k3 != null) {
            c0672k3.m3956l();
            C0331F3 c0331f3 = c0672k3.f7588u;
            if (c0331f3 != null && c0331f3.m1254b()) {
                c0331f3.f2040j.dismiss();
            }
        }
        C0672K3 c0672k32 = new C0672K3(getContext());
        this.f20428d = c0672k32;
        c0672k32.f7580m = true;
        c0672k32.f7581n = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        mo5116e.m33299b(this.f20428d, this.f20426b);
        C0672K3 c0672k33 = this.f20428d;
        LZ0 lz0 = c0672k33.f7575h;
        if (lz0 == null) {
            LZ0 lz02 = (LZ0) c0672k33.f7571d.inflate(c0672k33.f7573f, (ViewGroup) this, false);
            c0672k33.f7575h = lz02;
            lz02.mo4441a(c0672k33.f7570c);
            c0672k33.mo1914h(true);
        }
        LZ0 lz03 = c0672k33.f7575h;
        if (lz0 != lz03) {
            ((ActionMenuView) lz03).setPresenter(c0672k33);
        }
        ActionMenuView actionMenuView = (ActionMenuView) lz03;
        this.f20427c = actionMenuView;
        actionMenuView.setBackground(null);
        addView(this.f20427c, layoutParams);
    }

    /* renamed from: d */
    public final void m9384d() {
        if (this.f20438n == null) {
            LayoutInflater.from(getContext()).inflate(2131558400, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f20438n = linearLayout;
            this.f20439o = (TextView) linearLayout.findViewById(2131361863);
            this.f20440p = (TextView) this.f20438n.findViewById(2131361862);
            int i = this.f20441q;
            if (i != 0) {
                this.f20439o.setTextAppearance(getContext(), i);
            }
            int i2 = this.f20442r;
            if (i2 != 0) {
                this.f20440p.setTextAppearance(getContext(), i2);
            }
        }
        this.f20439o.setText(this.f20433i);
        this.f20440p.setText(this.f20434j);
        boolean isEmpty = TextUtils.isEmpty(this.f20433i);
        boolean isEmpty2 = TextUtils.isEmpty(this.f20434j);
        this.f20440p.setVisibility(!isEmpty2 ? 0 : 8);
        this.f20438n.setVisibility((isEmpty && isEmpty2) ? 8 : 0);
        if (this.f20438n.getParent() == null) {
            addView(this.f20438n);
        }
    }

    /* renamed from: e */
    public final void m9385e() {
        removeAllViews();
        this.f20437m = null;
        this.f20427c = null;
        this.f20428d = null;
        View view = this.f20436l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.f20430f != null ? this.f20425a.f56612a : getVisibility();
    }

    public int getContentHeight() {
        return this.f20429e;
    }

    public CharSequence getSubtitle() {
        return this.f20434j;
    }

    public CharSequence getTitle() {
        return this.f20433i;
    }

    @Override // android.view.View
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i) {
        if (i != getVisibility()) {
            Ko2 ko2 = this.f20430f;
            if (ko2 != null) {
                ko2.m4192b();
            }
            super.setVisibility(i);
        }
    }

    /* renamed from: i */
    public final Ko2 m9387i(int i, long j) {
        Ko2 ko2 = this.f20430f;
        if (ko2 != null) {
            ko2.m4192b();
        }
        C8073s c8073s = this.f20425a;
        if (i != 0) {
            Ko2 m35842b = AbstractC13935xn2.m35842b(this);
            m35842b.m4191a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            m35842b.m4193c(j);
            ((ActionBarContextView) c8073s.f56614c).f20430f = m35842b;
            c8073s.f56612a = i;
            m35842b.m4194d(c8073s);
            return m35842b;
        }
        if (getVisibility() != 0) {
            setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        }
        Ko2 m35842b2 = AbstractC13935xn2.m35842b(this);
        m35842b2.m4191a(1.0f);
        m35842b2.m4193c(j);
        ((ActionBarContextView) c8073s.f56614c).f20430f = m35842b2;
        c8073s.f56612a = i;
        m35842b2.m4194d(c8073s);
        return m35842b2;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC10535cw1.f42919a, 2130968583, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(13, 0));
        obtainStyledAttributes.recycle();
        C0672K3 c0672k3 = this.f20428d;
        if (c0672k3 != null) {
            Configuration configuration2 = c0672k3.f7569b.getResources().getConfiguration();
            int i = configuration2.screenWidthDp;
            int i2 = configuration2.screenHeightDp;
            c0672k3.f7584q = (configuration2.smallestScreenWidthDp > 600 || i > 600 || (i > 960 && i2 > 720) || (i > 720 && i2 > 960)) ? 5 : (i >= 500 || (i > 640 && i2 > 480) || (i > 480 && i2 > 640)) ? 4 : i >= 360 ? 3 : 2;
            MenuC12588pZ0 menuC12588pZ0 = c0672k3.f7570c;
            if (menuC12588pZ0 != null) {
                menuC12588pZ0.m33305p(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0672K3 c0672k3 = this.f20428d;
        if (c0672k3 != null) {
            c0672k3.m3956l();
            C0331F3 c0331f3 = this.f20428d.f7588u;
            if (c0331f3 == null || !c0331f3.m1254b()) {
                return;
            }
            c0331f3.f2040j.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f20432h = false;
        }
        if (!this.f20432h) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f20432h = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f20432h = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = getLayoutDirection() == 1;
        int paddingRight = z2 ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.f20435k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f20435k.getLayoutParams();
            int i5 = z2 ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i6 = z2 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i7 = z2 ? paddingRight - i5 : paddingRight + i5;
            int m9382g = m9382g(this.f20435k, i7, paddingTop, paddingTop2, z2) + i7;
            paddingRight = z2 ? m9382g - i6 : m9382g + i6;
        }
        LinearLayout linearLayout = this.f20438n;
        if (linearLayout != null && this.f20437m == null && linearLayout.getVisibility() != 8) {
            paddingRight += m9382g(this.f20438n, paddingRight, paddingTop, paddingTop2, z2);
        }
        View view2 = this.f20437m;
        if (view2 != null) {
            m9382g(view2, paddingRight, paddingTop, paddingTop2, z2);
        }
        int paddingLeft = z2 ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        ActionMenuView actionMenuView = this.f20427c;
        if (actionMenuView != null) {
            m9382g(actionMenuView, paddingLeft, paddingTop, paddingTop2, !z2);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.f20429e;
        if (i3 <= 0) {
            i3 = View.MeasureSpec.getSize(i2);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int i4 = i3 - paddingBottom;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, Integer.MIN_VALUE);
        View view = this.f20435k;
        if (view != null) {
            int m9381f = m9381f(view, paddingLeft, makeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f20435k.getLayoutParams();
            paddingLeft = m9381f - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f20427c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = m9381f(this.f20427c, paddingLeft, makeMeasureSpec);
        }
        LinearLayout linearLayout = this.f20438n;
        if (linearLayout != null && this.f20437m == null) {
            if (this.f20443s) {
                this.f20438n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                int measuredWidth = this.f20438n.getMeasuredWidth();
                boolean z = measuredWidth <= paddingLeft;
                if (z) {
                    paddingLeft -= measuredWidth;
                }
                this.f20438n.setVisibility(z ? 0 : 8);
            } else {
                paddingLeft = m9381f(linearLayout, paddingLeft, makeMeasureSpec);
            }
        }
        View view2 = this.f20437m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i5 = layoutParams.width;
            int i6 = i5 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i5 >= 0) {
                paddingLeft = Math.min(i5, paddingLeft);
            }
            int i7 = layoutParams.height;
            int i8 = i7 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i7 >= 0) {
                i4 = Math.min(i7, i4);
            }
            this.f20437m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i6), View.MeasureSpec.makeMeasureSpec(i4, i8));
        }
        if (this.f20429e > 0) {
            setMeasuredDimension(size, i3);
            return;
        }
        int childCount = getChildCount();
        int i9 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            int measuredHeight = getChildAt(i10).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i9) {
                i9 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i9);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f20431g = false;
        }
        if (!this.f20431g) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f20431g = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f20431g = false;
        return true;
    }

    public void setContentHeight(int i) {
        this.f20429e = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f20437m;
        if (view2 != null) {
            removeView(view2);
        }
        this.f20437m = view;
        if (view != null && (linearLayout = this.f20438n) != null) {
            removeView(linearLayout);
            this.f20438n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f20434j = charSequence;
        m9384d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f20433i = charSequence;
        m9384d();
        AbstractC13935xn2.m35858r(this, charSequence);
    }

    public void setTitleOptional(boolean z) {
        if (z != this.f20443s) {
            requestLayout();
        }
        this.f20443s = z;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
