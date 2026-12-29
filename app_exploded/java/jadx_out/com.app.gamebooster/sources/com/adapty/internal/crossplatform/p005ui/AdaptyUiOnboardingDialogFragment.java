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
import com.adapty.p007ui.onboardings.AdaptyOnboardingView;
import com.adapty.p007ui.onboardings.listeners.AdaptyOnboardingEventListener;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC9309Md1;
import p000.DialogC7659mB;
import p000.OM0;

@Metadata(m32049d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003R\u001b\u0010 \u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010&\u001a\u0004\u0018\u00010!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006("}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;", "Landroidx/fragment/app/i;", "<init>", "()V", "LTi2;", "handleBackPress", "closeView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", AdaptyUiEventListener.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE, "onDestroy", "Lcom/adapty/ui/onboardings/AdaptyOnboardingView;", "onboardingView$delegate", "Lkotlin/Lazy;", "getOnboardingView", "()Lcom/adapty/ui/onboardings/AdaptyOnboardingView;", "onboardingView", "Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;", "onboardingUiManager$delegate", "Lcom/adapty/internal/crossplatform/RetryLazyVal;", "getOnboardingUiManager", "()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;", "onboardingUiManager", "Companion", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyUiOnboardingDialogFragment extends DialogInterfaceOnCancelListenerC1816i {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String VIEW_ID = "VIEW_ID";

    /* renamed from: onboardingUiManager$delegate, reason: from kotlin metadata */
    private final RetryLazyVal onboardingUiManager;

    /* renamed from: onboardingView$delegate, reason: from kotlin metadata */
    private final Lazy onboardingView = AbstractC13019s81.m34079V(OM0.f10863c, new AdaptyUiOnboardingDialogFragment$onboardingView$2(this));

    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\b"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment$Companion;", "", "()V", "VIEW_ID", "", "newInstance", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingDialogFragment;", "viewId", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AdaptyUiOnboardingDialogFragment newInstance(String viewId) {
            AbstractC10379bz0.m10865q(viewId, "viewId");
            AdaptyUiOnboardingDialogFragment adaptyUiOnboardingDialogFragment = new AdaptyUiOnboardingDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("VIEW_ID", viewId);
            adaptyUiOnboardingDialogFragment.setArguments(bundle);
            return adaptyUiOnboardingDialogFragment;
        }

        private Companion() {
        }
    }

    public AdaptyUiOnboardingDialogFragment() {
        Dependencies dependencies = Dependencies.INSTANCE;
        this.onboardingUiManager = RetryLazyValKt.retryLazy(new C2084x40e5596b(null));
    }

    private final void closeView() {
        OnboardingUiManager onboardingUiManager = getOnboardingUiManager();
        if (onboardingUiManager != null) {
            onboardingUiManager.clearCurrentView();
        }
        dismiss();
    }

    private final OnboardingUiManager getOnboardingUiManager() {
        return (OnboardingUiManager) this.onboardingUiManager.getValue();
    }

    private final AdaptyOnboardingView getOnboardingView() {
        return (AdaptyOnboardingView) this.onboardingView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleBackPress() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("VIEW_ID")) == null) {
            closeView();
            return;
        }
        OnboardingUiManager onboardingUiManager = getOnboardingUiManager();
        if (onboardingUiManager == null || !onboardingUiManager.handleSystemBack(string)) {
            closeView();
        }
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
        DialogC7659mB dialogC7659mB = new DialogC7659mB(requireContext, getTheme());
        dialogC7659mB.f52188c.m7369a(this, new AbstractC9309Md1() { // from class: com.adapty.internal.crossplatform.ui.AdaptyUiOnboardingDialogFragment$onCreateDialog$1
            {
                super(true);
            }

            @Override // p000.AbstractC9309Md1
            public void handleOnBackPressed() {
                AdaptyUiOnboardingDialogFragment.this.handleBackPress();
            }
        });
        return dialogC7659mB;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        AbstractC10379bz0.m10865q(inflater, "inflater");
        return getOnboardingView();
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC1822o
    public void onDestroy() {
        OnboardingUiManager onboardingUiManager;
        FragmentActivity activity = getActivity();
        if ((activity == null || !activity.isChangingConfigurations()) && (onboardingUiManager = getOnboardingUiManager()) != null) {
            onboardingUiManager.setShown(false);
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
        OnboardingUiData data;
        AdaptyOnboardingEventListener newOnboardingEventListener$default;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("VIEW_ID")) == null) {
            dismissAllowingStateLoss();
            return;
        }
        AdaptyOnboardingView onboardingView = getOnboardingView();
        OnboardingUiManager onboardingUiManager = getOnboardingUiManager();
        if (onboardingUiManager == null || (data = onboardingUiManager.getData(string)) == null) {
            OnboardingUiManager onboardingUiManager2 = getOnboardingUiManager();
            if (onboardingUiManager2 != null) {
                onboardingUiManager2.removeData(string);
            }
            dismissAllowingStateLoss();
            return;
        }
        OnboardingUiManager onboardingUiManager3 = getOnboardingUiManager();
        if (onboardingUiManager3 != null) {
            onboardingUiManager3.setCurrentView(onboardingView);
        }
        OnboardingUiManager onboardingUiManager4 = getOnboardingUiManager();
        if (onboardingUiManager4 == null || (newOnboardingEventListener$default = OnboardingUiManager.newOnboardingEventListener$default(onboardingUiManager4, data.getView(), null, 2, null)) == null) {
            dismissAllowingStateLoss();
        } else {
            onboardingView.show(data.getConfig(), newOnboardingEventListener$default);
        }
    }
}
