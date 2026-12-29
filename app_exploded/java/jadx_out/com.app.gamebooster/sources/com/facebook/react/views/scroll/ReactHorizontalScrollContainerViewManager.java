package com.facebook.react.views.scroll;

import android.view.View;
import com.facebook.react.views.view.ReactViewManager;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10351bp2;
import p000.AbstractC10379bz0;
import p000.C11398iC1;
import p000.C8705Az1;
import p000.C8759Bz1;
import p000.InterfaceC13159t02;
import p000.InterfaceC13840xA1;
import p000.S92;
import p000.TC1;

@InterfaceC13840xA1(name = ReactHorizontalScrollContainerViewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J3\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0012¨\u0006\u0015"}, m32050d2 = {"Lcom/facebook/react/views/scroll/ReactHorizontalScrollContainerViewManager;", "Lcom/facebook/react/views/view/ReactViewManager;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "", "reactTag", "LS92;", "context", "LiC1;", "initialProps", "Lt02;", "stateWrapper", "LTC1;", "createViewInstance", "(ILS92;LiC1;Lt02;)LTC1;", "(LS92;)LTC1;", "Companion", "Bz1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ReactHorizontalScrollContainerViewManager extends ReactViewManager {
    public static final C8759Bz1 Companion = new C8759Bz1();
    public static final String REACT_CLASS = "AndroidHorizontalScrollContentView";
    private static Integer uiManagerType;

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public TC1 createViewInstance(int reactTag, S92 context, C11398iC1 initialProps, InterfaceC13159t02 stateWrapper) {
        AbstractC10379bz0.m10865q(context, "context");
        if (uiManagerType == null) {
            uiManagerType = Integer.valueOf(AbstractC10351bp2.m10729a(reactTag));
            View createViewInstance = super.createViewInstance(reactTag, context, initialProps, stateWrapper);
            AbstractC10379bz0.m10864p(createViewInstance, "createViewInstance(...)");
            TC1 tc1 = (TC1) createViewInstance;
            uiManagerType = null;
            return tc1;
        }
        throw new IllegalStateException("Check failed.");
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public TC1 createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        Integer num = uiManagerType;
        if (num == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (num.intValue() == 2) {
            return new TC1(context);
        }
        return new C8705Az1(context);
    }
}
