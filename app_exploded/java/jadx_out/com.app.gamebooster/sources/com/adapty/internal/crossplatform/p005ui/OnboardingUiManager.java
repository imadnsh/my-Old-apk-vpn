package com.adapty.internal.crossplatform.p005ui;

import android.content.Context;
import com.adapty.internal.crossplatform.SerializationHelper;
import com.adapty.p007ui.onboardings.AdaptyOnboardingView;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingCloseAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingCustomAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingLoadedAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingOpenPaywallAction;
import com.adapty.p007ui.onboardings.actions.AdaptyOnboardingStateUpdatedAction;
import com.adapty.p007ui.onboardings.errors.AdaptyOnboardingError;
import com.adapty.p007ui.onboardings.events.AdaptyOnboardingAnalyticsEvent;
import com.adapty.p007ui.onboardings.listeners.AdaptyOnboardingEventListener;
import com.ironsource.C5383v8;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10188ap2;
import p000.AbstractC10379bz0;
import p000.InterfaceC13449uo2;
import p000.InterfaceC9040He0;

@Metadata(m32049d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\f¢\u0006\u0004\b\u001b\u0010\u001cJU\u0010$\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u00152\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u00012\u0006\u0010!\u001a\u00020\u00062\"\b\u0002\u0010#\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f\u0018\u00010\"¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u0015¢\u0006\u0004\b&\u0010\u001aJE\u0010*\u001a\u00020)2\u0006\u0010\u0018\u001a\u00020'2.\b\u0002\u0010#\u001a(\u0012\u0004\u0012\u00020\u0006\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\"\u0018\u00010(¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R \u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\"\u00100\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b0\u00102\"\u0004\b3\u00104R0\u00107\u001a\u0010\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\f\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010>¨\u0006?"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;", "", "Lcom/adapty/internal/crossplatform/SerializationHelper;", "serializationHelper", "<init>", "(Lcom/adapty/internal/crossplatform/SerializationHelper;)V", "", "key", "Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;", "getData", "(Ljava/lang/String;)Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;", "data", "LTi2;", "putData", "(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;)V", "removeData", "(Ljava/lang/String;)V", "", "hasData", "(Ljava/lang/String;)Z", "handleSystemBack", "Lcom/adapty/ui/onboardings/AdaptyOnboardingView;", "getCurrentView", "()Lcom/adapty/ui/onboardings/AdaptyOnboardingView;", AdaptyUiEventListener.VIEW, "setCurrentView", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V", "clearCurrentView", "()V", "onboardingView", "Luo2;", "viewModelStoreOwner", "args", "id", "Lkotlin/Function3;", "platformViewOnEvent", "setupOnboardingView", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;)V", "clearOnboardingView", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;", "Lkotlin/Pair;", "Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;", "newOnboardingEventListener", "(Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;Lkotlin/Pair;)Lcom/adapty/ui/onboardings/listeners/AdaptyOnboardingEventListener;", "Lcom/adapty/internal/crossplatform/SerializationHelper;", "Ljava/util/concurrent/ConcurrentHashMap;", "cachedOnboardingUiData", "Ljava/util/concurrent/ConcurrentHashMap;", C5383v8.f38079m, "Z", "()Z", "setShown", "(Z)V", "Lkotlin/Function1;", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;", "uiEventsObserver", "Lkotlin/jvm/functions/Function1;", "getUiEventsObserver", "()Lkotlin/jvm/functions/Function1;", "setUiEventsObserver", "(Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class OnboardingUiManager {
    private final ConcurrentHashMap<String, OnboardingUiData> cachedOnboardingUiData;
    private boolean isShown;
    private WeakReference<AdaptyOnboardingView> onboardingView;
    private final SerializationHelper serializationHelper;
    private Function1 uiEventsObserver;

    public OnboardingUiManager(SerializationHelper serializationHelper) {
        AbstractC10379bz0.m10865q(serializationHelper, "serializationHelper");
        this.serializationHelper = serializationHelper;
        this.cachedOnboardingUiData = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdaptyOnboardingEventListener newOnboardingEventListener$default(OnboardingUiManager onboardingUiManager, AdaptyUiOnboardingView adaptyUiOnboardingView, Pair pair, int i, Object obj) {
        if ((i & 2) != 0) {
            pair = null;
        }
        return onboardingUiManager.newOnboardingEventListener(adaptyUiOnboardingView, pair);
    }

    public static /* synthetic */ void setupOnboardingView$default(OnboardingUiManager onboardingUiManager, AdaptyOnboardingView adaptyOnboardingView, InterfaceC13449uo2 interfaceC13449uo2, Object obj, String str, InterfaceC9040He0 interfaceC9040He0, int i, Object obj2) {
        if ((i & 16) != 0) {
            interfaceC9040He0 = null;
        }
        onboardingUiManager.setupOnboardingView(adaptyOnboardingView, interfaceC13449uo2, obj, str, interfaceC9040He0);
    }

    public final void clearCurrentView() {
        WeakReference<AdaptyOnboardingView> weakReference = this.onboardingView;
        if (weakReference != null) {
            weakReference.clear();
        }
    }

    public final void clearOnboardingView(AdaptyOnboardingView onboardingView) {
        AbstractC10379bz0.m10865q(onboardingView, "onboardingView");
        AbstractC10188ap2.m10473b(onboardingView, null);
    }

    public final AdaptyOnboardingView getCurrentView() {
        WeakReference<AdaptyOnboardingView> weakReference = this.onboardingView;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final OnboardingUiData getData(String key) {
        AbstractC10379bz0.m10865q(key, "key");
        return this.cachedOnboardingUiData.get(key);
    }

    public final Function1 getUiEventsObserver() {
        return this.uiEventsObserver;
    }

    public final boolean handleSystemBack(String key) {
        AbstractC10379bz0.m10865q(key, "key");
        return getData(key) != null;
    }

    public final boolean hasData(String key) {
        AbstractC10379bz0.m10865q(key, "key");
        return this.cachedOnboardingUiData.get(key) != null;
    }

    /* renamed from: isShown, reason: from getter */
    public final boolean getIsShown() {
        return this.isShown;
    }

    public final AdaptyOnboardingEventListener newOnboardingEventListener(final AdaptyUiOnboardingView view, final Pair<String, ? extends InterfaceC9040He0> platformViewOnEvent) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        return new AdaptyOnboardingEventListener() { // from class: com.adapty.internal.crossplatform.ui.OnboardingUiManager$newOnboardingEventListener$1
            private final void sendEvent(AdaptyUiEvent event) {
                Pair<String, InterfaceC9040He0> pair = platformViewOnEvent;
                if (pair == null) {
                    Function1 uiEventsObserver = this.getUiEventsObserver();
                    if (uiEventsObserver != null) {
                        uiEventsObserver.invoke(event);
                        return;
                    }
                    return;
                }
                String str = (String) pair.f51157a;
                InterfaceC9040He0 interfaceC9040He0 = (InterfaceC9040He0) pair.f51158b;
                String id = event.getId();
                String json = this.serializationHelper.toJson(event.getData());
                AbstractC10379bz0.m10864p(json, "serializationHelper.toJson(event.data)");
                interfaceC9040He0.invoke(str, id, json);
            }

            @Override // com.adapty.p007ui.onboardings.listeners.AdaptyOnboardingEventListener
            public void onAnalyticsEvent(AdaptyOnboardingAnalyticsEvent event, Context context) {
                AbstractC10379bz0.m10865q(event, "event");
                AbstractC10379bz0.m10865q(context, "context");
                sendEvent(AdaptyUiEventKt.fromOnboardingEvent(AdaptyUiEvent.INSTANCE, event, view));
            }

            @Override // com.adapty.p007ui.onboardings.listeners.AdaptyOnboardingEventListener
            public void onCloseAction(AdaptyOnboardingCloseAction action, Context context) {
                AbstractC10379bz0.m10865q(action, "action");
                AbstractC10379bz0.m10865q(context, "context");
                sendEvent(AdaptyUiEventKt.fromOnboardingEvent(AdaptyUiEvent.INSTANCE, action, view));
            }

            @Override // com.adapty.p007ui.onboardings.listeners.AdaptyOnboardingEventListener
            public void onCustomAction(AdaptyOnboardingCustomAction action, Context context) {
                AbstractC10379bz0.m10865q(action, "action");
                AbstractC10379bz0.m10865q(context, "context");
                sendEvent(AdaptyUiEventKt.fromOnboardingEvent(AdaptyUiEvent.INSTANCE, action, view));
            }

            @Override // com.adapty.p007ui.onboardings.listeners.AdaptyOnboardingEventListener
            public void onError(AdaptyOnboardingError error, Context context) {
                AbstractC10379bz0.m10865q(error, "error");
                AbstractC10379bz0.m10865q(context, "context");
                sendEvent(AdaptyUiEventKt.fromOnboardingEvent(AdaptyUiEvent.INSTANCE, error, view));
            }

            @Override // com.adapty.p007ui.onboardings.listeners.AdaptyOnboardingEventListener
            public void onFinishLoading(AdaptyOnboardingLoadedAction action, Context context) {
                AbstractC10379bz0.m10865q(action, "action");
                AbstractC10379bz0.m10865q(context, "context");
                sendEvent(AdaptyUiEventKt.fromOnboardingEvent(AdaptyUiEvent.INSTANCE, action, view));
            }

            @Override // com.adapty.p007ui.onboardings.listeners.AdaptyOnboardingEventListener
            public void onOpenPaywallAction(AdaptyOnboardingOpenPaywallAction action, Context context) {
                AbstractC10379bz0.m10865q(action, "action");
                AbstractC10379bz0.m10865q(context, "context");
                sendEvent(AdaptyUiEventKt.fromOnboardingEvent(AdaptyUiEvent.INSTANCE, action, view));
            }

            @Override // com.adapty.p007ui.onboardings.listeners.AdaptyOnboardingEventListener
            public void onStateUpdatedAction(AdaptyOnboardingStateUpdatedAction action, Context context) {
                AbstractC10379bz0.m10865q(action, "action");
                AbstractC10379bz0.m10865q(context, "context");
                sendEvent(AdaptyUiEventKt.fromOnboardingEvent(AdaptyUiEvent.INSTANCE, action, view));
            }
        };
    }

    public final void putData(String key, OnboardingUiData data) {
        AbstractC10379bz0.m10865q(key, "key");
        AbstractC10379bz0.m10865q(data, "data");
        this.cachedOnboardingUiData.put(key, data);
    }

    public final void removeData(String key) {
        AbstractC10379bz0.m10865q(key, "key");
        this.cachedOnboardingUiData.remove(key);
    }

    public final void setCurrentView(AdaptyOnboardingView view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.onboardingView = new WeakReference<>(view);
    }

    public final void setShown(boolean z) {
        this.isShown = z;
    }

    public final void setUiEventsObserver(Function1 function1) {
        this.uiEventsObserver = function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setupOnboardingView(final com.adapty.p007ui.onboardings.AdaptyOnboardingView r8, p000.InterfaceC13449uo2 r9, final java.lang.Object r10, final java.lang.String r11, final p000.InterfaceC9040He0 r12) {
        /*
            r7 = this;
            java.lang.String r0 = "onboardingView"
            p000.AbstractC10379bz0.m10865q(r8, r0)
            java.lang.String r0 = "id"
            p000.AbstractC10379bz0.m10865q(r11, r0)
            p000.AbstractC10188ap2.m10473b(r8, r9)
            boolean r9 = r8.isAttachedToWindow()
            if (r9 == 0) goto L6d
            boolean r9 = r10 instanceof java.lang.String
            r0 = 0
            if (r9 == 0) goto L1c
            r9 = r10
            java.lang.String r9 = (java.lang.String) r9
            goto L1d
        L1c:
            r9 = r0
        L1d:
            if (r9 == 0) goto L62
            com.adapty.internal.crossplatform.SerializationHelper r1 = access$getSerializationHelper$p(r7)
            int r2 = r9.length()     // Catch: java.lang.Throwable -> L34
            if (r2 <= 0) goto L2a
            goto L2b
        L2a:
            r9 = r0
        L2b:
            if (r9 == 0) goto L34
            java.lang.Class<com.adapty.internal.crossplatform.ui.CreateOnboardingViewArgs> r2 = com.adapty.internal.crossplatform.p005ui.CreateOnboardingViewArgs.class
            java.lang.Object r9 = r1.fromJson(r9, r2)     // Catch: java.lang.Throwable -> L34
            goto L35
        L34:
            r9 = r0
        L35:
            com.adapty.internal.crossplatform.ui.CreateOnboardingViewArgs r9 = (com.adapty.internal.crossplatform.p005ui.CreateOnboardingViewArgs) r9
            if (r9 != 0) goto L3a
            goto L62
        L3a:
            com.adapty.models.AdaptyOnboarding r10 = r9.getOnboarding()
            com.adapty.models.AdaptyWebPresentation r1 = r9.getExternalUrlsPresentation()
            if (r1 != 0) goto L46
            com.adapty.models.AdaptyWebPresentation r1 = com.adapty.models.AdaptyWebPresentation.InAppBrowser
        L46:
            com.adapty.ui.onboardings.AdaptyOnboardingConfiguration r10 = com.adapty.p007ui.AdaptyUI.getOnboardingConfiguration(r10, r1)
            com.adapty.internal.crossplatform.ui.AdaptyUiOnboardingView r1 = new com.adapty.internal.crossplatform.ui.AdaptyUiOnboardingView
            com.adapty.models.AdaptyOnboarding r9 = r9.getOnboarding()
            r1.<init>(r9, r11)
            if (r12 == 0) goto L5a
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r11, r12)
        L5a:
            com.adapty.ui.onboardings.listeners.AdaptyOnboardingEventListener r9 = r7.newOnboardingEventListener(r1, r0)
            r8.show(r10, r9)
            goto L6c
        L62:
            com.adapty.utils.AdaptyLogLevel r8 = com.adapty.utils.AdaptyLogLevel.ERROR
            com.adapty.internal.crossplatform.ui.OnboardingUiManager$setupOnboardingView$1$onboardingArgs$2$1 r9 = new com.adapty.internal.crossplatform.ui.OnboardingUiManager$setupOnboardingView$1$onboardingArgs$2$1
            r9.<init>(r10)
            com.adapty.internal.utils.LibraryGroupInternalsKt.log(r8, r9)
        L6c:
            return
        L6d:
            com.adapty.internal.crossplatform.ui.OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1 r0 = new com.adapty.internal.crossplatform.ui.OnboardingUiManager$setupOnboardingView$$inlined$doOnAttach$1
            r6 = r8
            r3 = r7
            r1 = r8
            r2 = r10
            r4 = r11
            r5 = r12
            r0.<init>()
            r1.addOnAttachStateChangeListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.p005ui.OnboardingUiManager.setupOnboardingView(com.adapty.ui.onboardings.AdaptyOnboardingView, uo2, java.lang.Object, java.lang.String, He0):void");
    }
}
