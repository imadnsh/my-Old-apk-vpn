package com.adapty.internal.crossplatform.p005ui;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.adapty.internal.crossplatform.AdaptyUIActionTypeAdapterFactory;
import com.adapty.internal.crossplatform.C2079R;
import com.adapty.internal.crossplatform.RetryLazyVal;
import com.adapty.internal.crossplatform.RetryLazyValKt;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.p007ui.AdaptyCustomAssets;
import com.adapty.p007ui.AdaptyFlowView;
import com.adapty.p007ui.AdaptyUI;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC13019s81;
import p000.OM0;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\u0003R\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/AdaptyUiActivity;", "Landroidx/fragment/app/FragmentActivity;", "<init>", "()V", "LTi2;", "closeView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE, "onDestroy", "Lcom/adapty/ui/AdaptyFlowView;", "flowView$delegate", "Lkotlin/Lazy;", "getFlowView", "()Lcom/adapty/ui/AdaptyFlowView;", "flowView", "Lcom/adapty/internal/crossplatform/ui/FlowUiManager;", "flowUiManager$delegate", "Lcom/adapty/internal/crossplatform/RetryLazyVal;", "getFlowUiManager", "()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;", "flowUiManager", "Companion", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdaptyUiActivity extends FragmentActivity {
    public static final String VIEW_ID = "VIEW_ID";

    /* renamed from: flowUiManager$delegate, reason: from kotlin metadata */
    private final RetryLazyVal flowUiManager;

    /* renamed from: flowView$delegate, reason: from kotlin metadata */
    private final Lazy flowView = AbstractC13019s81.m34079V(OM0.f10863c, new AdaptyUiActivity$flowView$2(this));

    public AdaptyUiActivity() {
        Dependencies dependencies = Dependencies.INSTANCE;
        this.flowUiManager = RetryLazyValKt.retryLazy(new C2080x3994bdc7(null));
    }

    private final void closeView() {
        FlowUiManager flowUiManager = getFlowUiManager();
        if (flowUiManager != null) {
            flowUiManager.clearCurrentView();
        }
        finish();
    }

    private final FlowUiManager getFlowUiManager() {
        return (FlowUiManager) this.flowUiManager.getValue();
    }

    private final AdaptyFlowView getFlowView() {
        return (AdaptyFlowView) this.flowView.getValue();
    }

    public final void close() {
        closeView();
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(1, C2079R.anim.adapty_ui_no_anim, C2079R.anim.adapty_ui_slide_down);
        } else {
            overridePendingTransition(C2079R.anim.adapty_ui_no_anim, C2079R.anim.adapty_ui_slide_down);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String stringExtra;
        FlowUiData data;
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("VIEW_ID")) == null) {
            closeView();
            return;
        }
        AdaptyFlowView flowView = getFlowView();
        setContentView(flowView);
        FlowUiManager flowUiManager = getFlowUiManager();
        if (flowUiManager == null || (data = flowUiManager.getData(stringExtra)) == null) {
            FlowUiManager flowUiManager2 = getFlowUiManager();
            if (flowUiManager2 != null) {
                flowUiManager2.removeData(stringExtra);
            }
            closeView();
            return;
        }
        FlowUiManager flowUiManager3 = getFlowUiManager();
        if (flowUiManager3 != null) {
            flowUiManager3.setCurrentView(flowView);
        }
        FlowUiManager flowUiManager4 = getFlowUiManager();
        if (flowUiManager4 != null) {
            AdaptyUiEventListener newFlowEventListener$default = FlowUiManager.newFlowEventListener$default(flowUiManager4, data, null, 2, null);
            if (newFlowEventListener$default != null) {
                AdaptyUI.FlowConfiguration config = data.getConfig();
                List<AdaptyPaywallProduct> component2 = data.component2();
                Map<String, String> component3 = data.component3();
                Map<String, String> component4 = data.component4();
                AdaptyCustomAssets customAssets = data.getCustomAssets();
                boolean enableSafeAreaPaddings = data.getEnableSafeAreaPaddings();
                FlowUiManager flowUiManager5 = getFlowUiManager();
                ExtKt.show(flowView, config, component2, newFlowEventListener$default, customAssets, component3, component4, enableSafeAreaPaddings, flowUiManager5 != null ? flowUiManager5.observerModeHandlerOrNull(data, newFlowEventListener$default) : null);
                return;
            }
        }
        closeView();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        FlowUiManager flowUiManager;
        if (!isChangingConfigurations() && (flowUiManager = getFlowUiManager()) != null) {
            flowUiManager.setShown(false);
        }
        super.onDestroy();
    }
}
