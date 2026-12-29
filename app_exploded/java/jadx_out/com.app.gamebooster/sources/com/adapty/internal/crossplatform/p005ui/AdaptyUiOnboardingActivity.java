package com.adapty.internal.crossplatform.p005ui;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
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
import p000.AbstractC13019s81;
import p000.AbstractC9309Md1;
import p000.OM0;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\f\u0010\u0003R\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/AdaptyUiOnboardingActivity;", "Landroidx/fragment/app/FragmentActivity;", "<init>", "()V", "LTi2;", "performBackPress", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", AdaptyUIActionTypeAdapterFactory.TYPE_CLOSE, "onBackPressed", "onDestroy", "Lcom/adapty/ui/onboardings/AdaptyOnboardingView;", "onboardingView$delegate", "Lkotlin/Lazy;", "getOnboardingView", "()Lcom/adapty/ui/onboardings/AdaptyOnboardingView;", "onboardingView", "Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;", "onboardingUiManager$delegate", "Lcom/adapty/internal/crossplatform/RetryLazyVal;", "getOnboardingUiManager", "()Lcom/adapty/internal/crossplatform/ui/OnboardingUiManager;", "onboardingUiManager", "Companion", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyUiOnboardingActivity extends FragmentActivity {
    public static final String VIEW_ID = "VIEW_ID";

    /* renamed from: onboardingUiManager$delegate, reason: from kotlin metadata */
    private final RetryLazyVal onboardingUiManager;

    /* renamed from: onboardingView$delegate, reason: from kotlin metadata */
    private final Lazy onboardingView = AbstractC13019s81.m34079V(OM0.f10863c, new AdaptyUiOnboardingActivity$onboardingView$2(this));

    public AdaptyUiOnboardingActivity() {
        Dependencies dependencies = Dependencies.INSTANCE;
        this.onboardingUiManager = RetryLazyValKt.retryLazy(new C2083xe0b9a8c2(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OnboardingUiManager getOnboardingUiManager() {
        return (OnboardingUiManager) this.onboardingUiManager.getValue();
    }

    private final AdaptyOnboardingView getOnboardingView() {
        return (AdaptyOnboardingView) this.onboardingView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void performBackPress() {
        OnboardingUiManager onboardingUiManager = getOnboardingUiManager();
        if (onboardingUiManager != null) {
            onboardingUiManager.clearCurrentView();
        }
        super.onBackPressed();
    }

    public final void close() {
        performBackPress();
        if (Build.VERSION.SDK_INT >= 34) {
            overrideActivityTransition(1, C2079R.anim.adapty_ui_no_anim, C2079R.anim.adapty_ui_slide_down);
        } else {
            overridePendingTransition(C2079R.anim.adapty_ui_no_anim, C2079R.anim.adapty_ui_slide_down);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String stringExtra;
        OnboardingUiData data;
        AdaptyOnboardingEventListener newOnboardingEventListener$default;
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().m7369a(this, new AbstractC9309Md1() { // from class: com.adapty.internal.crossplatform.ui.AdaptyUiOnboardingActivity$onCreate$onBackPressedCallback$1
            {
                super(true);
            }

            @Override // p000.AbstractC9309Md1
            public void handleOnBackPressed() {
                String stringExtra2;
                OnboardingUiManager onboardingUiManager;
                Intent intent = AdaptyUiOnboardingActivity.this.getIntent();
                if (intent == null || (stringExtra2 = intent.getStringExtra("VIEW_ID")) == null) {
                    AdaptyUiOnboardingActivity.this.performBackPress();
                    return;
                }
                onboardingUiManager = AdaptyUiOnboardingActivity.this.getOnboardingUiManager();
                if (onboardingUiManager == null || !onboardingUiManager.handleSystemBack(stringExtra2)) {
                    setEnabled(false);
                    AdaptyUiOnboardingActivity.this.performBackPress();
                }
            }
        });
        Intent intent = getIntent();
        if (intent == null || (stringExtra = intent.getStringExtra("VIEW_ID")) == null) {
            performBackPress();
            return;
        }
        AdaptyOnboardingView onboardingView = getOnboardingView();
        setContentView(onboardingView);
        OnboardingUiManager onboardingUiManager = getOnboardingUiManager();
        if (onboardingUiManager == null || (data = onboardingUiManager.getData(stringExtra)) == null) {
            OnboardingUiManager onboardingUiManager2 = getOnboardingUiManager();
            if (onboardingUiManager2 != null) {
                onboardingUiManager2.removeData(stringExtra);
            }
            performBackPress();
            return;
        }
        OnboardingUiManager onboardingUiManager3 = getOnboardingUiManager();
        if (onboardingUiManager3 != null) {
            onboardingUiManager3.setCurrentView(onboardingView);
        }
        OnboardingUiManager onboardingUiManager4 = getOnboardingUiManager();
        if (onboardingUiManager4 == null || (newOnboardingEventListener$default = OnboardingUiManager.newOnboardingEventListener$default(onboardingUiManager4, data.getView(), null, 2, null)) == null) {
            performBackPress();
        } else {
            onboardingView.show(data.getConfig(), newOnboardingEventListener$default);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        OnboardingUiManager onboardingUiManager;
        if (!isChangingConfigurations() && (onboardingUiManager = getOnboardingUiManager()) != null) {
            onboardingUiManager.setShown(false);
        }
        super.onDestroy();
    }
}
