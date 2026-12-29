package com.adapty.p007ui;

import android.app.Activity;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.p007ui.AdaptyFlowView;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.AdaptyFlowInternalKt;
import com.adapty.p007ui.internal.p008ui.FlowViewModel;
import com.adapty.p007ui.internal.p008ui.FlowViewModelArgs;
import com.adapty.p007ui.internal.script.StateHandler;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.listeners.AdaptyFlowEventListener;
import com.adapty.p007ui.listeners.AdaptyUiObserverModeHandler;
import com.adapty.p007ui.listeners.AdaptyUiTagResolver;
import com.adapty.p007ui.listeners.AdaptyUiTimerResolver;
import com.adapty.utils.AdaptyLogLevel;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.AbstractC7777o0;
import p000.C6548fC;
import p000.InterfaceC13254te0;
import p000.InterfaceC1537XB;
import p000.ND1;

@Metadata(m32049d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001:\u0001EB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011Jc\u0010#\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!H\u0007¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000eH\u0017¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0014¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u00020\u000e2\b\u0010*\u001a\u0004\u0018\u00010'H\u0014¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000eH\u0014¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000eH\u0014¢\u0006\u0004\b/\u0010.R\u0018\u00100\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u001d\u00107\u001a\u0004\u0018\u0001028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001c\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u000109088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00104R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00104\u001a\u0004\b=\u0010>R\u001d\u0010D\u001a\u0004\u0018\u0001098BX\u0082\u0084\u0002¢\u0006\f\u001a\u0004\b@\u0010A*\u0004\bB\u0010C¨\u0006F"}, m32050d2 = {"Lcom/adapty/ui/AdaptyFlowView;", "Lo0;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "resolveViewModelKey", "()Ljava/lang/String;", "Lkotlin/Function0;", "LTi2;", "action", "runOnceWhenAttached", "(Lte0;)V", "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;", "flowConfiguration", "", "Lcom/adapty/models/AdaptyPaywallProduct;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;", "eventListener", "Lcom/adapty/ui/AdaptyFlowInsets;", "insets", "Lcom/adapty/ui/AdaptyCustomAssets;", "customAssets", "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;", "tagResolver", "Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;", "timerResolver", "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;", "observerModeHandler", "showFlow", "(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;)V", "Content", "(LXB;I)V", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "state", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "onAttachedToWindow", "()V", "onDetachedFromWindow", "instanceId", "Ljava/lang/String;", "Lcom/adapty/ui/internal/ui/FlowViewModelArgs;", "viewModelArgs$delegate", "Lkotlin/Lazy;", "getViewModelArgs", "()Lcom/adapty/ui/internal/ui/FlowViewModelArgs;", "viewModelArgs", "Lkotlin/Lazy;", "Lcom/adapty/ui/internal/ui/FlowViewModel;", "viewModelLazy", "Lcom/adapty/ui/internal/script/StateHandler;", "stateHandler$delegate", "getStateHandler", "()Lcom/adapty/ui/internal/script/StateHandler;", "stateHandler", "getViewModel", "()Lcom/adapty/ui/internal/ui/FlowViewModel;", "getViewModel$delegate", "(Lcom/adapty/ui/AdaptyFlowView;)Ljava/lang/Object;", "viewModel", "SavedState", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AdaptyFlowView extends AbstractC7777o0 {
    public static final int $stable = 8;
    private String instanceId;

    /* renamed from: stateHandler$delegate, reason: from kotlin metadata */
    private final Lazy stateHandler;

    /* renamed from: viewModelArgs$delegate, reason: from kotlin metadata */
    private final Lazy viewModelArgs;
    private final Lazy viewModelLazy;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowView(Context context) {
        this(context, null, 0, 6, null);
        AbstractC10379bz0.m10865q(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StateHandler getStateHandler() {
        return (StateHandler) this.stateHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FlowViewModel getViewModel() {
        return (FlowViewModel) this.viewModelLazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FlowViewModelArgs getViewModelArgs() {
        return (FlowViewModelArgs) this.viewModelArgs.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String resolveViewModelKey() {
        String str = this.instanceId;
        if (str != null) {
            return str;
        }
        if (getId() == -1) {
            UtilsKt.log(AdaptyLogLevel.WARN, new AdaptyFlowView$resolveViewModelKey$2(this));
            return null;
        }
        String uuid = UUID.randomUUID().toString();
        this.instanceId = uuid;
        return uuid;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void runOnceWhenAttached(final InterfaceC13254te0 action) {
        if (isAttachedToWindow()) {
            action.invoke();
        } else {
            addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.adapty.ui.AdaptyFlowView$runOnceWhenAttached$1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View v) {
                    InterfaceC13254te0.this.invoke();
                    this.removeOnAttachStateChangeListener(this);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View v) {
                    this.removeOnAttachStateChangeListener(this);
                }
            });
        }
    }

    public static /* synthetic */ void showFlow$default(AdaptyFlowView adaptyFlowView, AdaptyUI.FlowConfiguration flowConfiguration, List list, AdaptyFlowEventListener adaptyFlowEventListener, AdaptyFlowInsets adaptyFlowInsets, AdaptyCustomAssets adaptyCustomAssets, AdaptyUiTagResolver adaptyUiTagResolver, AdaptyUiTimerResolver adaptyUiTimerResolver, AdaptyUiObserverModeHandler adaptyUiObserverModeHandler, int i, Object obj) {
        if ((i & 8) != 0) {
            adaptyFlowInsets = AdaptyFlowInsets.Unspecified;
        }
        adaptyFlowView.showFlow(flowConfiguration, list, adaptyFlowEventListener, adaptyFlowInsets, (i & 16) != 0 ? AdaptyCustomAssets.Empty : adaptyCustomAssets, (i & 32) != 0 ? AdaptyUiTagResolver.Default : adaptyUiTagResolver, (i & 64) != 0 ? AdaptyUiTimerResolver.Default : adaptyUiTimerResolver, (i & 128) != 0 ? null : adaptyUiObserverModeHandler);
    }

    @Override // p000.AbstractC7777o0
    public void Content(InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-1886973985);
        FlowViewModel viewModel = getViewModel();
        if (viewModel == null) {
            ND1 m29369r = c6548fC.m29369r();
            if (m29369r == null) {
                return;
            }
            m29369r.f9985d = new AdaptyFlowView$Content$viewModel$1(this, i);
            return;
        }
        if (viewModel.getDataState().getValue() != null) {
            AdaptyFlowInternalKt.AdaptyFlowInternal(viewModel, c6548fC, 8);
        }
        ND1 m29369r2 = c6548fC.m29369r();
        if (m29369r2 == null) {
            return;
        }
        m29369r2.f9985d = new AdaptyFlowView$Content$1(this, i);
    }

    @Override // p000.AbstractC7777o0, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        UtilsKt.log(AdaptyLogLevel.VERBOSE, new AdaptyFlowView$onAttachedToWindow$1(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        FlowViewModel flowViewModel;
        UtilsKt.log(AdaptyLogLevel.VERBOSE, new AdaptyFlowView$onDetachedFromWindow$1(this));
        if (this.viewModelLazy.isInitialized()) {
            Context context = getContext();
            AbstractC10379bz0.m10864p(context, "context");
            Activity activityOrNull = UtilsKt.getActivityOrNull(context);
            if (activityOrNull != null && activityOrNull.isChangingConfigurations() && (flowViewModel = (FlowViewModel) this.viewModelLazy.getValue()) != null) {
                flowViewModel.setConfigChangeHandoffPending(true);
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        if (!(state instanceof SavedState)) {
            super.onRestoreInstanceState(state);
            return;
        }
        SavedState savedState = (SavedState) state;
        this.instanceId = savedState.getInstanceId();
        super.onRestoreInstanceState(savedState.getSuperState());
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), getId() != -1 ? this.instanceId : null);
    }

    public final void showFlow(AdaptyUI.FlowConfiguration flowConfiguration, List<AdaptyPaywallProduct> products, AdaptyFlowEventListener eventListener, AdaptyFlowInsets insets, AdaptyCustomAssets customAssets, AdaptyUiTagResolver tagResolver, AdaptyUiTimerResolver timerResolver, AdaptyUiObserverModeHandler observerModeHandler) {
        AbstractC10379bz0.m10865q(flowConfiguration, "flowConfiguration");
        AbstractC10379bz0.m10865q(eventListener, "eventListener");
        AbstractC10379bz0.m10865q(insets, "insets");
        AbstractC10379bz0.m10865q(customAssets, "customAssets");
        AbstractC10379bz0.m10865q(tagResolver, "tagResolver");
        AbstractC10379bz0.m10865q(timerResolver, "timerResolver");
        FlowViewModelArgs viewModelArgs = getViewModelArgs();
        if (viewModelArgs == null) {
            return;
        }
        runOnceWhenAttached(new AdaptyFlowView$showFlow$1(this, flowConfiguration, viewModelArgs, eventListener, insets, customAssets, tagResolver, timerResolver, observerModeHandler, products));
    }

    @Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/ui/AdaptyFlowView$SavedState;", "Landroid/view/View$BaseSavedState;", "Landroid/os/Parcelable;", "superState", "", "instanceId", "<init>", "(Landroid/os/Parcelable;Ljava/lang/String;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "out", "", HandleInvocationsFromAdViewer.KEY_FLAGS, "LTi2;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getInstanceId", "()Ljava/lang/String;", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class SavedState extends View.BaseSavedState {
        private final String instanceId;
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.adapty.ui.AdaptyFlowView$SavedState$Companion$CREATOR$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AdaptyFlowView.SavedState createFromParcel(Parcel source) {
                AbstractC10379bz0.m10865q(source, "source");
                return new AdaptyFlowView.SavedState(source);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AdaptyFlowView.SavedState[] newArray(int size) {
                return new AdaptyFlowView.SavedState[size];
            }
        };

        public SavedState(Parcelable parcelable, String str) {
            super(parcelable);
            this.instanceId = str;
        }

        public final String getInstanceId() {
            return this.instanceId;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            AbstractC10379bz0.m10865q(out, "out");
            super.writeToParcel(out, flags);
            out.writeString(this.instanceId);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(Parcel parcel) {
            super(parcel);
            AbstractC10379bz0.m10865q(parcel, "source");
            this.instanceId = parcel.readString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        AbstractC10379bz0.m10865q(context, "context");
    }

    public /* synthetic */ AdaptyFlowView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdaptyFlowView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        AbstractC10379bz0.m10865q(context, "context");
        this.viewModelArgs = AbstractC13019s81.m34078U(new AdaptyFlowView$viewModelArgs$2(context));
        this.viewModelLazy = AbstractC13019s81.m34078U(new AdaptyFlowView$viewModelLazy$1(this));
        this.stateHandler = AbstractC13019s81.m34078U(AdaptyFlowView$stateHandler$2.INSTANCE);
    }
}
