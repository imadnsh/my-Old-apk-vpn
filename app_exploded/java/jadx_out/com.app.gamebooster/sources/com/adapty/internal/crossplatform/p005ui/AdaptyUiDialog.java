package com.adapty.internal.crossplatform.p005ui;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i;
import com.adapty.internal.crossplatform.C2079R;
import com.adapty.internal.crossplatform.RetryLazyVal;
import com.adapty.internal.crossplatform.RetryLazyValKt;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiDialog;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11411iI1;

@Metadata(m32049d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;", "Landroidx/fragment/app/i;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "LTi2;", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "Lcom/adapty/internal/crossplatform/ui/FlowUiManager;", "flowUiManager$delegate", "Lcom/adapty/internal/crossplatform/RetryLazyVal;", "getFlowUiManager", "()Lcom/adapty/internal/crossplatform/ui/FlowUiManager;", "flowUiManager", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;", "getListener", "()Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Companion", "Listener", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyUiDialog extends DialogInterfaceOnCancelListenerC1816i {
    private static final String CONFIG = "config";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String PRIMARY_ACTION = "primary";
    public static final String SECONDARY_ACTION = "secondary";
    public static final String TAG = "AdaptyUIDialog";

    /* renamed from: flowUiManager$delegate, reason: from kotlin metadata */
    private final RetryLazyVal flowUiManager;

    @Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Companion;", "", "()V", "CONFIG", "", "PRIMARY_ACTION", "SECONDARY_ACTION", "TAG", "newInstance", "Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog;", AdaptyUiDialog.CONFIG, "Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialogConfig;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AdaptyUiDialog newInstance(AdaptyUiDialogConfig config) {
            AbstractC10379bz0.m10865q(config, AdaptyUiDialog.CONFIG);
            AdaptyUiDialog adaptyUiDialog = new AdaptyUiDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable(AdaptyUiDialog.CONFIG, config);
            adaptyUiDialog.setArguments(bundle);
            return adaptyUiDialog;
        }

        private Companion() {
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/ui/AdaptyUiDialog$Listener;", "", "", "action", "LTi2;", "onDialogAction", "(Ljava/lang/String;)V", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public interface Listener {
        void onDialogAction(String action);
    }

    public AdaptyUiDialog() {
        Dependencies dependencies = Dependencies.INSTANCE;
        this.flowUiManager = RetryLazyValKt.retryLazy(new C2081xe09e5b40(null));
    }

    private final FlowUiManager getFlowUiManager() {
        return (FlowUiManager) this.flowUiManager.getValue();
    }

    private final Listener getListener() {
        FlowUiManager flowUiManager = getFlowUiManager();
        if (flowUiManager != null) {
            return flowUiManager.getOnDialogActionListener();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$6$lambda$3$lambda$2(AdaptyUiDialog adaptyUiDialog, DialogInterface dialogInterface, int i) {
        AbstractC10379bz0.m10865q(adaptyUiDialog, "this$0");
        Listener listener = adaptyUiDialog.getListener();
        if (listener != null) {
            listener.onDialogAction(PRIMARY_ACTION);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateDialog$lambda$6$lambda$5$lambda$4(AdaptyUiDialog adaptyUiDialog, DialogInterface dialogInterface, int i) {
        AbstractC10379bz0.m10865q(adaptyUiDialog, "this$0");
        Listener listener = adaptyUiDialog.getListener();
        if (listener != null) {
            listener.onDialogAction("secondary");
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        AbstractC10379bz0.m10865q(dialog, "dialog");
        Listener listener = getListener();
        if (listener != null) {
            listener.onDialogAction(PRIMARY_ACTION);
        }
        super.onCancel(dialog);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i, androidx.fragment.app.AbstractComponentCallbacksC1822o
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getListener() == null) {
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC1816i
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Object m34972o;
        try {
            Bundle arguments = getArguments();
            m34972o = arguments != null ? (AdaptyUiDialogConfig) arguments.getParcelable(CONFIG) : null;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        AdaptyUiDialogConfig adaptyUiDialogConfig = (AdaptyUiDialogConfig) (m34972o instanceof C11411iI1 ? null : m34972o);
        if (adaptyUiDialogConfig == null) {
            dismissAllowingStateLoss();
            return super.onCreateDialog(savedInstanceState);
        }
        AlertDialog.Builder message = new AlertDialog.Builder(requireContext(), C2079R.style.AdaptyAlertDialogTheme).setTitle(adaptyUiDialogConfig.getTitle()).setMessage(adaptyUiDialogConfig.getContent());
        String defaultActionTitle = adaptyUiDialogConfig.getDefaultActionTitle();
        if (defaultActionTitle != null) {
            final int i = 0;
            message.setNegativeButton(defaultActionTitle, new DialogInterface.OnClickListener(this) { // from class: d6

                /* renamed from: b */
                public final /* synthetic */ AdaptyUiDialog f43072b;

                {
                    this.f43072b = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    switch (i) {
                        case 0:
                            AdaptyUiDialog.onCreateDialog$lambda$6$lambda$3$lambda$2(this.f43072b, dialogInterface, i2);
                            break;
                        default:
                            AdaptyUiDialog.onCreateDialog$lambda$6$lambda$5$lambda$4(this.f43072b, dialogInterface, i2);
                            break;
                    }
                }
            });
        }
        String secondaryActionTitle = adaptyUiDialogConfig.getSecondaryActionTitle();
        if (secondaryActionTitle != null) {
            final int i2 = 1;
            message.setPositiveButton(secondaryActionTitle, new DialogInterface.OnClickListener(this) { // from class: d6

                /* renamed from: b */
                public final /* synthetic */ AdaptyUiDialog f43072b;

                {
                    this.f43072b = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i22) {
                    switch (i2) {
                        case 0:
                            AdaptyUiDialog.onCreateDialog$lambda$6$lambda$3$lambda$2(this.f43072b, dialogInterface, i22);
                            break;
                        default:
                            AdaptyUiDialog.onCreateDialog$lambda$6$lambda$5$lambda$4(this.f43072b, dialogInterface, i22);
                            break;
                    }
                }
            });
        }
        AlertDialog create = message.create();
        AbstractC10379bz0.m10864p(create, "Builder(requireContext()…  }\n            .create()");
        return create;
    }
}
