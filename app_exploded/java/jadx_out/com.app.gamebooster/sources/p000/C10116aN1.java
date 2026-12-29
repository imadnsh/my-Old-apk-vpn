package p000;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.Animation;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m32050d2 = {"LaN1;", "LRM1;", "LbN1;", "<init>", "()V", "react-native-screens_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: aN1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10116aN1 extends RM1 implements InterfaceC10279bN1 {

    /* renamed from: h */
    public C6685hI f19994h;

    /* renamed from: i */
    public Toolbar f19995i;

    /* renamed from: j */
    public boolean f19996j;

    /* renamed from: k */
    public boolean f19997k;

    /* renamed from: l */
    public C1317Tp f19998l;

    /* renamed from: m */
    public View f19999m;

    /* renamed from: n */
    public C8359wI f20000n;

    /* renamed from: o */
    public C11599jV0 f20001o;

    /* renamed from: p */
    public C12073mN1 f20002p;

    /* renamed from: q */
    public C1231ST f20003q;

    /* renamed from: r */
    public KT1 f20004r;

    /* renamed from: s */
    public C0716Ke f20005s;

    /* renamed from: t */
    public Qt2 f20006t;

    public C10116aN1() {
        throw new IllegalStateException("ScreenStack fragments should never be restored. Follow instructions from https://github.com/software-mansion/react-native-screens/issues/17#issuecomment-424704067 to properly configure your main activity.");
    }

    @Override // p000.RM1, p000.SM1
    /* renamed from: a */
    public final boolean mo6346a() {
        int ordinal = getScreen().f2612k.ordinal();
        return ordinal == 2 || ordinal == 3;
    }

    @Override // p000.RM1, p000.SM1
    /* renamed from: b */
    public final void mo6347b() {
        super.mo6347b();
        C10442cN1 headerConfig = getScreen().getHeaderConfig();
        if (headerConfig != null) {
            headerConfig.m11029d();
        }
    }

    /* renamed from: n */
    public final boolean m9242n() {
        HM1 container = getScreen().getContainer();
        if (!(container instanceof WM1)) {
            throw new IllegalStateException("ScreenStackFragment added into a non-stack container");
        }
        if (!AbstractC10379bz0.m10859k(((WM1) container).getRootScreen(), getScreen())) {
            return true;
        }
        AbstractComponentCallbacksC1822o parentFragment = getParentFragment();
        if (parentFragment instanceof C10116aN1) {
            return ((C10116aN1) parentFragment).m9242n();
        }
        return false;
    }

    /* renamed from: o */
    public final void m9243o() {
        HM1 container = getScreen().getContainer();
        if (!(container instanceof WM1)) {
            throw new IllegalStateException("ScreenStackFragment added into a non-stack container");
        }
        WM1 wm1 = (WM1) container;
        wm1.getClass();
        wm1.f16880i.add(this);
        wm1.f5673d = true;
        wm1.m3075g();
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final Animation onCreateAnimation(int i, boolean z, int i2) {
        return null;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final Animator onCreateAnimator(int i, boolean z, int i2) {
        if (!Cg2.m1347s0(getScreen())) {
            return null;
        }
        int i3 = 5;
        final int i4 = 1;
        final int i5 = 0;
        if (!z) {
            final KT1 m9247s = m9247s();
            C1231ST m9246r = m9246r(false);
            DM1 screen = getScreen();
            C12073mN1 c12073mN1 = this.f20002p;
            if (c12073mN1 == null) {
                AbstractC10379bz0.m10851d0("coordinatorLayout");
                throw null;
            }
            AbstractC10379bz0.m10865q(screen, "screen");
            AnimatorSet animatorSet = new AnimatorSet();
            ValueAnimator ofFloat = ValueAnimator.ofFloat(m9246r.f13901a.getAlpha(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            ofFloat.addUpdateListener(new C1551XP(m9246r, i3));
            int bottom = c12073mN1.getBottom();
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (bottom - r5.getTop()) - m9247s.f7965a.getTranslationY());
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: HT1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    switch (i4) {
                        case 0:
                            AbstractC10379bz0.m10865q(valueAnimator, "it");
                            Object animatedValue = valueAnimator.getAnimatedValue();
                            AbstractC10379bz0.m10863o(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                            m9247s.m4132f(((Float) animatedValue).floatValue());
                            break;
                        default:
                            AbstractC10379bz0.m10865q(valueAnimator, "it");
                            Object animatedValue2 = valueAnimator.getAnimatedValue();
                            AbstractC10379bz0.m10863o(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                            m9247s.m4132f(((Float) animatedValue2).floatValue());
                            break;
                    }
                }
            });
            animatorSet.play(ofFloat).with(ofFloat2);
            m9247s.m4128a(animatorSet, false, this);
            return animatorSet;
        }
        final KT1 m9247s2 = m9247s();
        C1231ST m9246r2 = m9246r(false);
        DM1 screen2 = getScreen();
        if (this.f20002p == null) {
            AbstractC10379bz0.m10851d0("coordinatorLayout");
            throw null;
        }
        AbstractC10379bz0.m10865q(screen2, "screen");
        AnimatorSet animatorSet2 = new AnimatorSet();
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, m9246r2.f13902b);
        ofFloat3.addUpdateListener(new C1551XP(m9246r2, i3));
        C11050g50 c11050g50 = new C11050g50(new C11599jV0(m9247s2, 29), new NL1(22));
        DM1 dm1 = m9247s2.f7965a;
        ValueAnimator ofObject = ValueAnimator.ofObject(c11050g50, Float.valueOf(dm1.getHeight()), Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
        ofObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: HT1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i5) {
                    case 0:
                        AbstractC10379bz0.m10865q(valueAnimator, "it");
                        Object animatedValue = valueAnimator.getAnimatedValue();
                        AbstractC10379bz0.m10863o(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        m9247s2.m4132f(((Float) animatedValue).floatValue());
                        break;
                    default:
                        AbstractC10379bz0.m10865q(valueAnimator, "it");
                        Object animatedValue2 = valueAnimator.getAnimatedValue();
                        AbstractC10379bz0.m10863o(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                        m9247s2.m4132f(((Float) animatedValue2).floatValue());
                        break;
                }
            }
        });
        AnimatorSet.Builder play = dm1.getSheetInitialDetentIndex() > dm1.getSheetLargestUndimmedDetentIndex() ? animatorSet2.play(ofObject) : null;
        if (play != null) {
            play.with(ofFloat3);
        }
        m9247s2.m4128a(animatorSet2, true, this);
        return animatorSet2;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        AbstractC10379bz0.m10865q(menu, "menu");
        AbstractC10379bz0.m10865q(menuInflater, "inflater");
        m9248t(menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // p000.RM1, androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Integer valueOf;
        ColorStateList colorStateList;
        C6685hI c6685hI;
        C6685hI c6685hI2;
        C6685hI c6685hI3;
        AbstractC10379bz0.m10865q(layoutInflater, "inflater");
        Context requireContext = requireContext();
        AbstractC10379bz0.m10864p(requireContext, "requireContext(...)");
        this.f20002p = new C12073mN1(requireContext, this);
        DM1 screen = getScreen();
        C1017PF c1017pf = new C1017PF(-1, -1);
        c1017pf.m5563b(Cg2.m1347s0(getScreen()) ? new BottomSheetBehavior() : this.f19997k ? null : new AppBarLayout$ScrollingViewBehavior());
        screen.setLayoutParams(c1017pf);
        C12073mN1 c12073mN1 = this.f20002p;
        if (c12073mN1 == null) {
            AbstractC10379bz0.m10851d0("coordinatorLayout");
            throw null;
        }
        DM1 screen2 = getScreen();
        AbstractC10369bv2.m10771J(screen2);
        c12073mN1.addView(screen2);
        int i = 0;
        if (Cg2.m1347s0(getScreen())) {
            getScreen().setClipToOutline(true);
            DM1 screen3 = getScreen();
            float max = Math.max(AbstractC13263th0.m34703X(screen3.getSheetCornerRadius()), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            UJ1 uj1 = new UJ1();
            UJ1 uj12 = new UJ1();
            C8340w c8340w = new C8340w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            C8340w c8340w2 = new C8340w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            C6505eZ c6505eZ = new C6505eZ(i);
            C6505eZ c6505eZ2 = new C6505eZ(i);
            C6505eZ c6505eZ3 = new C6505eZ(i);
            C6505eZ c6505eZ4 = new C6505eZ(i);
            Uv2 m8937p = AbstractC1676ZI.m8937p(0);
            CS1.m1189b(m8937p);
            C8340w c8340w3 = new C8340w(max);
            Uv2 m8937p2 = AbstractC1676ZI.m8937p(0);
            CS1.m1189b(m8937p2);
            C8340w c8340w4 = new C8340w(max);
            DS1 ds1 = new DS1();
            ds1.f2678a = m8937p;
            ds1.f2679b = m8937p2;
            ds1.f2680c = uj1;
            ds1.f2681d = uj12;
            ds1.f2682e = c8340w3;
            ds1.f2683f = c8340w4;
            ds1.f2684g = c8340w;
            ds1.f2685h = c8340w2;
            ds1.f2686i = c6505eZ;
            ds1.f2687j = c6505eZ2;
            ds1.f2688k = c6505eZ3;
            ds1.f2689l = c6505eZ4;
            RW0 rw0 = new RW0(ds1);
            Drawable background = screen3.getBackground();
            ColorDrawable colorDrawable = background instanceof ColorDrawable ? (ColorDrawable) background : null;
            if (colorDrawable != null) {
                valueOf = Integer.valueOf(colorDrawable.getColor());
            } else {
                Drawable background2 = screen3.getBackground();
                RW0 rw02 = background2 instanceof RW0 ? (RW0) background2 : null;
                valueOf = (rw02 == null || (colorStateList = rw02.f13172b.f11617e) == null) ? null : Integer.valueOf(colorStateList.getDefaultColor());
            }
            if (valueOf == null) {
                KM1 contentWrapper = screen3.getContentWrapper();
                valueOf = contentWrapper == null ? null : AbstractC8978Ga2.m2672E(contentWrapper);
            }
            rw0.setTint(valueOf != null ? valueOf.intValue() : 0);
            screen3.setBackground(rw0);
            getScreen().setElevation(getScreen().getSheetElevation());
            KT1 m9247s = m9247s();
            BottomSheetBehavior<DM1> sheetBehavior = getScreen().getSheetBehavior();
            AbstractC10379bz0.m10862n(sheetBehavior);
            KT1.m4127b(m9247s, sheetBehavior, null, 6);
            C1231ST m9246r = m9246r(true);
            float f = m9246r.f13902b;
            C1098QT c1098qt = m9246r.f13901a;
            DM1 screen4 = getScreen();
            C12073mN1 c12073mN12 = this.f20002p;
            if (c12073mN12 == null) {
                AbstractC10379bz0.m10851d0("coordinatorLayout");
                throw null;
            }
            AbstractC10379bz0.m10865q(screen4, "screen");
            c12073mN12.addView(c1098qt, 0);
            if (screen4.getSheetInitialDetentIndex() > screen4.getSheetLargestUndimmedDetentIndex()) {
                c1098qt.setAlpha(f);
            } else {
                c1098qt.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
            DM1 screen5 = getScreen();
            BottomSheetBehavior<DM1> sheetBehavior2 = getScreen().getSheetBehavior();
            AbstractC10379bz0.m10862n(sheetBehavior2);
            AbstractC10379bz0.m10865q(screen5, "screen");
            C1166RT c1166rt = new C1166RT(screen5, c1098qt, f);
            m9246r.f13903c = c1166rt;
            sheetBehavior2.m16399t(c1166rt);
            if (!getScreen().getSheetShouldOverflowTopInset()) {
                final C1317Tp c1317Tp = new C1317Tp(0);
                this.f19998l = c1317Tp;
                final HM1 container = getScreen().getContainer();
                if (container != null) {
                    if (Build.VERSION.SDK_INT >= 30) {
                        container.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: XM1
                            @Override // android.view.View.OnApplyWindowInsetsListener
                            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                                AbstractC10379bz0.m10865q(view, "<unused var>");
                                AbstractC10379bz0.m10865q(windowInsets, "insets");
                                this.m9245q(Qt2.m6113g(HM1.this, windowInsets));
                                return windowInsets;
                            }
                        });
                    } else {
                        if (this.f20005s == null) {
                            this.f20005s = new C0716Ke();
                        }
                        C0716Ke c0716Ke = this.f20005s;
                        AbstractC10379bz0.m10862n(c0716Ke);
                        ((ArrayList) c0716Ke.f8090b).add(new C0367Fb(this, 5));
                    }
                }
                HM1 container2 = getScreen().getContainer();
                if (container2 != null) {
                    container2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: YM1
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                            DM1 screen6 = this.getScreen();
                            C1317Tp c1317Tp2 = C1317Tp.this;
                            c1317Tp2.getClass();
                            AbstractC10379bz0.m10865q(screen6, "screen");
                            c1317Tp2.f14997b = true;
                            c1317Tp2.m7105a(screen6);
                        }
                    });
                }
            }
            HM1 container3 = getScreen().getContainer();
            AbstractC10379bz0.m10862n(container3);
            C12073mN1 c12073mN13 = this.f20002p;
            if (c12073mN13 == null) {
                AbstractC10379bz0.m10851d0("coordinatorLayout");
                throw null;
            }
            c12073mN13.measure(View.MeasureSpec.makeMeasureSpec(container3.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(container3.getHeight(), 1073741824));
            C12073mN1 c12073mN14 = this.f20002p;
            if (c12073mN14 == null) {
                AbstractC10379bz0.m10851d0("coordinatorLayout");
                throw null;
            }
            c12073mN14.layout(0, 0, container3.getWidth(), container3.getHeight());
            if (Build.VERSION.SDK_INT < 30) {
                if (this.f20005s == null) {
                    this.f20005s = new C0716Ke();
                }
                C0716Ke c0716Ke2 = this.f20005s;
                AbstractC10379bz0.m10862n(c0716Ke2);
                ((ArrayList) c0716Ke2.f8090b).add(new C0367Fb(m9247s, 4));
                DM1 screen6 = getScreen();
                WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
                AbstractC12631pn2.m33424m(screen6, c0716Ke2);
            }
            AbstractC13935xn2.m35859s(getScreen(), new ZM1(m9247s, this));
        } else {
            Context context = getContext();
            if (context != null) {
                c6685hI = new C6685hI(context);
                c6685hI.setBackgroundColor(0);
                c6685hI.setLayoutParams(new C0912Ne());
            } else {
                c6685hI = null;
            }
            this.f19994h = c6685hI;
            C12073mN1 c12073mN15 = this.f20002p;
            if (c12073mN15 == null) {
                AbstractC10379bz0.m10851d0("coordinatorLayout");
                throw null;
            }
            c12073mN15.addView(c6685hI);
            if (this.f19996j && (c6685hI3 = this.f19994h) != null) {
                c6685hI3.setTargetElevation(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
            Toolbar toolbar = this.f19995i;
            if (toolbar != null && (c6685hI2 = this.f19994h) != null) {
                AbstractC10369bv2.m10771J(toolbar);
                c6685hI2.addView(toolbar);
            }
            setHasOptionsMenu(true);
        }
        C12073mN1 c12073mN16 = this.f20002p;
        if (c12073mN16 != null) {
            return c12073mN16;
        }
        AbstractC10379bz0.m10851d0("coordinatorLayout");
        throw null;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onPrepareOptionsMenu(Menu menu) {
        C10442cN1 headerConfig;
        AbstractC10379bz0.m10865q(menu, "menu");
        int ordinal = getScreen().f2612k.ordinal();
        if ((ordinal != 2 && ordinal != 3) || ((headerConfig = getScreen().getHeaderConfig()) != null && !headerConfig.f22456i)) {
            m9248t(menu);
        }
        super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onStart() {
        View view = this.f19999m;
        if (view != null) {
            view.requestFocus();
        }
        super.onStart();
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onStop() {
        PackageManager packageManager;
        Context context = getContext();
        if (context != null && (packageManager = context.getPackageManager()) != null && packageManager.hasSystemFeature("android.software.leanback")) {
            View screen = getScreen();
            while (true) {
                if (screen == null) {
                    screen = null;
                    break;
                } else if (screen.isFocused()) {
                    break;
                } else {
                    screen = screen instanceof ViewGroup ? ((ViewGroup) screen).getFocusedChild() : null;
                }
            }
            this.f19999m = screen;
        }
        super.onStop();
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public final void onViewCreated(View view, Bundle bundle) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onViewCreated(view, bundle);
    }

    /* renamed from: p */
    public final void m9244p() {
        if (isRemoving() && isDetached()) {
            return;
        }
        S92 reactContext = getScreen().getReactContext();
        int m4349E = LV1.m4349E(reactContext);
        EventDispatcher m4412z = LV1.m4412z(reactContext, getScreen().getId());
        if (m4412z != null) {
            m4412z.mo85g(new C12848r52(m4349E, getScreen().getId(), 16));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
    
        if (r3.getWidth() <= 0) goto L18;
     */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m9245q(p000.Qt2 r11) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C10116aN1.m9245q(Qt2):void");
    }

    /* renamed from: r */
    public final C1231ST m9246r(boolean z) {
        C1231ST c1231st = this.f20003q;
        if (c1231st == null || z) {
            if (c1231st != null) {
                BottomSheetBehavior<DM1> sheetBehavior = getScreen().getSheetBehavior();
                C1166RT c1166rt = c1231st.f13903c;
                if (c1166rt != null && sheetBehavior != null) {
                    sheetBehavior.f26995Z.remove(c1166rt);
                }
            }
            this.f20003q = new C1231ST(getScreen().getReactContext(), getScreen());
        }
        C1231ST c1231st2 = this.f20003q;
        AbstractC10379bz0.m10862n(c1231st2);
        return c1231st2;
    }

    /* renamed from: s */
    public final KT1 m9247s() {
        if (this.f20004r == null) {
            this.f20004r = new KT1(getScreen());
        }
        KT1 kt1 = this.f20004r;
        AbstractC10379bz0.m10862n(kt1);
        return kt1;
    }

    /* renamed from: t */
    public final void m9248t(Menu menu) {
        menu.clear();
        C10442cN1 headerConfig = getScreen().getHeaderConfig();
        int configSubviewsCount = headerConfig != null ? headerConfig.getConfigSubviewsCount() : 0;
        if (headerConfig == null || configSubviewsCount <= 0) {
            return;
        }
        for (int i = 0; i < configSubviewsCount; i++) {
            Object obj = headerConfig.f22454g.get(i);
            AbstractC10379bz0.m10864p(obj, "get(...)");
            if (((C11258hN1) obj).getType() == EnumC11095gN1.f45568e) {
                Context context = getContext();
                if (this.f20000n == null && context != null) {
                    C8359wI c8359wI = new C8359wI(context, this);
                    this.f20000n = c8359wI;
                    C11599jV0 c11599jV0 = this.f20001o;
                    if (c11599jV0 != null) {
                        c11599jV0.invoke(c8359wI);
                    }
                }
                MenuItem add = menu.add("");
                add.setShowAsAction(2);
                add.setActionView(this.f20000n);
                return;
            }
        }
    }
}
