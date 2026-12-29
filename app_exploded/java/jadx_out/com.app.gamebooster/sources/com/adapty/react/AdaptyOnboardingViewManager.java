package com.adapty.react;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.view.View;
import com.adapty.internal.crossplatform.RetryLazyVal;
import com.adapty.internal.crossplatform.RetryLazyValKt;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.adapty.internal.crossplatform.p005ui.Dependencies;
import com.adapty.internal.crossplatform.p005ui.OnboardingUiManager;
import com.adapty.p007ui.onboardings.AdaptyOnboardingView;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.uimanager.SimpleViewManager;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C1595Y5;
import p000.InterfaceC13449uo2;
import p000.InterfaceC13680wB1;
import p000.RunnableC7579l;
import p000.S92;
import p000.Ti2;

@Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\bJ!\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0016\u0010\u0014R\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m32050d2 = {"Lcom/adapty/react/AdaptyOnboardingViewManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Lcom/adapty/ui/onboardings/AdaptyOnboardingView;", "<init>", "()V", AdaptyUiEventListener.VIEW, "LTi2;", "scheduleSetup", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;)V", "setupView", "", "getName", "()Ljava/lang/String;", "LS92;", "reactContext", "createViewInstance", "(LS92;)Lcom/adapty/ui/onboardings/AdaptyOnboardingView;", "onDropViewInstance", "id", "setViewId", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingView;Ljava/lang/String;)V", "json", "setOnboardingJson", "Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;", "onboardingUiManager$delegate", "Lcom/adapty/internal/crossplatform/RetryLazyVal;", "getOnboardingUiManager", "()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;", "onboardingUiManager", "Companion", "react-native-adapty_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyOnboardingViewManager extends SimpleViewManager<AdaptyOnboardingView> {
    private static final int TAG_KEY_ONBOARDING_JSON = 181448961;
    private static final int TAG_KEY_SETUP_SCHEDULED = 181448962;
    private static final int TAG_KEY_VIEW_ID = 181448960;

    /* renamed from: onboardingUiManager$delegate, reason: from kotlin metadata */
    private final RetryLazyVal onboardingUiManager;

    public AdaptyOnboardingViewManager() {
        Dependencies dependencies = Dependencies.INSTANCE;
        this.onboardingUiManager = RetryLazyValKt.retryLazy(new C2200xc7d5d7a3(null));
    }

    private final OnboardingUiManager getOnboardingUiManager() {
        return (OnboardingUiManager) this.onboardingUiManager.getValue();
    }

    private final void scheduleSetup(AdaptyOnboardingView view) {
        Object tag = view.getTag(TAG_KEY_SETUP_SCHEDULED);
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        Boolean bool2 = Boolean.TRUE;
        if (AbstractC10379bz0.m10859k(bool, bool2)) {
            return;
        }
        view.setTag(TAG_KEY_SETUP_SCHEDULED, bool2);
        view.post(new RunnableC7579l(4, view, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleSetup$lambda$1(AdaptyOnboardingView adaptyOnboardingView, AdaptyOnboardingViewManager adaptyOnboardingViewManager) {
        adaptyOnboardingView.setTag(TAG_KEY_SETUP_SCHEDULED, Boolean.FALSE);
        adaptyOnboardingViewManager.setupView(adaptyOnboardingView);
    }

    private final void setupView(AdaptyOnboardingView view) {
        OnboardingUiManager onboardingUiManager;
        Object tag = view.getTag(TAG_KEY_ONBOARDING_JSON);
        String str = tag instanceof String ? (String) tag : null;
        if (str == null) {
            return;
        }
        Object tag2 = view.getTag(TAG_KEY_VIEW_ID);
        String str2 = tag2 instanceof String ? (String) tag2 : null;
        if (str2 == null) {
            return;
        }
        Context context = view.getContext();
        S92 s92 = context instanceof S92 ? (S92) context : null;
        if (s92 == null) {
            return;
        }
        ComponentCallbacks2 currentActivity = s92.f13719a.getCurrentActivity();
        InterfaceC13449uo2 interfaceC13449uo2 = currentActivity instanceof InterfaceC13449uo2 ? (InterfaceC13449uo2) currentActivity : null;
        if (interfaceC13449uo2 == null || (onboardingUiManager = getOnboardingUiManager()) == null) {
            return;
        }
        onboardingUiManager.setupOnboardingView(view, interfaceC13449uo2, str, str2, new C1595Y5(str2, s92, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 setupView$lambda$2(String str, S92 s92, String str2, String str3, String str4) {
        AbstractC10379bz0.m10865q(str2, "eventViewId");
        AbstractC10379bz0.m10865q(str3, "eventId");
        AbstractC10379bz0.m10865q(str4, "eventData");
        boolean equals = str2.equals(str);
        Ti2 ti2 = Ti2.f14964a;
        if (!equals) {
            return ti2;
        }
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) s92.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str3, str4);
        return ti2;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "AdaptyOnboardingView";
    }

    @InterfaceC13680wB1(name = "onboardingJson")
    public final void setOnboardingJson(AdaptyOnboardingView view, String json) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (json == null || json.length() == 0) {
            return;
        }
        view.setTag(TAG_KEY_ONBOARDING_JSON, json);
        scheduleSetup(view);
    }

    @InterfaceC13680wB1(name = "viewId")
    public final void setViewId(AdaptyOnboardingView view, String id) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTag(TAG_KEY_VIEW_ID, id);
        scheduleSetup(view);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public AdaptyOnboardingView createViewInstance2(S92 reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        AdaptyOnboardingView adaptyOnboardingView = new AdaptyOnboardingView(reactContext, null, 0, 6, null);
        adaptyOnboardingView.setId(View.generateViewId());
        return adaptyOnboardingView;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(AdaptyOnboardingView view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        OnboardingUiManager onboardingUiManager = getOnboardingUiManager();
        if (onboardingUiManager != null) {
            onboardingUiManager.clearOnboardingView(view);
        }
        super.onDropViewInstance((AdaptyOnboardingViewManager) view);
    }
}
