package p000;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: cN1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10442cN1 extends AbstractC13661w50 implements InterfaceC13354uB1 {

    /* renamed from: C */
    public static final /* synthetic */ int f22450C = 0;

    /* renamed from: A */
    public boolean f22451A;

    /* renamed from: B */
    public final C10932fN1 f22452B;

    /* renamed from: f */
    public final C1294TT f22453f;

    /* renamed from: g */
    public final ArrayList f22454g;

    /* renamed from: h */
    public final C1283TI f22455h;

    /* renamed from: i */
    public boolean f22456i;

    /* renamed from: j */
    public boolean f22457j;

    /* renamed from: k */
    public String f22458k;

    /* renamed from: l */
    public int f22459l;

    /* renamed from: m */
    public String f22460m;

    /* renamed from: n */
    public String f22461n;

    /* renamed from: o */
    public float f22462o;

    /* renamed from: p */
    public int f22463p;

    /* renamed from: q */
    public Integer f22464q;

    /* renamed from: r */
    public boolean f22465r;

    /* renamed from: s */
    public boolean f22466s;

    /* renamed from: t */
    public boolean f22467t;

    /* renamed from: u */
    public boolean f22468u;

    /* renamed from: v */
    public int f22469v;

    /* renamed from: w */
    public boolean f22470w;

    /* renamed from: x */
    public final int f22471x;

    /* renamed from: y */
    public final int f22472y;

    /* renamed from: z */
    public final ViewOnClickListenerC7924pv f22473z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10442cN1(S92 s92) {
        super(s92);
        AbstractC10379bz0.m10865q(s92, "context");
        C1294TT c1294tt = new C1294TT(2);
        this.f22453f = c1294tt;
        this.f22454g = new ArrayList(3);
        this.f22473z = new ViewOnClickListenerC7924pv(this, 18);
        this.f22452B = new C10932fN1();
        setVisibility(8);
        C1283TI c1283ti = new C1283TI(s92, this);
        this.f22455h = c1283ti;
        this.f22471x = c1283ti.getContentInsetStart();
        this.f22472y = c1283ti.getContentInsetStartWithNavigation();
        TypedValue typedValue = new TypedValue();
        if (s92.getTheme().resolveAttribute(R.attr.colorPrimary, typedValue, true)) {
            c1283ti.setBackgroundColor(typedValue.data);
        }
        c1283ti.setClipChildren(false);
    }

    /* renamed from: a */
    public static void m11026a(C10442cN1 c10442cN1) {
        C10116aN1 screenFragment = c10442cN1.getScreenFragment();
        if (screenFragment != null) {
            WM1 screenStack = c10442cN1.getScreenStack();
            if (screenStack == null || !AbstractC10379bz0.m10859k(screenStack.getRootScreen(), screenFragment.getScreen())) {
                if (screenFragment.getScreen().getNativeBackButtonDismissalEnabled()) {
                    screenFragment.m9243o();
                    return;
                } else {
                    screenFragment.m6348h();
                    return;
                }
            }
            AbstractComponentCallbacksC1822o parentFragment = screenFragment.getParentFragment();
            if (parentFragment instanceof C10116aN1) {
                C10116aN1 c10116aN1 = (C10116aN1) parentFragment;
                if (c10116aN1.getScreen().getNativeBackButtonDismissalEnabled()) {
                    c10116aN1.m9243o();
                } else {
                    c10116aN1.m6348h();
                }
            }
        }
    }

    private final DM1 getScreen() {
        ViewParent parent = getParent();
        if (parent instanceof DM1) {
            return (DM1) parent;
        }
        return null;
    }

    private final WM1 getScreenStack() {
        DM1 screen = getScreen();
        HM1 container = screen != null ? screen.getContainer() : null;
        if (container instanceof WM1) {
            return (WM1) container;
        }
        return null;
    }

    /* renamed from: b */
    public final void m11027b() {
        DM1 screen;
        if (getParent() == null || this.f22467t || (screen = getScreen()) == null || screen.f2618q) {
            return;
        }
        m11029d();
    }

    /* renamed from: c */
    public final void m11028c(C1283TI c1283ti, boolean z) {
        int max;
        Object obj;
        if (z) {
            if (c1283ti.getNavigationIcon() != null) {
                max = c1283ti.getPaddingStart() + c1283ti.getCurrentContentInsetStart();
            } else {
                max = Math.max(c1283ti.getCurrentContentInsetStart(), c1283ti.getPaddingStart());
            }
            Iterator it = this.f22454g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (((C11258hN1) obj).getType() == EnumC11095gN1.f45564a) {
                        break;
                    }
                }
            }
            C11258hN1 c11258hN1 = (C11258hN1) obj;
            if (c11258hN1 != null) {
                max = c11258hN1.getLeft();
            }
            int paddingEnd = c1283ti.getPaddingEnd() + c1283ti.getCurrentContentInsetEnd();
            this.f22452B.m29425a(this, getScreen());
            int width = c1283ti.getWidth();
            int height = c1283ti.getHeight();
            float m34702W = AbstractC13263th0.m34702W(width);
            float m34702W2 = AbstractC13263th0.m34702W(height);
            float m34702W3 = AbstractC13263th0.m34702W(max);
            float m34702W4 = AbstractC13263th0.m34702W(paddingEnd);
            if (Math.abs(this.f59512b - m34702W) >= 0.9f || Math.abs(this.f59513c - m34702W2) >= 0.9f || Math.abs(this.f59514d - m34702W3) >= 0.9f || Math.abs(this.f59515e - m34702W4) >= 0.9f) {
                this.f59512b = m34702W;
                this.f59513c = m34702W2;
                this.f59514d = m34702W3;
                this.f59515e = m34702W4;
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putDouble("frameWidth", m34702W);
                writableNativeMap.putDouble("frameHeight", m34702W2);
                writableNativeMap.putDouble("paddingStart", m34702W3);
                writableNativeMap.putDouble("paddingEnd", m34702W4);
                InterfaceC13159t02 interfaceC13159t02 = this.f59511a;
                if (interfaceC13159t02 != null) {
                    interfaceC13159t02.updateState(writableNativeMap);
                }
            }
        }
    }

    /* renamed from: d */
    public final void m11029d() {
        Drawable navigationIcon;
        boolean z;
        boolean z2;
        C10116aN1 screenFragment;
        C10116aN1 screenFragment2;
        Toolbar toolbar;
        ReactContext m6353m;
        WM1 screenStack = getScreenStack();
        boolean z3 = screenStack == null || AbstractC10379bz0.m10859k(screenStack.getTopScreen(), getParent());
        if (this.f22470w && z3 && !this.f22467t) {
            C10116aN1 screenFragment3 = getScreenFragment();
            AppCompatActivity appCompatActivity = (AppCompatActivity) (screenFragment3 != null ? screenFragment3.getActivity() : null);
            if (appCompatActivity == null) {
                return;
            }
            String str = this.f22461n;
            C1283TI c1283ti = this.f22455h;
            if (str != null) {
                if (str.equals("rtl")) {
                    c1283ti.setLayoutDirection(1);
                } else if (AbstractC10379bz0.m10859k(this.f22461n, "ltr")) {
                    c1283ti.setLayoutDirection(0);
                }
            }
            DM1 screen = getScreen();
            if (screen != null) {
                if (getContext() instanceof ReactContext) {
                    Context context = getContext();
                    AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                    m6353m = (ReactContext) context;
                } else {
                    SM1 fragmentWrapper = screen.getFragmentWrapper();
                    m6353m = fragmentWrapper != null ? ((RM1) fragmentWrapper).m6353m() : null;
                }
                AbstractC0677K8.m4051z0(screen, appCompatActivity, m6353m);
            }
            boolean z4 = this.f22456i;
            C10932fN1 c10932fN1 = this.f22452B;
            if (z4) {
                if (c1283ti.getParent() != null && (screenFragment2 = getScreenFragment()) != null) {
                    C6685hI c6685hI = screenFragment2.f19994h;
                    if (c6685hI != null && (toolbar = screenFragment2.f19995i) != null && toolbar.getParent() == c6685hI) {
                        c6685hI.removeView(toolbar);
                    }
                    screenFragment2.f19995i = null;
                }
                c10932fN1.m29425a(this, getScreen());
                return;
            }
            if (c1283ti.getParent() == null && (screenFragment = getScreenFragment()) != null) {
                C6685hI c6685hI2 = screenFragment.f19994h;
                if (c6685hI2 != null) {
                    c6685hI2.addView(c1283ti);
                }
                C0912Ne c0912Ne = new C0912Ne();
                c0912Ne.f10349a = 0;
                c1283ti.setLayoutParams(c0912Ne);
                screenFragment.f19995i = c1283ti;
            }
            LayoutInflaterFactory2C7823of layoutInflaterFactory2C7823of = (LayoutInflaterFactory2C7823of) appCompatActivity.m9374g();
            if (layoutInflaterFactory2C7823of.f54163j instanceof Activity) {
                layoutInflaterFactory2C7823of.m33033B();
                AbstractC0677K8 abstractC0677K8 = layoutInflaterFactory2C7823of.f54168o;
                if (abstractC0677K8 instanceof C11342ht2) {
                    throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
                }
                layoutInflaterFactory2C7823of.f54169p = null;
                if (abstractC0677K8 != null) {
                    abstractC0677K8.mo4060Z();
                }
                layoutInflaterFactory2C7823of.f54168o = null;
                Object obj = layoutInflaterFactory2C7823of.f54163j;
                C13087sc2 c13087sc2 = new C13087sc2(c1283ti, obj instanceof Activity ? ((Activity) obj).getTitle() : layoutInflaterFactory2C7823of.f54170q, layoutInflaterFactory2C7823of.f54166m);
                layoutInflaterFactory2C7823of.f54168o = c13087sc2;
                layoutInflaterFactory2C7823of.f54166m.f50178b = c13087sc2.f57102y;
                c1283ti.setBackInvokedCallbackEnabled(true);
                layoutInflaterFactory2C7823of.mo10683b();
            }
            AbstractC0677K8 m9375h = appCompatActivity.m9375h();
            if (m9375h == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C10116aN1 screenFragment4 = getScreenFragment();
            m9375h.mo4066m0((screenFragment4 == null || !screenFragment4.m9242n() || this.f22465r) ? false : true);
            m9375h.mo4069t0(this.f22458k);
            if (TextUtils.isEmpty(this.f22458k)) {
                this.f22451A = true;
            }
            C10442cN1 c10442cN1 = c1283ti.f14611U;
            c1283ti.setContentInsetStartWithNavigation(c10442cN1.getPreferredContentInsetStartWithNavigation());
            int preferredContentInsetStart = c10442cN1.getPreferredContentInsetStart();
            int preferredContentInsetEnd = c10442cN1.getPreferredContentInsetEnd();
            c1283ti.m9406d();
            c1283ti.f20543t.m32675a(preferredContentInsetStart, preferredContentInsetEnd);
            c1283ti.setNavigationOnClickListener(this.f22473z);
            C10116aN1 screenFragment5 = getScreenFragment();
            if (screenFragment5 != null && screenFragment5.f19996j != (z2 = this.f22466s)) {
                C6685hI c6685hI3 = screenFragment5.f19994h;
                if (c6685hI3 != null) {
                    c6685hI3.setElevation(z2 ? 0.0f : AbstractC13263th0.m34703X(4.0f));
                }
                C6685hI c6685hI4 = screenFragment5.f19994h;
                if (c6685hI4 != null) {
                    c6685hI4.setStateListAnimator(null);
                }
                screenFragment5.f19996j = z2;
            }
            C10116aN1 screenFragment6 = getScreenFragment();
            if (screenFragment6 != null && screenFragment6.f19997k != (z = this.f22457j)) {
                ViewGroup.LayoutParams layoutParams = screenFragment6.getScreen().getLayoutParams();
                AbstractC10379bz0.m10863o(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
                ((C1017PF) layoutParams).m5563b(z ? null : new AppBarLayout$ScrollingViewBehavior());
                screenFragment6.f19997k = z;
            }
            TextView m34200x = AbstractC13032sC2.m34200x(c1283ti);
            int i = this.f22459l;
            if (i != 0) {
                c1283ti.setTitleTextColor(i);
            }
            if (m34200x != null) {
                String str2 = this.f22460m;
                if (str2 != null || this.f22463p > 0) {
                    int i2 = this.f22463p;
                    AssetManager assets = getContext().getAssets();
                    AbstractC10379bz0.m10864p(assets, "getAssets(...)");
                    m34200x.setTypeface(FB1.m2142M(null, 0, i2, str2, assets));
                }
                float f = this.f22462o;
                if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    m34200x.setTextSize(f);
                }
            }
            Integer num = this.f22464q;
            if (num != null) {
                c1283ti.setBackgroundColor(num.intValue());
            }
            if (this.f22469v != 0 && (navigationIcon = c1283ti.getNavigationIcon()) != null) {
                navigationIcon.setColorFilter(new PorterDuffColorFilter(this.f22469v, PorterDuff.Mode.SRC_ATOP));
            }
            for (int childCount = c1283ti.getChildCount() - 1; -1 < childCount; childCount--) {
                if (c1283ti.getChildAt(childCount) instanceof C11258hN1) {
                    c1283ti.removeViewAt(childCount);
                }
            }
            ArrayList arrayList = this.f22454g;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object obj2 = arrayList.get(i3);
                AbstractC10379bz0.m10864p(obj2, "get(...)");
                C11258hN1 c11258hN1 = (C11258hN1) obj2;
                EnumC11095gN1 type = c11258hN1.getType();
                if (type == EnumC11095gN1.f45567d) {
                    View childAt = c11258hN1.getChildAt(0);
                    ImageView imageView = childAt instanceof ImageView ? (ImageView) childAt : null;
                    if (imageView == null) {
                        throw new JSApplicationIllegalArgumentException("Back button header config view should have Image as first child");
                    }
                    m9375h.mo4067o0(imageView.getDrawable());
                } else {
                    C12598pc2 c12598pc2 = new C12598pc2(-1);
                    int ordinal = type.ordinal();
                    if (ordinal == 0) {
                        if (!this.f22468u) {
                            c1283ti.setNavigationIcon((Drawable) null);
                        }
                        c1283ti.setTitle((CharSequence) null);
                        c12598pc2.f54938a = 8388611;
                    } else if (ordinal == 1) {
                        ((ViewGroup.MarginLayoutParams) c12598pc2).width = -1;
                        c12598pc2.f54938a = 1;
                        c1283ti.setTitle((CharSequence) null);
                    } else if (ordinal == 2) {
                        c12598pc2.f54938a = 8388613;
                    }
                    c11258hN1.setLayoutParams(c12598pc2);
                    c1283ti.addView(c11258hN1);
                }
            }
            c10932fN1.m29425a(this, getScreen());
        }
    }

    public final int getConfigSubviewsCount() {
        return this.f22454g.size();
    }

    public final C10932fN1 getHeaderHeightUpdateProxy() {
        return this.f22452B;
    }

    @Override // p000.InterfaceC13354uB1
    public EnumC9441Op1 getPointerEvents() {
        return (EnumC9441Op1) this.f22453f.f14726b;
    }

    public final int getPreferredContentInsetEnd() {
        return this.f22471x;
    }

    public final int getPreferredContentInsetStart() {
        return this.f22471x;
    }

    public final int getPreferredContentInsetStartWithNavigation() {
        if (this.f22451A) {
            return 0;
        }
        return this.f22472y;
    }

    public final C10116aN1 getScreenFragment() {
        ViewParent parent = getParent();
        if (!(parent instanceof DM1)) {
            return null;
        }
        AbstractComponentCallbacksC1822o fragment = ((DM1) parent).getFragment();
        if (fragment instanceof C10116aN1) {
            return (C10116aN1) fragment;
        }
        return null;
    }

    public final C1283TI getToolbar() {
        return this.f22455h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f22470w = true;
        int m4350F = LV1.m4350F(this);
        Context context = getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher m4412z = LV1.m4412z((ReactContext) context, getId());
        if (m4412z != null) {
            m4412z.mo85g(new C12848r52(m4350F, getId(), 8));
        }
        m11029d();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f22470w = false;
        int m4350F = LV1.m4350F(this);
        Context context = getContext();
        AbstractC10379bz0.m10863o(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher m4412z = LV1.m4412z((ReactContext) context, getId());
        if (m4412z != null) {
            m4412z.mo85g(new C12848r52(m4350F, getId(), 10));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    public final void setBackButtonInCustomView(boolean z) {
        this.f22468u = z;
    }

    public final void setBackgroundColor(Integer num) {
        this.f22464q = num;
    }

    public final void setDirection(String str) {
        this.f22461n = str;
    }

    public final void setHeaderHidden(boolean z) {
        this.f22456i = z;
    }

    public final void setHeaderTranslucent(boolean z) {
        this.f22457j = z;
    }

    public final void setHidden(boolean z) {
        this.f22456i = z;
    }

    public final void setHideBackButton(boolean z) {
        this.f22465r = z;
    }

    public final void setHideShadow(boolean z) {
        this.f22466s = z;
    }

    public final void setTintColor(int i) {
        this.f22469v = i;
    }

    public final void setTitle(String str) {
        this.f22458k = str;
    }

    public final void setTitleColor(int i) {
        this.f22459l = i;
    }

    public final void setTitleEmpty(boolean z) {
        this.f22451A = z;
    }

    public final void setTitleFontFamily(String str) {
        this.f22460m = str;
    }

    public final void setTitleFontSize(float f) {
        this.f22462o = f;
    }

    public final void setTitleFontWeight(String str) {
        this.f22463p = FB1.m2168r0(str);
    }

    public final void setTranslucent(boolean z) {
        this.f22457j = z;
    }
}
