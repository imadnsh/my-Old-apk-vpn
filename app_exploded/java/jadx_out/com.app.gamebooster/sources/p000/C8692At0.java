package p000;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.onesignal.common.AndroidUtils;
import com.unity3d.services.UnityAdsConstants;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import p000.C0034AW;
import p000.Vr2;

/* renamed from: At0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8692At0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f620f;

    /* renamed from: g */
    public final /* synthetic */ C13136st0 f621g;

    /* renamed from: h */
    public final /* synthetic */ RelativeLayout.LayoutParams f622h;

    /* renamed from: i */
    public final /* synthetic */ RelativeLayout.LayoutParams f623i;

    /* renamed from: j */
    public final /* synthetic */ C0034AW.b f624j;

    /* renamed from: k */
    public final /* synthetic */ Vr2.EnumC1451c f625k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8692At0(C13136st0 c13136st0, RelativeLayout.LayoutParams layoutParams, RelativeLayout.LayoutParams layoutParams2, C0034AW.b bVar, Vr2.EnumC1451c enumC1451c, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f621g = c13136st0;
        this.f622h = layoutParams;
        this.f623i = layoutParams2;
        this.f624j = bVar;
        this.f625k = enumC1451c;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C8692At0(this.f621g, this.f622h, this.f623i, this.f624j, this.f625k, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C8692At0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        int i;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i2 = this.f620f;
        Ti2 ti2 = Ti2.f14964a;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        C13136st0 c13136st0 = this.f621g;
        WebView webView = c13136st0.f57294a;
        Vr2.EnumC1451c enumC1451c = c13136st0.f57305l;
        if (webView != null) {
            webView.setLayoutParams(this.f622h);
            Activity activity = c13136st0.f57299f;
            AbstractC10379bz0.m10862n(activity);
            C0034AW c0034aw = new C0034AW(activity);
            c13136st0.f57311r = c0034aw;
            RelativeLayout.LayoutParams layoutParams = this.f623i;
            if (layoutParams != null) {
                c0034aw.setLayoutParams(layoutParams);
            }
            C0034AW c0034aw2 = c13136st0.f57311r;
            AbstractC10379bz0.m10862n(c0034aw2);
            c0034aw2.setParams(this.f624j);
            C0034AW c0034aw3 = c13136st0.f57311r;
            AbstractC10379bz0.m10862n(c0034aw3);
            c0034aw3.setListener(new C14275zt0(c13136st0));
            WebView webView2 = c13136st0.f57294a;
            AbstractC10379bz0.m10862n(webView2);
            if (webView2.getParent() != null) {
                WebView webView3 = c13136st0.f57294a;
                AbstractC10379bz0.m10862n(webView3);
                ViewParent parent = webView3.getParent();
                AbstractC10379bz0.m10863o(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) parent).removeAllViews();
            }
            C0523Hu c0523Hu = new C0523Hu(activity);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, enumC1451c == Vr2.EnumC1451c.FULL_SCREEN ? -1 : -2);
            layoutParams2.addRule(13);
            c0523Hu.setLayoutParams(layoutParams2);
            AndroidUtils.f38450a.getClass();
            if (AndroidUtils.m24980b(activity, "com.onesignal.inAppMessageHideDropShadow")) {
                c0523Hu.setCardElevation(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            } else {
                C11493ip2.f49568a.getClass();
                c0523Hu.setCardElevation(C11493ip2.m31334a(5));
            }
            C11493ip2.f49568a.getClass();
            c0523Hu.setRadius(C11493ip2.m31334a(8));
            c0523Hu.setClipChildren(false);
            c0523Hu.setClipToPadding(false);
            c0523Hu.setPreventCornerOverlap(false);
            c0523Hu.setCardBackgroundColor(0);
            c0523Hu.setTag("IN_APP_MESSAGE_CARD_VIEW_TAG");
            c0523Hu.addView(c13136st0.f57294a);
            C0034AW c0034aw4 = c13136st0.f57311r;
            AbstractC10379bz0.m10862n(c0034aw4);
            c0034aw4.setPadding(c13136st0.f57301h, c13136st0.f57303j, c13136st0.f57302i, c13136st0.f57304k);
            C0034AW c0034aw5 = c13136st0.f57311r;
            AbstractC10379bz0.m10862n(c0034aw5);
            c0034aw5.setClipChildren(false);
            C0034AW c0034aw6 = c13136st0.f57311r;
            AbstractC10379bz0.m10862n(c0034aw6);
            c0034aw6.setClipToPadding(false);
            C0034AW c0034aw7 = c13136st0.f57311r;
            AbstractC10379bz0.m10862n(c0034aw7);
            c0034aw7.addView(c0523Hu);
            Activity activity2 = c13136st0.f57299f;
            AbstractC10379bz0.m10862n(activity2);
            RelativeLayout relativeLayout = new RelativeLayout(activity2);
            c13136st0.f57310q = relativeLayout;
            relativeLayout.setBackgroundDrawable(new ColorDrawable(0));
            RelativeLayout relativeLayout2 = c13136st0.f57310q;
            AbstractC10379bz0.m10862n(relativeLayout2);
            relativeLayout2.setClipChildren(false);
            RelativeLayout relativeLayout3 = c13136st0.f57310q;
            AbstractC10379bz0.m10862n(relativeLayout3);
            relativeLayout3.setClipToPadding(false);
            RelativeLayout relativeLayout4 = c13136st0.f57310q;
            AbstractC10379bz0.m10862n(relativeLayout4);
            relativeLayout4.addView(c13136st0.f57311r);
            RelativeLayout relativeLayout5 = c13136st0.f57310q;
            AbstractC10379bz0.m10862n(relativeLayout5);
            boolean z = c13136st0.f57307n;
            C9199Kc1 c9199Kc1 = new C9199Kc1(relativeLayout5, -1, z ? -1 : -2, false, c13136st0.f57315v);
            c13136st0.f57298e = c9199Kc1;
            c9199Kc1.setBackgroundDrawable(new ColorDrawable(0));
            C9199Kc1 c9199Kc12 = c13136st0.f57298e;
            if (c9199Kc12 != null) {
                c9199Kc12.setTouchable(true);
            }
            C9199Kc1 c9199Kc13 = c13136st0.f57298e;
            if (c9199Kc13 != null) {
                enumC1451c.getClass();
                int i3 = Wr2.f17218a[enumC1451c.ordinal()];
                c9199Kc13.setFocusable(!(i3 == 1 || i3 == 2));
            }
            C9199Kc1 c9199Kc14 = c13136st0.f57298e;
            if (c9199Kc14 != null) {
                c9199Kc14.setClippingEnabled(false);
            }
            if (z) {
                i = 0;
            } else {
                int i4 = AbstractC13299tt0.f58058a[enumC1451c.ordinal()];
                if (i4 == 1) {
                    i = 49;
                } else if (i4 == 2) {
                    i = 81;
                } else {
                    if (i4 != 3 && i4 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = 1;
                }
            }
            int i5 = c13136st0.f57295b.f42871d ? 1000 : 1003;
            C9199Kc1 c9199Kc15 = c13136st0.f57298e;
            AbstractC10379bz0.m10862n(c9199Kc15);
            c9199Kc15.setWindowLayoutType(i5);
            C9199Kc1 c9199Kc16 = c13136st0.f57298e;
            if (c9199Kc16 != null) {
                Activity activity3 = c13136st0.f57299f;
                AbstractC10379bz0.m10862n(activity3);
                c9199Kc16.showAtLocation(activity3.getWindow().getDecorView().getRootView(), i, 0, 0);
            }
            if (c13136st0.f57312s != null) {
                C0034AW c0034aw8 = c13136st0.f57311r;
                AbstractC10379bz0.m10862n(c0034aw8);
                RelativeLayout relativeLayout6 = c13136st0.f57310q;
                AbstractC10379bz0.m10862n(relativeLayout6);
                C0523Hu c0523Hu2 = (C0523Hu) c0034aw8.findViewWithTag("IN_APP_MESSAGE_CARD_VIEW_TAG");
                AbstractC10379bz0.m10862n(c0523Hu2);
                AnimationAnimationListenerC13625vt0 animationAnimationListenerC13625vt0 = new AnimationAnimationListenerC13625vt0(c0523Hu2, c13136st0);
                int i6 = AbstractC13299tt0.f58058a[this.f625k.ordinal()];
                if (i6 == 1) {
                    WebView webView4 = c13136st0.f57294a;
                    AbstractC10379bz0.m10862n(webView4);
                    int height = webView4.getHeight();
                    C13092se1 c13092se1 = C13092se1.f57117a;
                    float f = (-height) - c13136st0.f57303j;
                    InterpolatorC13255te1 interpolatorC13255te1 = new InterpolatorC13255te1(0.1d, 8.0d);
                    c13092se1.getClass();
                    TranslateAnimation translateAnimation = new TranslateAnimation(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    translateAnimation.setDuration(1000);
                    translateAnimation.setInterpolator(interpolatorC13255te1);
                    translateAnimation.setAnimationListener(animationAnimationListenerC13625vt0);
                    c0523Hu2.setAnimation(translateAnimation);
                    translateAnimation.start();
                } else if (i6 == 2) {
                    WebView webView5 = c13136st0.f57294a;
                    AbstractC10379bz0.m10862n(webView5);
                    int height2 = webView5.getHeight();
                    C13092se1 c13092se12 = C13092se1.f57117a;
                    float f2 = height2 + c13136st0.f57304k;
                    InterpolatorC13255te1 interpolatorC13255te12 = new InterpolatorC13255te1(0.1d, 8.0d);
                    c13092se12.getClass();
                    TranslateAnimation translateAnimation2 = new TranslateAnimation(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    translateAnimation2.setDuration(1000);
                    translateAnimation2.setInterpolator(interpolatorC13255te12);
                    translateAnimation2.setAnimationListener(animationAnimationListenerC13625vt0);
                    c0523Hu2.setAnimation(translateAnimation2);
                    translateAnimation2.start();
                } else if (i6 == 3 || i6 == 4) {
                    C13092se1 c13092se13 = C13092se1.f57117a;
                    InterpolatorC13255te1 interpolatorC13255te13 = new InterpolatorC13255te1(0.1d, 8.0d);
                    c13092se13.getClass();
                    ScaleAnimation scaleAnimation = new ScaleAnimation(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 1, 0.5f, 1, 0.5f);
                    scaleAnimation.setDuration(1000);
                    scaleAnimation.setInterpolator(interpolatorC13255te13);
                    scaleAnimation.setAnimationListener(animationAnimationListenerC13625vt0);
                    c0034aw8.setAnimation(scaleAnimation);
                    ValueAnimator m34454b = C13136st0.m34454b(relativeLayout6, 0, c13136st0.f57297d ? 0 : C13136st0.f57292w, null);
                    scaleAnimation.start();
                    m34454b.start();
                }
            }
            this.f620f = 1;
            if (C13136st0.m34453a(c13136st0, this) == enumC1281TG) {
                return enumC1281TG;
            }
        }
        return ti2;
    }
}
