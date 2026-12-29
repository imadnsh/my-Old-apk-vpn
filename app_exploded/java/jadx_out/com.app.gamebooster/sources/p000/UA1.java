package p000;

import android.app.Application;
import android.content.Context;
import com.facebook.hermes.reactexecutor.HermesExecutor;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.common.LifecycleState;
import com.facebook.soloader.SoLoader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class UA1 {

    /* renamed from: b */
    public static final /* synthetic */ int f15268b = 0;

    /* renamed from: a */
    public final Application f15269a;
    private C12207nA1 mReactInstanceManager;

    static {
        YM0[] ym0Arr = YM0.f18507a;
    }

    public UA1(Application application) {
        this.f15269a = application;
    }

    /* renamed from: a */
    public final synchronized C12207nA1 m7287a() {
        try {
            if (this.mReactInstanceManager == null) {
                ReactMarker.logMarker(ReactMarkerConstants.INIT_REACT_RUNTIME_START);
                ReactMarker.logMarker(ReactMarkerConstants.GET_REACT_INSTANCE_MANAGER_START);
                this.mReactInstanceManager = createReactInstanceManager();
                ReactMarker.logMarker(ReactMarkerConstants.GET_REACT_INSTANCE_MANAGER_END);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mReactInstanceManager;
    }

    /* renamed from: b */
    public boolean mo7288b() {
        return true;
    }

    /* renamed from: c */
    public TA1 mo7289c() {
        return new TA1(0);
    }

    public C12207nA1 createReactInstanceManager() {
        C9968Yj0 c9968Yj0;
        ReactMarker.logMarker(ReactMarkerConstants.BUILD_REACT_INSTANCE_MANAGER_START);
        C12370oA1 baseReactInstanceManagerBuilder = getBaseReactInstanceManagerBuilder();
        ReactMarker.logMarker(ReactMarkerConstants.BUILD_REACT_INSTANCE_MANAGER_END);
        Application application = baseReactInstanceManagerBuilder.f53800e;
        if (application == null) {
            throw new IllegalStateException("Application property has not been set with this builder");
        }
        if (baseReactInstanceManagerBuilder.f53804i == LifecycleState.f26755c) {
            throw new IllegalStateException("Activity needs to be set if initial lifecycle state is resumed");
        }
        if (!baseReactInstanceManagerBuilder.f53801f && baseReactInstanceManagerBuilder.f53797b == null && baseReactInstanceManagerBuilder.f53798c == null) {
            throw new IllegalStateException("JS Bundle File or Asset URL has to be provided when dev support is disabled");
        }
        if (baseReactInstanceManagerBuilder.f53799d == null && baseReactInstanceManagerBuilder.f53797b == null && baseReactInstanceManagerBuilder.f53798c == null) {
            throw new IllegalStateException("Either MainModulePath or JS Bundle File needs to be provided");
        }
        String packageName = application.getPackageName();
        V81.m7576k();
        String str = baseReactInstanceManagerBuilder.f53797b;
        JavaScriptExecutorFactory javaScriptExecutorFactory = baseReactInstanceManagerBuilder.f53806k;
        if (javaScriptExecutorFactory == null) {
            AbstractC10379bz0.m10862n(packageName);
            Context applicationContext = application.getApplicationContext();
            AbstractC10379bz0.m10864p(applicationContext, "getApplicationContext(...)");
            String str2 = C12207nA1.f52970A;
            try {
                SoLoader.m16269f(0, applicationContext);
                try {
                    C9914Xj0 c9914Xj0 = HermesExecutor.f26730a;
                    if (HermesExecutor.f26731b == null) {
                        SoLoader.m16276m("hermes");
                        SoLoader.m16276m("hermes_executor");
                        HermesExecutor.f26731b = "Release";
                    }
                    c9968Yj0 = new C9968Yj0();
                } catch (UnsatisfiedLinkError unused) {
                    AbstractC13498v50.m35062h(C12370oA1.f53795t, "Unable to load Hermes. Your application is not built correctly and will fail to execute");
                    c9968Yj0 = null;
                }
                javaScriptExecutorFactory = c9968Yj0;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        JSBundleLoader jSBundleLoader = baseReactInstanceManagerBuilder.f53798c;
        if (jSBundleLoader == null && str != null) {
            jSBundleLoader = JSBundleLoader.INSTANCE.createAssetLoader(application, str, false);
        }
        JSBundleLoader jSBundleLoader2 = jSBundleLoader;
        String str3 = baseReactInstanceManagerBuilder.f53799d;
        ArrayList arrayList = baseReactInstanceManagerBuilder.f53796a;
        boolean z = baseReactInstanceManagerBuilder.f53801f;
        InterfaceC0697KS interfaceC0697KS = baseReactInstanceManagerBuilder.f53802g;
        if (interfaceC0697KS == null) {
            interfaceC0697KS = new C0959ON();
        }
        InterfaceC0697KS interfaceC0697KS2 = interfaceC0697KS;
        boolean z2 = baseReactInstanceManagerBuilder.f53803h;
        LifecycleState lifecycleState = baseReactInstanceManagerBuilder.f53804i;
        if (lifecycleState != null) {
            return new C12207nA1(application, javaScriptExecutorFactory, jSBundleLoader2, str3, arrayList, z, interfaceC0697KS2, z2, lifecycleState, baseReactInstanceManagerBuilder.f53805j, baseReactInstanceManagerBuilder.f53807l, baseReactInstanceManagerBuilder.f53808m, baseReactInstanceManagerBuilder.f53809n, baseReactInstanceManagerBuilder.f53810o, baseReactInstanceManagerBuilder.f53811p, baseReactInstanceManagerBuilder.f53812q, baseReactInstanceManagerBuilder.f53813r, baseReactInstanceManagerBuilder.f53814s);
        }
        throw new IllegalStateException("Initial lifecycle state was not set");
    }

    /* renamed from: d */
    public abstract boolean mo7290d();

    /* renamed from: e */
    public final synchronized boolean m7291e() {
        return this.mReactInstanceManager != null;
    }

    public final Application getApplication() {
        return this.f15269a;
    }

    public C12370oA1 getBaseReactInstanceManagerBuilder() {
        String str = C12207nA1.f52970A;
        C12370oA1 c12370oA1 = new C12370oA1();
        Application application = this.f15269a;
        AbstractC10379bz0.m10865q(application, "application");
        c12370oA1.f53800e = application;
        String jSMainModuleName = getJSMainModuleName();
        AbstractC10379bz0.m10865q(jSMainModuleName, "jsMainModulePath");
        c12370oA1.f53799d = jSMainModuleName;
        c12370oA1.f53801f = mo7290d();
        c12370oA1.f53802g = getDevSupportManagerFactory();
        c12370oA1.f53812q = getDevLoadingViewManager();
        c12370oA1.f53803h = mo7288b();
        c12370oA1.f53811p = mo7289c();
        c12370oA1.f53805j = getJSExceptionHandler();
        getRedBoxHandler();
        c12370oA1.f53806k = getJavaScriptExecutorFactory();
        c12370oA1.f53809n = getUIManagerProvider();
        c12370oA1.f53804i = LifecycleState.f26753a;
        c12370oA1.f53810o = getReactPackageTurboModuleManagerDelegateBuilder();
        c12370oA1.f53813r = getChoreographerProvider();
        c12370oA1.f53814s = getPausedInDebuggerOverlayManager();
        for (InterfaceC12047mB1 interfaceC12047mB1 : getPackages()) {
            AbstractC10379bz0.m10865q(interfaceC12047mB1, "reactPackage");
            c12370oA1.f53796a.add(interfaceC12047mB1);
        }
        String jSBundleFile = getJSBundleFile();
        if (jSBundleFile == null) {
            String bundleAssetName = getBundleAssetName();
            R81.m6236m(bundleAssetName);
            c12370oA1.f53797b = "assets://".concat(bundleAssetName);
            c12370oA1.f53798c = null;
            return c12370oA1;
        }
        if (E12.m1735v0(jSBundleFile, "assets://", false)) {
            c12370oA1.f53797b = jSBundleFile;
            c12370oA1.f53798c = null;
            return c12370oA1;
        }
        JSBundleLoader createFileLoader = JSBundleLoader.INSTANCE.createFileLoader(jSBundleFile);
        AbstractC10379bz0.m10865q(createFileLoader, "jsBundleLoader");
        c12370oA1.f53798c = createFileLoader;
        c12370oA1.f53797b = null;
        return c12370oA1;
    }

    public String getBundleAssetName() {
        return "index.android.bundle";
    }

    public InterfaceC8536yw getChoreographerProvider() {
        return null;
    }

    public InterfaceC7959qS getDevLoadingViewManager() {
        return null;
    }

    public InterfaceC0697KS getDevSupportManagerFactory() {
        return null;
    }

    public String getJSBundleFile() {
        return null;
    }

    public JSExceptionHandler getJSExceptionHandler() {
        return null;
    }

    public String getJSMainModuleName() {
        return "index.android";
    }

    public JavaScriptExecutorFactory getJavaScriptExecutorFactory() {
        return null;
    }

    public abstract List<InterfaceC12047mB1> getPackages();

    public InterfaceC9705Tm1 getPausedInDebuggerOverlayManager() {
        return null;
    }

    public AbstractC12702qB1 getReactPackageTurboModuleManagerDelegateBuilder() {
        return null;
    }

    public SE1 getRedBoxHandler() {
        return null;
    }

    public UIManagerProvider getUIManagerProvider() {
        return new SA1();
    }
}
