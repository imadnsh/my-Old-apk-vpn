package com.adapty.internal.crossplatform.p005ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.fragment.app.AbstractComponentCallbacksC1822o;
import androidx.fragment.app.FragmentActivity;
import com.adapty.Adapty;
import com.adapty.errors.AdaptyError;
import com.adapty.internal.crossplatform.ActivityProvider;
import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.internal.crossplatform.C2079R;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiBridgeError;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiDialog;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.models.AdaptyFlow;
import com.adapty.models.AdaptyOnboarding;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyWebPresentation;
import com.adapty.p007ui.AdaptyFlowView;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.onboardings.AdaptyOnboardingConfiguration;
import com.adapty.p007ui.onboardings.AdaptyOnboardingView;
import com.adapty.utils.AdaptyResult;
import com.adapty.utils.TimeInterval;
import com.google.android.gms.ads.RequestConfiguration;
import com.safedk.android.utils.Logger;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.C0281EH;
import p000.RunnableC0218DH;
import p000.RunnableC0346FH;
import p000.RunnableC1397V5;
import p000.RunnableC7579l;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0001\\B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0004\b\u0011\u0010\u0012J1\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0004\b\u0013\u0010\u0012J'\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u001c\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001aJ3\u0010!\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000e\u001a\u00020 2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0004\b!\u0010\"J1\u0010'\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020%0\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020&0\f¢\u0006\u0004\b'\u0010(J1\u0010+\u001a\u00020\r2\u0006\u0010$\u001a\u00020)2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020*0\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020&0\f¢\u0006\u0004\b+\u0010,J1\u0010-\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0004\b-\u0010\u0012J1\u0010.\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f¢\u0006\u0004\b.\u0010\u0012J?\u00104\u001a\u00020\r2\u0006\u00100\u001a\u00020/2\u0006\u0010$\u001a\u00020#2\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u000202\u0018\u0001012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020%0\fH\u0002¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\r2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\r2\u0006\u0010:\u001a\u00020\nH\u0002¢\u0006\u0004\b;\u0010\u001aJ-\u0010>\u001a\u00020\r2\u0006\u0010=\u001a\u00020<2\u0006\u0010$\u001a\u00020)2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020*0\fH\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\r2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\r2\u0006\u0010:\u001a\u00020\nH\u0002¢\u0006\u0004\bD\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010ER\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010FR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010GR\"\u0010I\u001a\u00020H8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NRF\u0010R\u001a\u0010\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\r\u0018\u00010O2\u0014\u0010Q\u001a\u0010\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\r\u0018\u00010O8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR$\u0010X\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[¨\u0006]"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper;", "", "Lcom/adapty/internal/crossplatform/ui/FlowUiManager;", "flowUiManager", "Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;", "onboardingUiManager", "", "isPresentationEmbedded", "<init>", "(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;Z)V", "", "id", "Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;", "LTi2;", "onSuccess", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiBridgeError;", "onError", "handlePresentView", "(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V", "handleDismissView", "eventId", "granted", "detail", "answerPermission", "(Ljava/lang/String;ZLjava/lang/String;)V", "observerPurchaseDidStart", "(Ljava/lang/String;)V", "observerPurchaseDidFinish", "observerRestoreDidStart", "observerRestoreDidFinish", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;", "config", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;", "handleShowDialog", "(Ljava/lang/String;Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V", "Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;", "args", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;", "Lcom/adapty/errors/AdaptyError;", "handleCreateFlowView", "(Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V", "Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingView;", "handleCreateOnboardingView", "(Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V", "handlePresentOnboardingView", "handleDismissOnboardingView", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;", "viewConfig", "", "Lcom/adapty/models/AdaptyPaywallProduct;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "handleCreateViewResult", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V", "Lcom/adapty/internal/crossplatform/ui/FlowUiData;", "flowUiData", "cacheFlowUiData", "(Lcom/adapty/internal/crossplatform/ui/FlowUiData;)V", "viewId", "clearFlowUiDataCache", "Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;", "onboardingConfig", "handleCreateOnboardingViewResult", "(Lcom/adapty/ui/onboardings/AdaptyOnboardingConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateOnboardingViewArgs;Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;)V", "Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;", "onboardingUiData", "cacheOnboardingUiData", "(Lcom/adapty/internal/crossplatform/ui/OnboardingUiData;)V", "clearOnboardingUiDataCache", "Lcom/adapty/internal/crossplatform/ui/FlowUiManager;", "Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;", "Z", "Lcom/adapty/internal/crossplatform/ActivityProvider;", "activity", "Lcom/adapty/internal/crossplatform/ActivityProvider;", "getActivity", "()Lcom/adapty/internal/crossplatform/ActivityProvider;", "setActivity", "(Lcom/adapty/internal/crossplatform/ActivityProvider;)V", "Lkotlin/Function1;", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;", "value", "uiEventsObserver", "Lkotlin/jvm/functions/Function1;", "getUiEventsObserver", "()Lkotlin/jvm/functions/Function1;", "setUiEventsObserver", "(Lkotlin/jvm/functions/Function1;)V", "isObserverMode", "()Z", "setObserverMode", "(Z)V", "Callback", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class CrossplatformUiHelper {
    private ActivityProvider activity;
    private final FlowUiManager flowUiManager;
    private final boolean isPresentationEmbedded;
    private final OnboardingUiManager onboardingUiManager;
    private Function1 uiEventsObserver;

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H¦\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/CrossplatformUiHelper$Callback;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "result", "LTi2;", "invoke", "(Ljava/lang/Object;)V", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public interface Callback<T> {
        void invoke(T result);
    }

    public CrossplatformUiHelper(FlowUiManager flowUiManager, OnboardingUiManager onboardingUiManager, boolean z) {
        AbstractC10379bz0.m10865q(flowUiManager, "flowUiManager");
        AbstractC10379bz0.m10865q(onboardingUiManager, "onboardingUiManager");
        this.flowUiManager = flowUiManager;
        this.onboardingUiManager = onboardingUiManager;
        this.isPresentationEmbedded = z;
        this.activity = ActivityProvider.INSTANCE.getEmpty();
    }

    private final void cacheFlowUiData(FlowUiData flowUiData) {
        this.flowUiManager.putData(flowUiData.getView().getId(), flowUiData);
    }

    private final void cacheOnboardingUiData(OnboardingUiData onboardingUiData) {
        this.onboardingUiManager.putData(onboardingUiData.getView().getId(), onboardingUiData);
    }

    private final void clearFlowUiDataCache(String viewId) {
        this.flowUiManager.removeData(viewId);
    }

    private final void clearOnboardingUiDataCache(String viewId) {
        this.onboardingUiManager.removeData(viewId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCreateFlowView$lambda$15(CreateFlowViewArgs createFlowViewArgs, CrossplatformUiHelper crossplatformUiHelper, Callback callback, Callback callback2, AdaptyResult adaptyResult) {
        AbstractC10379bz0.m10865q(createFlowViewArgs, "$args");
        AbstractC10379bz0.m10865q(crossplatformUiHelper, "this$0");
        AbstractC10379bz0.m10865q(callback, "$onSuccess");
        AbstractC10379bz0.m10865q(callback2, "$onError");
        AbstractC10379bz0.m10865q(adaptyResult, "viewConfigResult");
        if (!(adaptyResult instanceof AdaptyResult.Success)) {
            if (adaptyResult instanceof AdaptyResult.Error) {
                callback2.invoke(((AdaptyResult.Error) adaptyResult).getError());
            }
        } else {
            AdaptyUI.FlowConfiguration flowConfiguration = (AdaptyUI.FlowConfiguration) ((AdaptyResult.Success) adaptyResult).getValue();
            if (createFlowViewArgs.getPreloadProducts()) {
                Adapty.getPaywallProducts(createFlowViewArgs.getFlow(), new C0281EH(crossplatformUiHelper, flowConfiguration, createFlowViewArgs, callback));
            } else {
                crossplatformUiHelper.handleCreateViewResult(flowConfiguration, createFlowViewArgs, null, callback);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCreateFlowView$lambda$15$lambda$14(CrossplatformUiHelper crossplatformUiHelper, AdaptyUI.FlowConfiguration flowConfiguration, CreateFlowViewArgs createFlowViewArgs, Callback callback, AdaptyResult adaptyResult) {
        AbstractC10379bz0.m10865q(crossplatformUiHelper, "this$0");
        AbstractC10379bz0.m10865q(flowConfiguration, "$viewConfig");
        AbstractC10379bz0.m10865q(createFlowViewArgs, "$args");
        AbstractC10379bz0.m10865q(callback, "$onSuccess");
        AbstractC10379bz0.m10865q(adaptyResult, "productsResult");
        if (adaptyResult instanceof AdaptyResult.Success) {
            crossplatformUiHelper.handleCreateViewResult(flowConfiguration, createFlowViewArgs, (List) ((AdaptyResult.Success) adaptyResult).getValue(), callback);
        } else if (adaptyResult instanceof AdaptyResult.Error) {
            crossplatformUiHelper.handleCreateViewResult(flowConfiguration, createFlowViewArgs, null, callback);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void handleCreateOnboardingViewResult(AdaptyOnboardingConfiguration onboardingConfig, CreateOnboardingViewArgs args, Callback<AdaptyUiOnboardingView> onSuccess) {
        AdaptyUiOnboardingView adaptyUiOnboardingView = new AdaptyUiOnboardingView(args.getOnboarding(), null, 2, 0 == true ? 1 : 0);
        cacheOnboardingUiData(new OnboardingUiData(onboardingConfig, adaptyUiOnboardingView));
        onSuccess.invoke(adaptyUiOnboardingView);
    }

    private final void handleCreateViewResult(AdaptyUI.FlowConfiguration viewConfig, CreateFlowViewArgs args, List<AdaptyPaywallProduct> products, Callback<AdaptyUiFlowView> onSuccess) {
        AdaptyUiFlowView adaptyUiFlowView = new AdaptyUiFlowView(args.getFlow(), null, viewConfig.getLocalizationId(), 2, null);
        cacheFlowUiData(new FlowUiData(viewConfig, products, args, adaptyUiFlowView));
        onSuccess.invoke(adaptyUiFlowView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void handleCreateViewResult$default(CrossplatformUiHelper crossplatformUiHelper, AdaptyUI.FlowConfiguration flowConfiguration, CreateFlowViewArgs createFlowViewArgs, List list, Callback callback, int i, Object obj) {
        if ((i & 4) != 0) {
            list = null;
        }
        crossplatformUiHelper.handleCreateViewResult(flowConfiguration, createFlowViewArgs, list, callback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleDismissOnboardingView$lambda$22$lambda$21(FragmentActivity fragmentActivity, String str, CrossplatformUiHelper crossplatformUiHelper) {
        AbstractC10379bz0.m10865q(fragmentActivity, "$activity");
        AbstractC10379bz0.m10865q(str, "$id");
        AbstractC10379bz0.m10865q(crossplatformUiHelper, "this$0");
        AbstractComponentCallbacksC1822o m9848E = fragmentActivity.getSupportFragmentManager().m9848E(str);
        AdaptyUiOnboardingDialogFragment adaptyUiOnboardingDialogFragment = m9848E instanceof AdaptyUiOnboardingDialogFragment ? (AdaptyUiOnboardingDialogFragment) m9848E : null;
        if (adaptyUiOnboardingDialogFragment != null) {
            adaptyUiOnboardingDialogFragment.close();
        }
        crossplatformUiHelper.onboardingUiManager.setShown(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleDismissOnboardingView$lambda$25$lambda$24(AdaptyUiOnboardingActivity adaptyUiOnboardingActivity, CrossplatformUiHelper crossplatformUiHelper) {
        AbstractC10379bz0.m10865q(adaptyUiOnboardingActivity, "$activity");
        AbstractC10379bz0.m10865q(crossplatformUiHelper, "this$0");
        adaptyUiOnboardingActivity.close();
        crossplatformUiHelper.onboardingUiManager.setShown(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleDismissView$lambda$6$lambda$5(FragmentActivity fragmentActivity, String str, CrossplatformUiHelper crossplatformUiHelper) {
        AbstractC10379bz0.m10865q(fragmentActivity, "$activity");
        AbstractC10379bz0.m10865q(str, "$id");
        AbstractC10379bz0.m10865q(crossplatformUiHelper, "this$0");
        AbstractComponentCallbacksC1822o m9848E = fragmentActivity.getSupportFragmentManager().m9848E(str);
        AdaptyUiFlowDialogFragment adaptyUiFlowDialogFragment = m9848E instanceof AdaptyUiFlowDialogFragment ? (AdaptyUiFlowDialogFragment) m9848E : null;
        if (adaptyUiFlowDialogFragment != null) {
            adaptyUiFlowDialogFragment.close();
        }
        crossplatformUiHelper.flowUiManager.setShown(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleDismissView$lambda$9$lambda$8(AdaptyUiActivity adaptyUiActivity, CrossplatformUiHelper crossplatformUiHelper) {
        AbstractC10379bz0.m10865q(adaptyUiActivity, "$activity");
        AbstractC10379bz0.m10865q(crossplatformUiHelper, "this$0");
        adaptyUiActivity.close();
        crossplatformUiHelper.flowUiManager.setShown(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handlePresentOnboardingView$lambda$19$lambda$18(CrossplatformUiHelper crossplatformUiHelper, Activity activity, String str, Callback callback, Callback callback2) {
        AbstractC10379bz0.m10865q(crossplatformUiHelper, "this$0");
        AbstractC10379bz0.m10865q(activity, "$activity");
        AbstractC10379bz0.m10865q(str, "$id");
        AbstractC10379bz0.m10865q(callback, "$onSuccess");
        AbstractC10379bz0.m10865q(callback2, "$onError");
        boolean z = crossplatformUiHelper.isPresentationEmbedded;
        Ti2 ti2 = Ti2.f14964a;
        if (!z) {
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, new Intent(activity, (Class<?>) AdaptyUiOnboardingActivity.class).putExtra("VIEW_ID", str));
            if (Build.VERSION.SDK_INT >= 34) {
                activity.overrideActivityTransition(0, C2079R.anim.adapty_ui_slide_up, C2079R.anim.adapty_ui_no_anim);
            } else {
                activity.overridePendingTransition(C2079R.anim.adapty_ui_slide_up, C2079R.anim.adapty_ui_no_anim);
            }
            callback.invoke(ti2);
            return;
        }
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity != null) {
            AdaptyUiOnboardingDialogFragment.INSTANCE.newInstance(str).show(fragmentActivity.getSupportFragmentManager(), str);
            callback.invoke(ti2);
        } else {
            ti2 = null;
        }
        if (ti2 == null) {
            callback2.invoke(new AdaptyUiBridgeError.ViewPresentationError(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handlePresentView$lambda$3$lambda$2(CrossplatformUiHelper crossplatformUiHelper, Activity activity, String str, Callback callback, Callback callback2) {
        AbstractC10379bz0.m10865q(crossplatformUiHelper, "this$0");
        AbstractC10379bz0.m10865q(activity, "$activity");
        AbstractC10379bz0.m10865q(str, "$id");
        AbstractC10379bz0.m10865q(callback, "$onSuccess");
        AbstractC10379bz0.m10865q(callback2, "$onError");
        boolean z = crossplatformUiHelper.isPresentationEmbedded;
        Ti2 ti2 = Ti2.f14964a;
        if (!z) {
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, new Intent(activity, (Class<?>) AdaptyUiActivity.class).putExtra("VIEW_ID", str));
            if (Build.VERSION.SDK_INT >= 34) {
                activity.overrideActivityTransition(0, C2079R.anim.adapty_ui_slide_up, C2079R.anim.adapty_ui_no_anim);
            } else {
                activity.overridePendingTransition(C2079R.anim.adapty_ui_slide_up, C2079R.anim.adapty_ui_no_anim);
            }
            callback.invoke(ti2);
            return;
        }
        FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity != null) {
            AdaptyUiFlowDialogFragment.INSTANCE.newInstance(str).show(fragmentActivity.getSupportFragmentManager(), str);
            callback.invoke(ti2);
        } else {
            ti2 = null;
        }
        if (ti2 == null) {
            callback2.invoke(new AdaptyUiBridgeError.ViewPresentationError(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleShowDialog$lambda$12$lambda$11(CrossplatformUiHelper crossplatformUiHelper, AdaptyUiDialog.Listener listener, AdaptyUiDialogConfig adaptyUiDialogConfig, FragmentActivity fragmentActivity) {
        AbstractC10379bz0.m10865q(crossplatformUiHelper, "this$0");
        AbstractC10379bz0.m10865q(listener, "$onSuccess");
        AbstractC10379bz0.m10865q(adaptyUiDialogConfig, "$config");
        AbstractC10379bz0.m10865q(fragmentActivity, "$activity");
        crossplatformUiHelper.flowUiManager.setOnDialogActionListener(listener);
        AdaptyUiDialog.INSTANCE.newInstance(adaptyUiDialogConfig).show(fragmentActivity.getSupportFragmentManager(), AdaptyUiDialog.TAG);
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.m26786d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public final void answerPermission(String eventId, boolean granted, String detail) {
        AbstractC10379bz0.m10865q(eventId, "eventId");
        this.flowUiManager.resolvePermission(eventId, granted, detail);
    }

    public final ActivityProvider getActivity() {
        return this.activity;
    }

    public final Function1 getUiEventsObserver() {
        return this.uiEventsObserver;
    }

    public final void handleCreateFlowView(CreateFlowViewArgs args, Callback<AdaptyUiFlowView> onSuccess, Callback<AdaptyError> onError) {
        AbstractC10379bz0.m10865q(args, "args");
        AbstractC10379bz0.m10865q(onSuccess, "onSuccess");
        AbstractC10379bz0.m10865q(onError, "onError");
        AdaptyFlow flow = args.getFlow();
        String locale = args.getLocale();
        TimeInterval loadTimeout = args.getLoadTimeout();
        if (loadTimeout == null) {
            loadTimeout = UtilsKt.getDEFAULT_PLACEMENT_TIMEOUT();
        }
        AdaptyUI.getFlowConfiguration(flow, locale, loadTimeout, new C0281EH(args, this, onSuccess, onError, 0));
    }

    public final void handleCreateOnboardingView(CreateOnboardingViewArgs args, Callback<AdaptyUiOnboardingView> onSuccess, Callback<AdaptyError> onError) {
        AbstractC10379bz0.m10865q(args, "args");
        AbstractC10379bz0.m10865q(onSuccess, "onSuccess");
        AbstractC10379bz0.m10865q(onError, "onError");
        AdaptyOnboarding onboarding = args.getOnboarding();
        AdaptyWebPresentation externalUrlsPresentation = args.getExternalUrlsPresentation();
        if (externalUrlsPresentation == null) {
            externalUrlsPresentation = AdaptyWebPresentation.InAppBrowser;
        }
        handleCreateOnboardingViewResult(AdaptyUI.getOnboardingConfiguration(onboarding, externalUrlsPresentation), args, onSuccess);
    }

    public final void handleDismissOnboardingView(String id, Callback<Ti2> onSuccess, Callback<AdaptyUiBridgeError> onError) {
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(onSuccess, "onSuccess");
        AbstractC10379bz0.m10865q(onError, "onError");
        clearOnboardingUiDataCache(id);
        boolean z = this.isPresentationEmbedded;
        Ti2 ti2 = Ti2.f14964a;
        Ti2 ti22 = null;
        if (z) {
            Activity invoke = this.activity.invoke();
            FragmentActivity fragmentActivity = invoke instanceof FragmentActivity ? (FragmentActivity) invoke : null;
            if (fragmentActivity != null) {
                fragmentActivity.runOnUiThread(new RunnableC0346FH(fragmentActivity, id, this, 1));
                ti22 = ti2;
            }
            if (ti22 == null) {
                onError.invoke(new AdaptyUiBridgeError.ViewNotFound(id));
                return;
            }
        } else {
            AdaptyOnboardingView currentView = this.onboardingUiManager.getCurrentView();
            Context context = currentView != null ? currentView.getContext() : null;
            AdaptyUiOnboardingActivity adaptyUiOnboardingActivity = context instanceof AdaptyUiOnboardingActivity ? (AdaptyUiOnboardingActivity) context : null;
            if (adaptyUiOnboardingActivity != null) {
                adaptyUiOnboardingActivity.runOnUiThread(new RunnableC7579l(27, adaptyUiOnboardingActivity, this));
                ti22 = ti2;
            }
            if (ti22 == null) {
                onError.invoke(new AdaptyUiBridgeError.ViewNotFound(id));
                return;
            }
        }
        onSuccess.invoke(ti2);
    }

    public final void handleDismissView(String id, Callback<Ti2> onSuccess, Callback<AdaptyUiBridgeError> onError) {
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(onSuccess, "onSuccess");
        AbstractC10379bz0.m10865q(onError, "onError");
        this.flowUiManager.addPendingDismissCallback(id, onSuccess);
        clearFlowUiDataCache(id);
        boolean z = this.isPresentationEmbedded;
        Ti2 ti2 = Ti2.f14964a;
        if (z) {
            Activity invoke = this.activity.invoke();
            FragmentActivity fragmentActivity = invoke instanceof FragmentActivity ? (FragmentActivity) invoke : null;
            if (fragmentActivity != null) {
                fragmentActivity.runOnUiThread(new RunnableC0346FH(fragmentActivity, id, this, 0));
            } else {
                ti2 = null;
            }
            if (ti2 == null) {
                this.flowUiManager.removePendingDismissCallback(id, onSuccess);
                onError.invoke(new AdaptyUiBridgeError.ViewNotFound(id));
                return;
            }
            return;
        }
        AdaptyFlowView currentView = this.flowUiManager.getCurrentView();
        Context context = currentView != null ? currentView.getContext() : null;
        AdaptyUiActivity adaptyUiActivity = context instanceof AdaptyUiActivity ? (AdaptyUiActivity) context : null;
        if (adaptyUiActivity != null) {
            adaptyUiActivity.runOnUiThread(new RunnableC7579l(26, adaptyUiActivity, this));
        } else {
            ti2 = null;
        }
        if (ti2 == null) {
            this.flowUiManager.removePendingDismissCallback(id, onSuccess);
            onError.invoke(new AdaptyUiBridgeError.ViewNotFound(id));
        }
    }

    public final void handlePresentOnboardingView(String id, Callback<Ti2> onSuccess, Callback<AdaptyUiBridgeError> onError) {
        String str;
        Callback<AdaptyUiBridgeError> callback;
        Ti2 ti2;
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(onSuccess, "onSuccess");
        AbstractC10379bz0.m10865q(onError, "onError");
        if (!this.onboardingUiManager.hasData(id)) {
            onError.invoke(new AdaptyUiBridgeError.ViewNotFound(id));
            return;
        }
        if (this.onboardingUiManager.getIsShown()) {
            onError.invoke(new AdaptyUiBridgeError.ViewAlreadyPresented(id));
            return;
        }
        Activity invoke = this.activity.invoke();
        if (invoke != null) {
            this.onboardingUiManager.setShown(true);
            str = id;
            callback = onError;
            invoke.runOnUiThread(new RunnableC0218DH(this, invoke, str, onSuccess, callback, 1));
            ti2 = Ti2.f14964a;
        } else {
            str = id;
            callback = onError;
            ti2 = null;
        }
        if (ti2 == null) {
            callback.invoke(new AdaptyUiBridgeError.ViewPresentationError(str));
        }
    }

    public final void handlePresentView(String id, Callback<Ti2> onSuccess, Callback<AdaptyUiBridgeError> onError) {
        String str;
        Callback<AdaptyUiBridgeError> callback;
        Ti2 ti2;
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(onSuccess, "onSuccess");
        AbstractC10379bz0.m10865q(onError, "onError");
        if (!this.flowUiManager.hasData(id)) {
            onError.invoke(new AdaptyUiBridgeError.ViewNotFound(id));
            return;
        }
        if (this.flowUiManager.getIsShown()) {
            onError.invoke(new AdaptyUiBridgeError.ViewAlreadyPresented(id));
            return;
        }
        Activity invoke = this.activity.invoke();
        if (invoke != null) {
            this.flowUiManager.setShown(true);
            str = id;
            callback = onError;
            invoke.runOnUiThread(new RunnableC0218DH(this, invoke, str, onSuccess, callback, 0));
            ti2 = Ti2.f14964a;
        } else {
            str = id;
            callback = onError;
            ti2 = null;
        }
        if (ti2 == null) {
            callback.invoke(new AdaptyUiBridgeError.ViewPresentationError(str));
        }
    }

    public final void handleShowDialog(String id, AdaptyUiDialogConfig config, AdaptyUiDialog.Listener onSuccess, Callback<AdaptyUiBridgeError> onError) {
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(config, "config");
        AbstractC10379bz0.m10865q(onSuccess, "onSuccess");
        AbstractC10379bz0.m10865q(onError, "onError");
        AdaptyFlowView currentView = this.flowUiManager.getCurrentView();
        Ti2 ti2 = null;
        Context context = currentView != null ? currentView.getContext() : null;
        FragmentActivity fragmentActivity = context instanceof FragmentActivity ? (FragmentActivity) context : null;
        if (fragmentActivity != null) {
            fragmentActivity.runOnUiThread(new RunnableC1397V5((Object) this, (Object) onSuccess, (Object) config, (Object) fragmentActivity, 2));
            ti2 = Ti2.f14964a;
        }
        if (ti2 == null) {
            onError.invoke(new AdaptyUiBridgeError.ViewNotFound(id));
        }
    }

    public final boolean isObserverMode() {
        return this.flowUiManager.getIsObserverMode();
    }

    public final void observerPurchaseDidFinish(String eventId) {
        AbstractC10379bz0.m10865q(eventId, "eventId");
        this.flowUiManager.resolveObserverPurchaseFinish(eventId);
    }

    public final void observerPurchaseDidStart(String eventId) {
        AbstractC10379bz0.m10865q(eventId, "eventId");
        this.flowUiManager.resolveObserverPurchaseStart(eventId);
    }

    public final void observerRestoreDidFinish(String eventId) {
        AbstractC10379bz0.m10865q(eventId, "eventId");
        this.flowUiManager.resolveObserverRestoreFinish(eventId);
    }

    public final void observerRestoreDidStart(String eventId) {
        AbstractC10379bz0.m10865q(eventId, "eventId");
        this.flowUiManager.resolveObserverRestoreStart(eventId);
    }

    public final void setActivity(ActivityProvider activityProvider) {
        AbstractC10379bz0.m10865q(activityProvider, "<set-?>");
        this.activity = activityProvider;
    }

    public final void setObserverMode(boolean z) {
        this.flowUiManager.setObserverMode(z);
    }

    public final void setUiEventsObserver(Function1 function1) {
        this.uiEventsObserver = function1;
        this.flowUiManager.setUiEventsObserver(function1);
        this.onboardingUiManager.setUiEventsObserver(this.uiEventsObserver);
    }
}
