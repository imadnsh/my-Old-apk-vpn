package com.facebook.react.views.virtualview;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13498v50;
import p000.AbstractC1676ZI;
import p000.C10096aD1;
import p000.C13126sp2;
import p000.C8661Ad1;
import p000.EnumC13452up2;
import p000.EnumC13941xp2;
import p000.InterfaceC13289tp2;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.JA1;
import p000.LV1;
import p000.S92;
import p000.Un2;
import p000.ZC1;

@InterfaceC13840xA1(name = ReactVirtualViewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001%B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0016H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001e\u0010\u001fR0\u0010\"\u001a\u001e\u0012\f\u0012\n !*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n !*\u0004\u0018\u00010\u00000\u00000 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006&"}, m32050d2 = {"Lcom/facebook/react/views/virtualview/ReactVirtualViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LZC1;", "Ltp2;", "<init>", "()V", "LUn2;", "getDelegate", "()LUn2;", "", "getName", "()Ljava/lang/String;", "LS92;", "reactContext", "createViewInstance", "(LS92;)LZC1;", AdaptyUiEventListener.VIEW, "", "value", "LTi2;", "setInitialHidden", "(LZC1;Z)V", "", "setRenderState", "(LZC1;I)V", "nativeId", "setNativeId", "(LZC1;Ljava/lang/String;)V", "addEventEmitters", "(LS92;LZC1;)V", "prepareToRecycleView", "(LS92;LZC1;)LZC1;", "Lsp2;", "kotlin.jvm.PlatformType", "_delegate", "Lsp2;", "Companion", "aD1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ReactVirtualViewManager extends ViewGroupManager<ZC1> implements InterfaceC13289tp2 {
    public static final C10096aD1 Companion = new C10096aD1();
    public static final String REACT_CLASS = "VirtualView";
    private final C13126sp2 _delegate;

    public ReactVirtualViewManager() {
        super(null, 1, null);
        this._delegate = new C13126sp2(this);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this._delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(S92 reactContext, ZC1 view) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        EventDispatcher m4412z = LV1.m4412z(reactContext, view.getId());
        if (m4412z == null) {
            return;
        }
        view.setModeChangeEmitter$ReactAndroid_release(new C8661Ad1(view.getId(), LV1.m4349E(reactContext), m4412z));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public ZC1 createViewInstance2(S92 reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        return new ZC1(reactContext);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public ZC1 prepareToRecycleView(S92 reactContext, ZC1 view) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.recycleView$ReactAndroid_release();
        return (ZC1) super.prepareToRecycleView(reactContext, (S92) view);
    }

    @Override // p000.InterfaceC13289tp2
    @InterfaceC13680wB1(name = "initialHidden")
    public void setInitialHidden(ZC1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (view.getMode$ReactAndroid_release() == null) {
            view.setMode$ReactAndroid_release(value ? EnumC13452up2.f58672d : EnumC13452up2.f58670b);
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setNativeId(ZC1 view, String nativeId) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.setNativeId((ReactVirtualViewManager) view, nativeId);
        if (view.getDebugLogEnabled$ReactAndroid_release()) {
            String valueOf = String.valueOf(view.getId());
            AbstractC13498v50.m35073s("ReactVirtualView:setNativeId", ((Object) valueOf) + " [" + view.getId() + "][" + view.getNativeId$ReactAndroid_release() + C5126m4.j.f36039e);
        }
    }

    @Override // p000.InterfaceC13289tp2
    @InterfaceC13680wB1(name = "renderState")
    public void setRenderState(ZC1 view, int value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (((JA1) AbstractC1676ZI.f19141f).enableVirtualViewRenderState()) {
            view.setRenderState$ReactAndroid_release(value != 1 ? value != 2 ? EnumC13941xp2.f60657a : EnumC13941xp2.f60659c : EnumC13941xp2.f60658b);
        }
    }
}
