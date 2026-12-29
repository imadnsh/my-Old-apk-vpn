package com.swmansion.rnscreens.safearea;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewGroupManager;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC12631pn2;
import p000.AbstractC13935xn2;
import p000.C11398iC1;
import p000.C1426VY;
import p000.C7720n9;
import p000.EnumC9616Rw0;
import p000.InterfaceC13159t02;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.InterfaceC9995Yw1;
import p000.KK1;
import p000.NK1;
import p000.QK1;
import p000.S92;
import p000.UK1;
import p000.Un2;

@InterfaceC13840xA1(name = SafeAreaViewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0007\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001(B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0016\u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006)"}, m32050d2 = {"Lcom/swmansion/rnscreens/safearea/SafeAreaViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LKK1;", "LYw1;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "LS92;", "reactContext", "createViewInstance", "(LS92;)LKK1;", "LUn2;", "getDelegate", "()LUn2;", "LUK1;", "createShadowNodeInstance", "()LUK1;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", AdaptyUiEventListener.VIEW, "Lcom/facebook/react/bridge/ReadableMap;", "value", "LTi2;", "setEdges", "(LKK1;Lcom/facebook/react/bridge/ReadableMap;)V", "setInsetType", "(LKK1;Ljava/lang/String;)V", "LiC1;", "props", "Lt02;", "stateWrapper", "", "updateState", "(LKK1;LiC1;Lt02;)Ljava/lang/Object;", "delegate", "LUn2;", "Companion", "QK1", "react-native-screens_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SafeAreaViewManager extends ViewGroupManager<KK1> implements InterfaceC9995Yw1 {
    public static final QK1 Companion = new QK1();
    public static final String REACT_CLASS = "RNSSafeAreaView";
    private final Un2 delegate;

    public SafeAreaViewManager() {
        super(null, 1, null);
        this.delegate = new C7720n9(this, 14);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public Class<UK1> getShadowNodeClass() {
        return UK1.class;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public KK1 createViewInstance2(S92 reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        KK1 kk1 = new KK1(reactContext);
        kk1.f7863a = new WeakReference(null);
        C1426VY c1426vy = C1426VY.f16314e;
        kk1.f7864b = c1426vy;
        kk1.f7865c = c1426vy;
        kk1.f7869g = EnumC9616Rw0.f13531a;
        WeakHashMap weakHashMap = AbstractC13935xn2.f60606a;
        AbstractC12631pn2.m33424m(kk1, kk1);
        return kk1;
    }

    @Override // p000.InterfaceC9995Yw1
    @InterfaceC13680wB1(name = "edges")
    public void setEdges(KK1 view, ReadableMap value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        NK1 nk1 = value != null ? new NK1(value.getBoolean("left"), value.getBoolean("top"), value.getBoolean("right"), value.getBoolean("bottom")) : null;
        if (nk1 != null) {
            view.setEdges(nk1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002b, code lost:
    
        if (r4.equals("all") != false) goto L21;
     */
    @Override // p000.InterfaceC9995Yw1
    @p000.InterfaceC13680wB1(name = "insetType")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setInsetType(p000.KK1 r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r0 = "view"
            p000.AbstractC10379bz0.m10865q(r3, r0)
            if (r4 == 0) goto L45
            int r0 = r4.hashCode()
            r1 = -887328209(0xffffffffcb1c722f, float:-1.0252847E7)
            if (r0 == r1) goto L2e
            r1 = 96673(0x179a1, float:1.35468E-40)
            if (r0 == r1) goto L25
            r1 = 502623545(0x1df56d39, float:6.4963894E-21)
            if (r0 != r1) goto L39
            java.lang.String r0 = "interface"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L39
            Rw0 r4 = p000.EnumC9616Rw0.f13533c
            goto L47
        L25:
            java.lang.String r0 = "all"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L39
            goto L45
        L2e:
            java.lang.String r0 = "system"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L39
            Rw0 r4 = p000.EnumC9616Rw0.f13532b
            goto L47
        L39:
            com.facebook.react.bridge.JSApplicationIllegalArgumentException r3 = new com.facebook.react.bridge.JSApplicationIllegalArgumentException
            java.lang.String r0 = "Unknown inset type "
            java.lang.String r4 = r0.concat(r4)
            r3.<init>(r4)
            throw r3
        L45:
            Rw0 r4 = p000.EnumC9616Rw0.f13531a
        L47:
            r3.setInsetType(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.safearea.SafeAreaViewManager.setInsetType(KK1, java.lang.String):void");
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(KK1 view, C11398iC1 props, InterfaceC13159t02 stateWrapper) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setStateWrapper(stateWrapper);
        return super.updateState((SafeAreaViewManager) view, props, stateWrapper);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public UK1 createShadowNodeInstance() {
        return new UK1();
    }
}
