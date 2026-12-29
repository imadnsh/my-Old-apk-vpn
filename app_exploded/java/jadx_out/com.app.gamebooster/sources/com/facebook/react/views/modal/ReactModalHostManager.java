package com.facebook.react.views.modal;

import android.content.DialogInterface;
import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.modal.ReactModalHostManager;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.C11398iC1;
import p000.C12848r52;
import p000.C13025sA1;
import p000.C1531X5;
import p000.C7720n9;
import p000.InterfaceC13159t02;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.K01;
import p000.LV1;
import p000.S92;
import p000.Un2;

@InterfaceC13840xA1(name = ReactModalHostManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 =2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001>B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0019\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u001b\u0010\u0017J\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u001d\u0010\u0017J\u001f\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u001f\u0010\u0017J!\u0010!\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b!\u0010\u0013J\u001f\u0010\"\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0014H\u0017¢\u0006\u0004\b\"\u0010\u0017J!\u0010$\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010#H\u0017¢\u0006\u0004\b$\u0010%J\u001f\u0010'\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010 \u001a\u00020&H\u0017¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0014H\u0017¢\u0006\u0004\b)\u0010\u0017J!\u0010*\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b*\u0010\u0013J\u001f\u0010+\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b+\u0010,J\u001b\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020.0-H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b1\u0010\u0010J)\u00106\u001a\u0004\u0018\u00010.2\u0006\u0010\r\u001a\u00020\u00022\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u0015\u00109\u001a\b\u0012\u0004\u0012\u00020\u000208H\u0014¢\u0006\u0004\b9\u0010:R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006?"}, m32050d2 = {"Lcom/facebook/react/views/modal/ReactModalHostManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/facebook/react/views/modal/ReactModalHostView;", "LK01;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "LS92;", "reactContext", "createViewInstance", "(LS92;)Lcom/facebook/react/views/modal/ReactModalHostView;", AdaptyUiEventListener.VIEW, "LTi2;", "onDropViewInstance", "(Lcom/facebook/react/views/modal/ReactModalHostView;)V", "animationType", "setAnimationType", "(Lcom/facebook/react/views/modal/ReactModalHostView;Ljava/lang/String;)V", "", C5126m4.i.f35950W, "setTransparent", "(Lcom/facebook/react/views/modal/ReactModalHostView;Z)V", "statusBarTranslucent", "setStatusBarTranslucent", "navigationBarTranslucent", "setNavigationBarTranslucent", "hardwareAccelerated", "setHardwareAccelerated", "visible", "setVisible", "value", "setPresentationStyle", "setAnimated", "Lcom/facebook/react/bridge/ReadableArray;", "setSupportedOrientations", "(Lcom/facebook/react/views/modal/ReactModalHostView;Lcom/facebook/react/bridge/ReadableArray;)V", "", "setIdentifier", "(Lcom/facebook/react/views/modal/ReactModalHostView;I)V", "setAllowSwipeDismissal", "setTestId", "addEventEmitters", "(LS92;Lcom/facebook/react/views/modal/ReactModalHostView;)V", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "onAfterUpdateTransaction", "LiC1;", "props", "Lt02;", "stateWrapper", "updateState", "(Lcom/facebook/react/views/modal/ReactModalHostView;LiC1;Lt02;)Ljava/lang/Object;", "LUn2;", "getDelegate", "()LUn2;", "delegate", "LUn2;", "Companion", "sA1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ReactModalHostManager extends ViewGroupManager<ReactModalHostView> implements K01 {
    public static final C13025sA1 Companion = new C13025sA1();
    public static final String REACT_CLASS = "RCTModalHostView";
    private final Un2 delegate;

    public ReactModalHostManager() {
        super(null, 1, null);
        this.delegate = new C7720n9(this, 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$0(EventDispatcher eventDispatcher, S92 s92, ReactModalHostView reactModalHostView, DialogInterface dialogInterface) {
        eventDispatcher.mo85g(new C12848r52(LV1.m4349E(s92), reactModalHostView.getId(), 13));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$1(EventDispatcher eventDispatcher, S92 s92, ReactModalHostView reactModalHostView, DialogInterface dialogInterface) {
        eventDispatcher.mo85g(new C12848r52(LV1.m4349E(s92), reactModalHostView.getId(), 23));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put("topRequestClose", AbstractC11112gW0.m29787f0(new Pair("registrationName", "onRequestClose")));
        exportedCustomDirectEventTypeConstants.put("topShow", AbstractC11112gW0.m29787f0(new Pair("registrationName", "onShow")));
        exportedCustomDirectEventTypeConstants.put("topDismiss", AbstractC11112gW0.m29787f0(new Pair("registrationName", "onDismiss")));
        exportedCustomDirectEventTypeConstants.put("topOrientationChange", AbstractC11112gW0.m29787f0(new Pair("registrationName", "onOrientationChange")));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // p000.K01
    @InterfaceC13680wB1(name = "allowSwipeDismissal")
    public void setAllowSwipeDismissal(ReactModalHostView view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.K01
    @InterfaceC13680wB1(name = "animated")
    public void setAnimated(ReactModalHostView view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.K01
    @InterfaceC13680wB1(name = "identifier")
    public void setIdentifier(ReactModalHostView view, int value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.K01
    @InterfaceC13680wB1(name = "presentationStyle")
    public void setPresentationStyle(ReactModalHostView view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.K01
    @InterfaceC13680wB1(name = "supportedOrientations")
    public void setSupportedOrientations(ReactModalHostView view, ReadableArray value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.K01
    @InterfaceC13680wB1(name = "visible")
    public void setVisible(ReactModalHostView view, boolean visible) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(final S92 reactContext, final ReactModalHostView view) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        final EventDispatcher m4412z = LV1.m4412z(reactContext, view.getId());
        if (m4412z != null) {
            view.setOnRequestCloseListener(new C1531X5(m4412z, reactContext, view, 9));
            view.setOnShowListener(new DialogInterface.OnShowListener() { // from class: rA1
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    ReactModalHostManager.addEventEmitters$lambda$1(EventDispatcher.this, reactContext, view, dialogInterface);
                }
            });
            view.setEventDispatcher(m4412z);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public ReactModalHostView createViewInstance2(S92 reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        return new ReactModalHostView(reactContext);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(ReactModalHostView view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onAfterUpdateTransaction((ReactModalHostManager) view);
        view.m16251c();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(ReactModalHostView view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onDropViewInstance((ReactModalHostManager) view);
        view.m16250b();
    }

    @Override // p000.K01
    @InterfaceC13680wB1(name = "animationType")
    public void setAnimationType(ReactModalHostView view, String animationType) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (animationType != null) {
            view.setAnimationType(animationType);
        }
    }

    @Override // p000.K01
    @InterfaceC13680wB1(name = "hardwareAccelerated")
    public void setHardwareAccelerated(ReactModalHostView view, boolean hardwareAccelerated) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setHardwareAccelerated(hardwareAccelerated);
    }

    @Override // p000.K01
    @InterfaceC13680wB1(name = "navigationBarTranslucent")
    public void setNavigationBarTranslucent(ReactModalHostView view, boolean navigationBarTranslucent) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setNavigationBarTranslucent(navigationBarTranslucent);
    }

    @Override // p000.K01
    @InterfaceC13680wB1(name = "statusBarTranslucent")
    public void setStatusBarTranslucent(ReactModalHostView view, boolean statusBarTranslucent) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setStatusBarTranslucent(statusBarTranslucent);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setTestId(ReactModalHostView view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.setTestId((ReactModalHostManager) view, value);
        view.setDialogRootViewGroupTestId(value);
    }

    @Override // p000.K01
    @InterfaceC13680wB1(name = C5126m4.i.f35950W)
    public void setTransparent(ReactModalHostView view, boolean transparent) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTransparent(transparent);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(ReactModalHostView view, C11398iC1 props, InterfaceC13159t02 stateWrapper) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(props, "props");
        AbstractC10379bz0.m10865q(stateWrapper, "stateWrapper");
        view.setStateWrapper(stateWrapper);
        return null;
    }
}
