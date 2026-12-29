package com.adapty.p007ui.onboardings;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.net.http.SslError;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.adapty.internal.data.cloud.BrowserLauncher;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.onboardings.PlaceholderView;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingCloseAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingCustomAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingLoadedAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingOpenPaywallAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingStateUpdatedAction;
import com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel;
import com.adapty.p007ui.onboardings.listeners.AdaptyOnboardingEventListener;
import com.adapty.utils.AdaptyLogLevel;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC0624JU;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.AbstractC11925lV0;
import p000.AbstractC12794qn2;
import p000.AbstractC13019s81;
import p000.AbstractC13032sC2;
import p000.AbstractC13426uh0;
import p000.AbstractC13935xn2;
import p000.AbstractC13977y12;
import p000.AbstractC1609YI;
import p000.AbstractC1676ZI;
import p000.C0027AP;
import p000.C10987fk0;
import p000.C11574jI1;
import p000.C11698k32;
import p000.C9670Sw0;
import p000.GD0;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC7607lR;
import p000.Qt2;
import p000.Ti2;

@InterfaceC7607lR
@Metadata(m32049d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u000f\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\u0017J\u0017\u0010$\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010\u0017J#\u0010-\u001a\u00020\u000e*\u00020*2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000eH\u0002¢\u0006\u0004\b/\u0010\u0017J&\u00103\u001a\u00020\u000e2\u0014\b\u0004\u00102\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u000e00H\u0082\b¢\u0006\u0004\b3\u00104J\u001d\u00106\u001a\u00020\u000e2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000e05H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u000eH\u0002¢\u0006\u0004\b8\u0010\u0017R\u0014\u00109\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010>R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR \u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e050B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001b\u0010J\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u001d\u0010N\u001a\u0004\u0018\u0001018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010G\u001a\u0004\bL\u0010M¨\u0006O"}, m32050d2 = {"Lcom/adapty/ui/onboardings/AdaptyOnboardingView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;", "viewConfig", "Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;", "delegate", "LTi2;", "show", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;)V", "", "safeAreaPaddings", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;Z)V", "canGoBack", "()Z", "goBack", "()V", "onDetachedFromWindow", "Lcom/adapty/ui/onboardings/PlaceholderView$Default;", "createDefaultPlaceholderView", "(Landroid/content/Context;)Lcom/adapty/ui/onboardings/PlaceholderView$Default;", "Lcom/adapty/ui/onboardings/PlaceholderView$Custom;", "tryCreateCustomPlaceholderView", "(Landroid/content/Context;)Lcom/adapty/ui/onboardings/PlaceholderView$Custom;", "overrideSafeAreaPaddingsIfNeeded", "(Landroid/content/Context;)LTi2;", "observeViewModel", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;", "action", "handleAction", "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingAction;)V", "Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;", "triggerFinishLoading", "(Lcom/adapty/ui/onboardings/actions/AdaptyOnboardingLoadedAction;)V", "sendInsetsToWebView", "Landroid/webkit/WebView;", "LSw0;", "insets", "applyInsetsDp", "(Landroid/webkit/WebView;LSw0;Landroid/content/Context;)V", "injectUniversalInsetSupport", "Lkotlin/Function1;", "Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;", "block", "withViewModel", "(Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "runOnceWhenAttached", "(Lte0;)V", "executePendingActions", "webView", "Landroid/webkit/WebView;", "Lcom/adapty/ui/onboardings/PlaceholderView;", "placeholderView", "Lcom/adapty/ui/onboardings/PlaceholderView;", "Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;", "LSG;", "coroutineScope", "LSG;", "Ljava/util/Queue;", "pendingActions", "Ljava/util/Queue;", "Lcom/adapty/internal/data/cloud/BrowserLauncher;", "browserLauncher$delegate", "Lkotlin/Lazy;", "getBrowserLauncher", "()Lcom/adapty/internal/data/cloud/BrowserLauncher;", "browserLauncher", "viewModel$delegate", "getViewModel", "()Lcom/adapty/ui/onboardings/internal/ui/OnboardingViewModel;", "viewModel", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@SuppressLint({"SetJavaScriptEnabled"})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyOnboardingView extends FrameLayout {
    public static final int $stable = 8;

    /* renamed from: browserLauncher$delegate, reason: from kotlin metadata */
    private final Lazy browserLauncher;
    private final InterfaceC1218SG coroutineScope;
    private AdaptyOnboardingEventListener delegate;
    private final Queue<InterfaceC13254te0> pendingActions;
    private final PlaceholderView placeholderView;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;
    private final WebView webView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdaptyOnboardingView(Context context) {
        this(context, null, 0, 6, null);
        AbstractC10379bz0.m10865q(context, "context");
    }

    private final void applyInsetsDp(WebView webView, C9670Sw0 c9670Sw0, Context context) {
        float f = context.getResources().getDisplayMetrics().density;
        int m29576l0 = C10987fk0.m29576l0(c9670Sw0.f14253b / f);
        int m29576l02 = C10987fk0.m29576l0(c9670Sw0.f14255d / f);
        int m29576l03 = C10987fk0.m29576l0(c9670Sw0.f14252a / f);
        int m29576l04 = C10987fk0.m29576l0(c9670Sw0.f14254c / f);
        StringBuilder m2533o = GD0.m2533o(m29576l0, "\n            if (typeof window.updateInsets === 'function') {\n                window.updateInsets(", m29576l02, ", ", ", ");
        m2533o.append(m29576l03);
        m2533o.append(", ");
        m2533o.append(m29576l04);
        m2533o.append(");\n            } else {\n                console.log(\"[OnboardingView] updateInsets not defined\");\n            }\n        ");
        webView.evaluateJavascript(AbstractC13977y12.m35973e0(m2533o.toString()), null);
    }

    private final PlaceholderView.Default createDefaultPlaceholderView(Context context) {
        ProgressBar progressBar = new ProgressBar(context);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        Integer progressCustomColorOrNull = UtilsKt.getProgressCustomColorOrNull(context);
        if (progressCustomColorOrNull != null) {
            progressBar.setIndeterminateTintList(ColorStateList.valueOf(progressCustomColorOrNull.intValue()));
        }
        return new PlaceholderView.Default(progressBar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void executePendingActions() {
        while (!this.pendingActions.isEmpty()) {
            InterfaceC13254te0 poll = this.pendingActions.poll();
            if (poll != null) {
                poll.invoke();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BrowserLauncher getBrowserLauncher() {
        return (BrowserLauncher) this.browserLauncher.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OnboardingViewModel getViewModel() {
        return (OnboardingViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleAction(AdaptyOnboardingAction action) {
        AdaptyOnboardingEventListener adaptyOnboardingEventListener;
        if (action instanceof AdaptyOnboardingCloseAction) {
            AdaptyOnboardingEventListener adaptyOnboardingEventListener2 = this.delegate;
            if (adaptyOnboardingEventListener2 != null) {
                Context context = getContext();
                AbstractC10379bz0.m10864p(context, "context");
                adaptyOnboardingEventListener2.onCloseAction((AdaptyOnboardingCloseAction) action, context);
                return;
            }
            return;
        }
        if (action instanceof AdaptyOnboardingCustomAction) {
            AdaptyOnboardingEventListener adaptyOnboardingEventListener3 = this.delegate;
            if (adaptyOnboardingEventListener3 != null) {
                Context context2 = getContext();
                AbstractC10379bz0.m10864p(context2, "context");
                adaptyOnboardingEventListener3.onCustomAction((AdaptyOnboardingCustomAction) action, context2);
                return;
            }
            return;
        }
        if (action instanceof AdaptyOnboardingOpenPaywallAction) {
            AdaptyOnboardingEventListener adaptyOnboardingEventListener4 = this.delegate;
            if (adaptyOnboardingEventListener4 != null) {
                Context context3 = getContext();
                AbstractC10379bz0.m10864p(context3, "context");
                adaptyOnboardingEventListener4.onOpenPaywallAction((AdaptyOnboardingOpenPaywallAction) action, context3);
                return;
            }
            return;
        }
        if (action instanceof AdaptyOnboardingStateUpdatedAction) {
            AdaptyOnboardingEventListener adaptyOnboardingEventListener5 = this.delegate;
            if (adaptyOnboardingEventListener5 != null) {
                Context context4 = getContext();
                AbstractC10379bz0.m10864p(context4, "context");
                adaptyOnboardingEventListener5.onStateUpdatedAction((AdaptyOnboardingStateUpdatedAction) action, context4);
                return;
            }
            return;
        }
        if (!(action instanceof AdaptyOnboardingLoadedAction) || (adaptyOnboardingEventListener = this.delegate) == null) {
            return;
        }
        Context context5 = getContext();
        AbstractC10379bz0.m10864p(context5, "context");
        adaptyOnboardingEventListener.onFinishLoading((AdaptyOnboardingLoadedAction) action, context5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void injectUniversalInsetSupport() {
        this.webView.evaluateJavascript("window.updateInsets = function(top, bottom, left, right) {\n    console.log(\"[OnboardingView] Applying insets: top=\" + top + \" bottom=\" + bottom);\n\n    const root = document.documentElement;\n    root.style.boxSizing = \"border-box\";\n\n    document.body.style.margin = \"0\";\n    document.body.style.paddingTop = top + \"px\";\n    document.body.style.paddingBottom = bottom + \"px\";\n    document.body.style.paddingLeft = left + \"px\";\n    document.body.style.paddingRight = right + \"px\";\n    document.body.style.boxSizing = \"border-box\";\n    document.body.style.overflowX = \"hidden\";\n\n    const mainContainer = document.querySelector(\"#app, .main, .container, main, .content, body\");\n\n    if (mainContainer) {\n        mainContainer.style.boxSizing = \"border-box\";\n        mainContainer.style.paddingBottom = bottom + \"px\";\n        mainContainer.style.maxHeight = \"100vh\";\n        mainContainer.style.overflowY = \"auto\";\n    }\n\n    console.log(\"[OnboardingView] Layout adjusted\");\n};", null);
    }

    private final void observeViewModel() {
        runOnceWhenAttached(new AdaptyOnboardingView$observeViewModel$$inlined$withViewModel$1(this, this));
    }

    private final Ti2 overrideSafeAreaPaddingsIfNeeded(Context context) {
        Object m34972o;
        Object obj = null;
        try {
            int identifier = context.getResources().getIdentifier("adapty_onboarding_enable_safe_area_paddings", "bool", context.getPackageName());
            Integer valueOf = Integer.valueOf(identifier);
            if (identifier <= 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                runOnceWhenAttached(new C2332xc5e92e56(this, context, valueOf.intValue()));
                m34972o = Ti2.f14964a;
            } else {
                m34972o = null;
            }
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a == null) {
            obj = m34972o;
        } else {
            UtilsKt.log(AdaptyLogLevel.ERROR, new AdaptyOnboardingView$overrideSafeAreaPaddingsIfNeeded$2$1(m31478a));
        }
        return (Ti2) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void runOnceWhenAttached(InterfaceC13254te0 action) {
        if (isAttachedToWindow()) {
            action.invoke();
        } else {
            this.pendingActions.offer(action);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendInsetsToWebView() {
        C9670Sw0 mo2445g;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        Qt2 m33688a = AbstractC12794qn2.m33688a(this);
        if (m33688a == null || (mo2445g = m33688a.f12764a.mo2445g(519)) == null) {
            return;
        }
        WebView webView = this.webView;
        Context context = getContext();
        AbstractC10379bz0.m10864p(context, "context");
        applyInsetsDp(webView, mo2445g, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void triggerFinishLoading(AdaptyOnboardingLoadedAction action) {
        this.placeholderView.getView().setVisibility(8);
        AdaptyOnboardingEventListener adaptyOnboardingEventListener = this.delegate;
        if (adaptyOnboardingEventListener != null) {
            Context context = getContext();
            AbstractC10379bz0.m10864p(context, "context");
            adaptyOnboardingEventListener.onFinishLoading(action, context);
        }
        runOnceWhenAttached(new C2333x7afe7e14(this, this));
    }

    private final PlaceholderView.Custom tryCreateCustomPlaceholderView(Context context) {
        Object m34972o;
        Object obj = null;
        try {
            int identifier = context.getResources().getIdentifier("adapty_onboarding_placeholder_view", "layout", context.getPackageName());
            Integer valueOf = Integer.valueOf(identifier);
            if (identifier <= 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                View inflate = LayoutInflater.from(context).inflate(valueOf.intValue(), (ViewGroup) this, false);
                AbstractC10379bz0.m10864p(inflate, "from(context).inflate(resId, this, false)");
                m34972o = new PlaceholderView.Custom(inflate);
            } else {
                m34972o = null;
            }
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a == null) {
            obj = m34972o;
        } else {
            UtilsKt.log(AdaptyLogLevel.ERROR, new AdaptyOnboardingView$tryCreateCustomPlaceholderView$2$1(m31478a));
        }
        return (PlaceholderView.Custom) obj;
    }

    private final void withViewModel(Function1 block) {
        runOnceWhenAttached(new AdaptyOnboardingView$withViewModel$1(this, block));
    }

    public final boolean canGoBack() {
        return this.webView.canGoBack();
    }

    public final void goBack() {
        this.webView.goBack();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        OnboardingViewModel viewModel;
        super.onDetachedFromWindow();
        Context context = getContext();
        AbstractC10379bz0.m10864p(context, "context");
        Activity activityOrNull = UtilsKt.getActivityOrNull(context);
        if (!(activityOrNull != null ? activityOrNull.isChangingConfigurations() : false) && (viewModel = getViewModel()) != null) {
            viewModel.clearState();
        }
        AbstractC1676ZI.m8932k(this.coroutineScope, null);
        this.delegate = null;
    }

    public final void show(AdaptyOnboardingConfiguration viewConfig, AdaptyOnboardingEventListener delegate) {
        AbstractC10379bz0.m10865q(viewConfig, "viewConfig");
        AbstractC10379bz0.m10865q(delegate, "delegate");
        this.delegate = delegate;
        String url$adapty_ui_release = viewConfig.getUrl$adapty_ui_release();
        runOnceWhenAttached(new AdaptyOnboardingView$show$$inlined$withViewModel$1(this, viewConfig));
        this.placeholderView.getView().setVisibility(0);
        String requestedLocale$adapty_ui_release = viewConfig.getRequestedLocale$adapty_ui_release();
        if (requestedLocale$adapty_ui_release == null) {
            this.webView.loadUrl(url$adapty_ui_release);
        } else {
            this.webView.loadUrl(url$adapty_ui_release, AbstractC11112gW0.m29787f0(new Pair("Accept-Language", requestedLocale$adapty_ui_release)));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdaptyOnboardingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        AbstractC10379bz0.m10865q(context, "context");
    }

    public /* synthetic */ AdaptyOnboardingView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyOnboardingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AbstractC10379bz0.m10865q(context, "context");
        C11698k32 m8520b = AbstractC1609YI.m8520b();
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        this.coroutineScope = AbstractC1676ZI.m8923b(AbstractC13032sC2.m34158L(m8520b, AbstractC11925lV0.f51611a.f55730e));
        this.pendingActions = new ArrayDeque();
        this.browserLauncher = AbstractC13019s81.m34078U(AdaptyOnboardingView$browserLauncher$2.INSTANCE);
        this.viewModel = AbstractC13019s81.m34078U(new AdaptyOnboardingView$viewModel$2(this));
        WebView webView = new WebView(context);
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        webView.getSettings().setSupportMultipleWindows(true);
        webView.setFocusableInTouchMode(true);
        webView.addJavascriptInterface(new Object() { // from class: com.adapty.ui.onboardings.AdaptyOnboardingView$1$1
            @JavascriptInterface
            public final void postMessageString(String message) {
                AbstractC10379bz0.m10865q(message, "message");
                UtilsKt.log(AdaptyLogLevel.VERBOSE, new AdaptyOnboardingView$1$1$postMessageString$1(message));
                AdaptyOnboardingView adaptyOnboardingView = AdaptyOnboardingView.this;
                adaptyOnboardingView.runOnceWhenAttached(new C2327xb0c9302d(adaptyOnboardingView, message));
            }
        }, C5126m4.f35738d);
        webView.setWebViewClient(new WebViewClient() { // from class: com.adapty.ui.onboardings.AdaptyOnboardingView$1$2
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                AbstractC10379bz0.m10865q(request, "request");
                AbstractC10379bz0.m10865q(error, "error");
                UtilsKt.log(AdaptyLogLevel.ERROR, new AdaptyOnboardingView$1$2$onReceivedError$1(error));
                if (request.isForMainFrame()) {
                    AdaptyOnboardingView adaptyOnboardingView = AdaptyOnboardingView.this;
                    adaptyOnboardingView.runOnceWhenAttached(new C2328x6d62053c(adaptyOnboardingView, error));
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
                AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                AbstractC10379bz0.m10865q(request, "request");
                AbstractC10379bz0.m10865q(errorResponse, "errorResponse");
                UtilsKt.log(AdaptyLogLevel.ERROR, new AdaptyOnboardingView$1$2$onReceivedHttpError$1(errorResponse));
                if (request.isForMainFrame()) {
                    AdaptyOnboardingView adaptyOnboardingView = AdaptyOnboardingView.this;
                    adaptyOnboardingView.runOnceWhenAttached(new C2329x9f06a2e4(adaptyOnboardingView, errorResponse));
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
                AbstractC10379bz0.m10865q(handler, "handler");
                AbstractC10379bz0.m10865q(error, "error");
                UtilsKt.log(AdaptyLogLevel.ERROR, new AdaptyOnboardingView$1$2$onReceivedSslError$1(error));
                AdaptyOnboardingView adaptyOnboardingView = AdaptyOnboardingView.this;
                adaptyOnboardingView.runOnceWhenAttached(new C2330x47d6dd04(adaptyOnboardingView, error));
            }
        });
        webView.setWebChromeClient(new AdaptyOnboardingView$1$3(context, this));
        this.webView = webView;
        addView(webView, new FrameLayout.LayoutParams(-1, -1));
        PlaceholderView tryCreateCustomPlaceholderView = tryCreateCustomPlaceholderView(context);
        if (tryCreateCustomPlaceholderView != null) {
            addView(tryCreateCustomPlaceholderView.getView());
        } else {
            tryCreateCustomPlaceholderView = createDefaultPlaceholderView(context);
            View view = tryCreateCustomPlaceholderView.getView();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            addView(view, layoutParams);
        }
        this.placeholderView = tryCreateCustomPlaceholderView;
        addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.adapty.ui.onboardings.AdaptyOnboardingView.4
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v) {
                AdaptyOnboardingView.this.executePendingActions();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v) {
                AdaptyOnboardingView.this.pendingActions.clear();
            }
        });
        overrideSafeAreaPaddingsIfNeeded(context);
        observeViewModel();
    }

    public final void show(AdaptyOnboardingConfiguration viewConfig, AdaptyOnboardingEventListener delegate, boolean safeAreaPaddings) {
        AbstractC10379bz0.m10865q(viewConfig, "viewConfig");
        AbstractC10379bz0.m10865q(delegate, "delegate");
        runOnceWhenAttached(new AdaptyOnboardingView$show$$inlined$withViewModel$2(this, safeAreaPaddings));
        show(viewConfig, delegate);
    }
}
