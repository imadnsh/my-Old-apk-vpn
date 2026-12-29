package com.adapty.p007ui.onboardings;

import android.content.Context;
import android.webkit.WebView;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingLoadedAction;
import com.adapty.p007ui.onboardings.errors.AdaptyOnboardingError;
import com.adapty.p007ui.onboardings.events.AdaptyOnboardingAnalyticsEvent;
import com.adapty.p007ui.onboardings.internal.p009ui.OnboardingViewModel;
import com.adapty.p007ui.onboardings.listeners.AdaptyOnboardingEventListener;
import com.safedk.android.analytics.brandsafety.creatives.C5614g;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.C5609l;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.AbstractC13263th0;
import p000.AbstractC13426uh0;
import p000.E12;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.ui.onboardings.AdaptyOnboardingView$observeViewModel$1$1", m28806f = "AdaptyOnboardingView.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyOnboardingView$observeViewModel$1$1 extends P32 implements Function2 {
    final /* synthetic */ OnboardingViewModel $vm;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AdaptyOnboardingView this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.ui.onboardings.AdaptyOnboardingView$observeViewModel$1$1$1", m28806f = "AdaptyOnboardingView.kt", m28807l = {C5609l.f39862e}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.ui.onboardings.AdaptyOnboardingView$observeViewModel$1$1$1 */
    public static final class C23351 extends P32 implements Function2 {
        final /* synthetic */ OnboardingViewModel $vm;
        int label;
        final /* synthetic */ AdaptyOnboardingView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23351(OnboardingViewModel onboardingViewModel, AdaptyOnboardingView adaptyOnboardingView, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.$vm = onboardingViewModel;
            this.this$0 = adaptyOnboardingView;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return new C23351(this.$vm, this.this$0, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C23351) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                InterfaceC13999y90 actions = this.$vm.getActions();
                final AdaptyOnboardingView adaptyOnboardingView = this.this$0;
                A90 a90 = new A90() { // from class: com.adapty.ui.onboardings.AdaptyOnboardingView.observeViewModel.1.1.1.1
                    @Override // p000.A90
                    public final Object emit(AdaptyOnboardingAction adaptyOnboardingAction, InterfaceC8489yF interfaceC8489yF) {
                        AdaptyOnboardingView.this.handleAction(adaptyOnboardingAction);
                        return Ti2.f14964a;
                    }
                };
                this.label = 1;
                if (actions.collect(a90, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            return Ti2.f14964a;
        }
    }

    @InterfaceC6427dM(m28805c = "com.adapty.ui.onboardings.AdaptyOnboardingView$observeViewModel$1$1$2", m28806f = "AdaptyOnboardingView.kt", m28807l = {288}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.ui.onboardings.AdaptyOnboardingView$observeViewModel$1$1$2 */
    public static final class C23362 extends P32 implements Function2 {
        final /* synthetic */ OnboardingViewModel $vm;
        int label;
        final /* synthetic */ AdaptyOnboardingView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23362(OnboardingViewModel onboardingViewModel, AdaptyOnboardingView adaptyOnboardingView, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.$vm = onboardingViewModel;
            this.this$0 = adaptyOnboardingView;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return new C23362(this.$vm, this.this$0, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C23362) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                InterfaceC13999y90 analytics = this.$vm.getAnalytics();
                final AdaptyOnboardingView adaptyOnboardingView = this.this$0;
                A90 a90 = new A90() { // from class: com.adapty.ui.onboardings.AdaptyOnboardingView.observeViewModel.1.1.2.1
                    @Override // p000.A90
                    public final Object emit(AdaptyOnboardingAnalyticsEvent adaptyOnboardingAnalyticsEvent, InterfaceC8489yF interfaceC8489yF) {
                        AdaptyOnboardingEventListener adaptyOnboardingEventListener;
                        adaptyOnboardingEventListener = AdaptyOnboardingView.this.delegate;
                        if (adaptyOnboardingEventListener != null) {
                            Context context = AdaptyOnboardingView.this.getContext();
                            AbstractC10379bz0.m10864p(context, "context");
                            adaptyOnboardingEventListener.onAnalyticsEvent(adaptyOnboardingAnalyticsEvent, context);
                        }
                        return Ti2.f14964a;
                    }
                };
                this.label = 1;
                if (analytics.collect(a90, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            return Ti2.f14964a;
        }
    }

    @InterfaceC6427dM(m28805c = "com.adapty.ui.onboardings.AdaptyOnboardingView$observeViewModel$1$1$3", m28806f = "AdaptyOnboardingView.kt", m28807l = {289}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.ui.onboardings.AdaptyOnboardingView$observeViewModel$1$1$3 */
    public static final class C23373 extends P32 implements Function2 {
        final /* synthetic */ OnboardingViewModel $vm;
        int label;
        final /* synthetic */ AdaptyOnboardingView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23373(OnboardingViewModel onboardingViewModel, AdaptyOnboardingView adaptyOnboardingView, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.$vm = onboardingViewModel;
            this.this$0 = adaptyOnboardingView;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return new C23373(this.$vm, this.this$0, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C23373) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                InterfaceC13999y90 errors = this.$vm.getErrors();
                final AdaptyOnboardingView adaptyOnboardingView = this.this$0;
                A90 a90 = new A90() { // from class: com.adapty.ui.onboardings.AdaptyOnboardingView.observeViewModel.1.1.3.1
                    @Override // p000.A90
                    public final Object emit(AdaptyOnboardingError adaptyOnboardingError, InterfaceC8489yF interfaceC8489yF) {
                        AdaptyOnboardingEventListener adaptyOnboardingEventListener;
                        adaptyOnboardingEventListener = AdaptyOnboardingView.this.delegate;
                        if (adaptyOnboardingEventListener != null) {
                            Context context = AdaptyOnboardingView.this.getContext();
                            AbstractC10379bz0.m10864p(context, "context");
                            adaptyOnboardingEventListener.onError(adaptyOnboardingError, context);
                        }
                        return Ti2.f14964a;
                    }
                };
                this.label = 1;
                if (errors.collect(a90, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            return Ti2.f14964a;
        }
    }

    @InterfaceC6427dM(m28805c = "com.adapty.ui.onboardings.AdaptyOnboardingView$observeViewModel$1$1$4", m28806f = "AdaptyOnboardingView.kt", m28807l = {290}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.ui.onboardings.AdaptyOnboardingView$observeViewModel$1$1$4 */
    public static final class C23384 extends P32 implements Function2 {
        final /* synthetic */ OnboardingViewModel $vm;
        int label;
        final /* synthetic */ AdaptyOnboardingView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23384(OnboardingViewModel onboardingViewModel, AdaptyOnboardingView adaptyOnboardingView, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.$vm = onboardingViewModel;
            this.this$0 = adaptyOnboardingView;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return new C23384(this.$vm, this.this$0, interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C23384) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                InterfaceC13999y90 onboardingLoaded = this.$vm.getOnboardingLoaded();
                final AdaptyOnboardingView adaptyOnboardingView = this.this$0;
                A90 a90 = new A90() { // from class: com.adapty.ui.onboardings.AdaptyOnboardingView.observeViewModel.1.1.4.1
                    @Override // p000.A90
                    public final Object emit(AdaptyOnboardingLoadedAction adaptyOnboardingLoadedAction, InterfaceC8489yF interfaceC8489yF) {
                        AdaptyOnboardingView.this.triggerFinishLoading(adaptyOnboardingLoadedAction);
                        return Ti2.f14964a;
                    }
                };
                this.label = 1;
                if (onboardingLoaded.collect(a90, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            return Ti2.f14964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyOnboardingView$observeViewModel$1$1(OnboardingViewModel onboardingViewModel, AdaptyOnboardingView adaptyOnboardingView, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$vm = onboardingViewModel;
        this.this$0 = adaptyOnboardingView;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AdaptyOnboardingView$observeViewModel$1$1 adaptyOnboardingView$observeViewModel$1$1 = new AdaptyOnboardingView$observeViewModel$1$1(this.$vm, this.this$0, interfaceC8489yF);
        adaptyOnboardingView$observeViewModel$1$1.L$0 = obj;
        return adaptyOnboardingView$observeViewModel$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AdaptyOnboardingView$observeViewModel$1$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        WebView webView;
        PlaceholderView placeholderView;
        WebView webView2;
        WebView webView3;
        PlaceholderView placeholderView2;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.L$0;
        AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new C23351(this.$vm, this.this$0, null), 3);
        AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new C23362(this.$vm, this.this$0, null), 3);
        AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new C23373(this.$vm, this.this$0, null), 3);
        AbstractC13263th0.m34687G(interfaceC1218SG, null, null, new C23384(this.$vm, this.this$0, null), 3);
        if (this.$vm.getHasFinishedLoading()) {
            webView = this.this$0.webView;
            String url = webView.getUrl();
            if (url == null || !E12.m1735v0(url, C5614g.f40092e, false)) {
                AdaptyOnboardingConfiguration onboardingConfig = this.$vm.getOnboardingConfig();
                if (onboardingConfig != null) {
                    AdaptyOnboardingView adaptyOnboardingView = this.this$0;
                    placeholderView = adaptyOnboardingView.placeholderView;
                    placeholderView.getView().setVisibility(0);
                    if (onboardingConfig.getRequestedLocale$adapty_ui_release() == null) {
                        webView3 = adaptyOnboardingView.webView;
                        webView3.loadUrl(onboardingConfig.getUrl$adapty_ui_release());
                    } else {
                        webView2 = adaptyOnboardingView.webView;
                        webView2.loadUrl(onboardingConfig.getUrl$adapty_ui_release(), AbstractC11112gW0.m29787f0(new Pair("Accept-Language", onboardingConfig.getRequestedLocale$adapty_ui_release())));
                    }
                }
            } else {
                placeholderView2 = this.this$0.placeholderView;
                placeholderView2.getView().setVisibility(8);
            }
        }
        return Ti2.f14964a;
    }
}
