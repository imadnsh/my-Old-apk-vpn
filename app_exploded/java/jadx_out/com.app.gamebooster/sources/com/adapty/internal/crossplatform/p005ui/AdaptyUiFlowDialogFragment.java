package com.adapty.internal.crossplatform.p005ui;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i;
import androidx.fragment.app.FragmentActivity;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.adapty.internal.crossplatform.C2079R;
import com.adapty.internal.crossplatform.RetryLazyVal;
import com.adapty.internal.crossplatform.RetryLazyValKt;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.p007ui.AdaptyCustomAssets;
import com.adapty.p007ui.AdaptyFlowView;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.listeners.AdaptyUiObserverModeHandler;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.DialogC7659mB;
import p000.OM0;

@Metadata(m32049d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0003R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010%\u001a\u0004\u0018\u00010 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006'"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;", "Landroidx/fragment/app/i;", "<init>", "()V", "LTi2;", "closeView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", AdaptyUiEventListener.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE, "onDestroy", "Lcom/adapty/ui/AdaptyFlowView;", "flowView$delegate", "Lkotlin/Lazy;", "getFlowView", "()Lcom/adapty/ui/AdaptyFlowView;", "flowView", "Lcom/adapty/internal/crossplatform/ui/FlowUiManager;", "flowUiManager$delegate", "Lcom/adapty/internal/crossplatform/RetryLazyVal;", "getFlowUiManager", "()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;", "flowUiManager", "Companion", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyUiFlowDialogFragment extends DialogInterfaceOnCancelListenerC1816i {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String VIEW_ID = "VIEW_ID";

    /* renamed from: flowUiManager$delegate, reason: from kotlin metadata */
    private final RetryLazyVal flowUiManager;

    /* renamed from: flowView$delegate, reason: from kotlin metadata */
    private final Lazy flowView = AbstractC13019s81.m34079V(OM0.f10863c, new AdaptyUiFlowDialogFragment$flowView$2(this));

    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment$Companion;", "", "()V", "VIEW_ID", "", "newInstance", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowDialogFragment;", "viewId", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AdaptyUiFlowDialogFragment newInstance(String viewId) {
            AbstractC10379bz0.m10865q(viewId, "viewId");
            AdaptyUiFlowDialogFragment adaptyUiFlowDialogFragment = new AdaptyUiFlowDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("VIEW_ID", viewId);
            adaptyUiFlowDialogFragment.setArguments(bundle);
            return adaptyUiFlowDialogFragment;
        }

        private Companion() {
        }
    }

    public AdaptyUiFlowDialogFragment() {
        Dependencies dependencies = Dependencies.INSTANCE;
        this.flowUiManager = RetryLazyValKt.retryLazy(new C2082x6807a4fe(null));
    }

    private final void closeView() {
        FlowUiManager flowUiManager = getFlowUiManager();
        if (flowUiManager != null) {
            flowUiManager.clearCurrentView();
        }
        dismiss();
    }

    private final FlowUiManager getFlowUiManager() {
        return (FlowUiManager) this.flowUiManager.getValue();
    }

    private final AdaptyFlowView getFlowView() {
        return (AdaptyFlowView) this.flowView.getValue();
    }

    public final void close() {
        closeView();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i, androidx.fragment.app.AbstractComponentCallbacksC1822o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(2, C2079R.style.AdaptyVisualPaywallTheme);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Context requireContext = requireContext();
        AbstractC10379bz0.m10864p(requireContext, "requireContext()");
        return new DialogC7659mB(requireContext, getTheme());
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        AbstractC10379bz0.m10865q(inflater, "inflater");
        return getFlowView();
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public void onDestroy() {
        FlowUiManager flowUiManager;
        FragmentActivity activity = getActivity();
        if ((activity == null || !activity.isChangingConfigurations()) && (flowUiManager = getFlowUiManager()) != null) {
            flowUiManager.setShown(false);
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i, androidx.fragment.app.AbstractComponentCallbacksC1822o
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setWindowAnimations(C2079R.style.AdaptyUiScreenTransition);
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        FlowUiData data;
        AdaptyUiEventListener newFlowEventListener$default;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("VIEW_ID")) == null) {
            dismissAllowingStateLoss();
            return;
        }
        AdaptyFlowView flowView = getFlowView();
        FlowUiManager flowUiManager = getFlowUiManager();
        if (flowUiManager == null || (data = flowUiManager.getData(string)) == null) {
            FlowUiManager flowUiManager2 = getFlowUiManager();
            if (flowUiManager2 != null) {
                flowUiManager2.removeData(string);
            }
            dismissAllowingStateLoss();
            return;
        }
        FlowUiManager flowUiManager3 = getFlowUiManager();
        if (flowUiManager3 != null) {
            flowUiManager3.setCurrentView(flowView);
        }
        FlowUiManager flowUiManager4 = getFlowUiManager();
        if (flowUiManager4 == null || (newFlowEventListener$default = FlowUiManager.newFlowEventListener$default(flowUiManager4, data, null, 2, null)) == null) {
            dismissAllowingStateLoss();
            return;
        }
        AdaptyUI.FlowConfiguration config = data.getConfig();
        AdaptyUiObserverModeHandler adaptyUiObserverModeHandler = null;
        List<AdaptyPaywallProduct> component2 = data.component2();
        Map<String, String> component3 = data.component3();
        Map<String, String> component4 = data.component4();
        AdaptyCustomAssets customAssets = data.getCustomAssets();
        boolean enableSafeAreaPaddings = data.getEnableSafeAreaPaddings();
        FlowUiManager flowUiManager5 = getFlowUiManager();
        if (flowUiManager5 != null) {
            adaptyUiObserverModeHandler = flowUiManager5.observerModeHandlerOrNull(data, newFlowEventListener$default);
        }
        ExtKt.show(flowView, config, component2, newFlowEventListener$default, customAssets, component3, component4, enableSafeAreaPaddings, adaptyUiObserverModeHandler);
    }
}
