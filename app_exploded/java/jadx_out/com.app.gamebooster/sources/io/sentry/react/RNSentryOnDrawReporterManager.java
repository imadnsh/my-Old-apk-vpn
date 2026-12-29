package io.sentry.react;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.SimpleViewManager;
import io.sentry.ILogger;
import io.sentry.android.core.C6926T;
import p000.InterfaceC13680wB1;
import p000.S92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class RNSentryOnDrawReporterManager extends SimpleViewManager<C7329h> {
    public static final String REACT_CLASS = "RNSentryOnDrawReporter";
    public static final String TTFD_PREFIX = "ttfd-";
    public static final String TTID_PREFIX = "ttid-";
    private final ReactApplicationContext mCallerContext;

    public RNSentryOnDrawReporterManager(ReactApplicationContext reactApplicationContext) {
        this.mCallerContext = reactApplicationContext;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @InterfaceC13680wB1(defaultBoolean = false, name = "fullDisplay")
    public void setFullDisplay(C7329h c7329h, boolean z) {
        c7329h.setFullDisplay(z);
    }

    @InterfaceC13680wB1(defaultBoolean = false, name = "initialDisplay")
    public void setInitialDisplay(C7329h c7329h, boolean z) {
        c7329h.setInitialDisplay(z);
    }

    @InterfaceC13680wB1(name = "parentSpanId")
    public void setParentSpanId(C7329h c7329h, String str) {
        c7329h.setParentSpanId(str);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public C7329h createViewInstance(S92 s92) {
        return new C7329h(this.mCallerContext, new C6926T((ILogger) new C6926T(1)));
    }
}
