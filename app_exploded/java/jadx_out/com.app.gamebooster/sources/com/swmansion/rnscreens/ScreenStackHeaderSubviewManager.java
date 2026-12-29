package com.swmansion.rnscreens;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.uimanager.ViewGroupManager;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.C11258hN1;
import p000.C11398iC1;
import p000.C11421iN1;
import p000.C7720n9;
import p000.EnumC11095gN1;
import p000.InterfaceC10374bx1;
import p000.InterfaceC13159t02;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.S92;
import p000.Un2;

@InterfaceC13840xA1(name = ScreenStackHeaderSubviewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001%B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J-\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0014¢\u0006\u0004\b \u0010!R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006&"}, m32050d2 = {"Lcom/swmansion/rnscreens/ScreenStackHeaderSubviewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LhN1;", "Lbx1;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "LS92;", "context", "createViewInstance", "(LS92;)LhN1;", AdaptyUiEventListener.VIEW, "type", "LTi2;", "setType", "(LhN1;Ljava/lang/String;)V", "", "hidesSharedBackground", "setHidesSharedBackground", "(LhN1;Z)V", "value", "setSynchronousShadowStateUpdatesEnabled", "LiC1;", "props", "Lt02;", "stateWrapper", "", "updateState", "(LhN1;LiC1;Lt02;)Ljava/lang/Object;", "LUn2;", "getDelegate", "()LUn2;", "delegate", "LUn2;", "Companion", "iN1", "react-native-screens_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ScreenStackHeaderSubviewManager extends ViewGroupManager<C11258hN1> implements InterfaceC10374bx1 {
    public static final C11421iN1 Companion = new C11421iN1();
    public static final String REACT_CLASS = "RNSScreenStackHeaderSubview";
    private final Un2 delegate;

    public ScreenStackHeaderSubviewManager() {
        super(null, 1, null);
        this.delegate = new C7720n9(this, 20);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public C11258hN1 createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        C11258hN1 c11258hN1 = new C11258hN1(context);
        c11258hN1.f46243i = EnumC11095gN1.f45564a;
        return c11258hN1;
    }

    @Override // p000.InterfaceC10374bx1
    @InterfaceC13680wB1(name = "hidesSharedBackground")
    public void setHidesSharedBackground(C11258hN1 view, boolean hidesSharedBackground) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC6925S.m30769z("[RNScreens]", "hidesSharedBackground prop is not available on Android");
    }

    @Override // p000.InterfaceC10374bx1
    public void setSynchronousShadowStateUpdatesEnabled(C11258hN1 view, boolean value) {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // p000.InterfaceC10374bx1
    @InterfaceC13680wB1(name = "type")
    public void setType(C11258hN1 view, String type) {
        EnumC11095gN1 enumC11095gN1;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (type != null) {
            switch (type.hashCode()) {
                case -1364013995:
                    if (type.equals("center")) {
                        enumC11095gN1 = EnumC11095gN1.f45565b;
                        view.setType(enumC11095gN1);
                        return;
                    }
                    break;
                case 3015911:
                    if (type.equals("back")) {
                        enumC11095gN1 = EnumC11095gN1.f45567d;
                        view.setType(enumC11095gN1);
                        return;
                    }
                    break;
                case 3317767:
                    if (type.equals("left")) {
                        enumC11095gN1 = EnumC11095gN1.f45564a;
                        view.setType(enumC11095gN1);
                        return;
                    }
                    break;
                case 108511772:
                    if (type.equals("right")) {
                        enumC11095gN1 = EnumC11095gN1.f45566c;
                        view.setType(enumC11095gN1);
                        return;
                    }
                    break;
                case 1778179403:
                    if (type.equals("searchBar")) {
                        enumC11095gN1 = EnumC11095gN1.f45568e;
                        view.setType(enumC11095gN1);
                        return;
                    }
                    break;
            }
        }
        throw new JSApplicationIllegalArgumentException(AbstractC8323vk.m35202m("Unknown type ", type));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(C11258hN1 view, C11398iC1 props, InterfaceC13159t02 stateWrapper) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setStateWrapper(stateWrapper);
        return super.updateState((ScreenStackHeaderSubviewManager) view, props, stateWrapper);
    }
}
