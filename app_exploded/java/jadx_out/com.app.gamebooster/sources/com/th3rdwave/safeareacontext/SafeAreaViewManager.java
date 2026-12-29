package com.th3rdwave.safeareacontext;

import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.views.view.ReactViewManager;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C11398iC1;
import p000.InterfaceC13159t02;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.JK1;
import p000.PK1;
import p000.S92;
import p000.SK1;
import p000.TC1;
import p000.TK1;

@InterfaceC13840xA1(name = SafeAreaViewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u0012\u001a\u00020\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b!\u0010\"¨\u0006%"}, m32050d2 = {"Lcom/th3rdwave/safeareacontext/SafeAreaViewManager;", "Lcom/facebook/react/views/view/ReactViewManager;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "LS92;", "context", "LJK1;", "createViewInstance", "(LS92;)LJK1;", "LTK1;", "createShadowNodeInstance", "()LTK1;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", AdaptyUiEventListener.VIEW, C5126m4.a.f35779t, "LTi2;", "setMode", "(LJK1;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/ReadableMap;", "propList", "setEdges", "(LJK1;Lcom/facebook/react/bridge/ReadableMap;)V", "LTC1;", "LiC1;", "props", "Lt02;", "stateWrapper", "", "updateState", "(LTC1;LiC1;Lt02;)Ljava/lang/Object;", "Companion", "PK1", "react-native-safe-area-context_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SafeAreaViewManager extends ReactViewManager {
    public static final PK1 Companion = new PK1();
    public static final String REACT_CLASS = "RNCSafeAreaView";

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public Class<TK1> getShadowNodeClass() {
        return TK1.class;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
    
        if (r2 == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
    
        if (r3 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
    
        if (r7 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x001e, code lost:
    
        if (r0 == null) goto L8;
     */
    @p000.InterfaceC13680wB1(name = "edges")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setEdges(p000.JK1 r6, com.facebook.react.bridge.ReadableMap r7) {
        /*
            r5 = this;
            java.lang.String r0 = "view"
            p000.AbstractC10379bz0.m10865q(r6, r0)
            if (r7 == 0) goto L75
            java.lang.String r0 = "top"
            java.lang.String r0 = r7.getString(r0)
            java.lang.String r1 = "toUpperCase(...)"
            if (r0 == 0) goto L20
            java.util.Locale r2 = java.util.Locale.ROOT
            java.lang.String r0 = r0.toUpperCase(r2)
            p000.AbstractC10379bz0.m10864p(r0, r1)
            LK1 r0 = p000.LK1.valueOf(r0)
            if (r0 != 0) goto L22
        L20:
            LK1 r0 = p000.LK1.f8628a
        L22:
            java.lang.String r2 = "right"
            java.lang.String r2 = r7.getString(r2)
            if (r2 == 0) goto L39
            java.util.Locale r3 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toUpperCase(r3)
            p000.AbstractC10379bz0.m10864p(r2, r1)
            LK1 r2 = p000.LK1.valueOf(r2)
            if (r2 != 0) goto L3b
        L39:
            LK1 r2 = p000.LK1.f8628a
        L3b:
            java.lang.String r3 = "bottom"
            java.lang.String r3 = r7.getString(r3)
            if (r3 == 0) goto L52
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r3 = r3.toUpperCase(r4)
            p000.AbstractC10379bz0.m10864p(r3, r1)
            LK1 r3 = p000.LK1.valueOf(r3)
            if (r3 != 0) goto L54
        L52:
            LK1 r3 = p000.LK1.f8628a
        L54:
            java.lang.String r4 = "left"
            java.lang.String r7 = r7.getString(r4)
            if (r7 == 0) goto L6b
            java.util.Locale r4 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toUpperCase(r4)
            p000.AbstractC10379bz0.m10864p(r7, r1)
            LK1 r7 = p000.LK1.valueOf(r7)
            if (r7 != 0) goto L6d
        L6b:
            LK1 r7 = p000.LK1.f8628a
        L6d:
            MK1 r1 = new MK1
            r1.<init>(r0, r2, r3, r7)
            r6.setEdges(r1)
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.th3rdwave.safeareacontext.SafeAreaViewManager.setEdges(JK1, com.facebook.react.bridge.ReadableMap):void");
    }

    @InterfaceC13680wB1(name = C5126m4.a.f35779t)
    public final void setMode(JK1 view, String mode) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (AbstractC10379bz0.m10859k(mode, "padding")) {
            view.setMode(SK1.f13817a);
        } else if (AbstractC10379bz0.m10859k(mode, "margin")) {
            view.setMode(SK1.f13818b);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(TC1 view, C11398iC1 props, InterfaceC13159t02 stateWrapper) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        ((JK1) view).setStateWrapper(stateWrapper);
        return null;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public TK1 createShadowNodeInstance() {
        return new TK1();
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public JK1 createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        JK1 jk1 = new JK1(context);
        jk1.f7050a = SK1.f13817a;
        return jk1;
    }
}
