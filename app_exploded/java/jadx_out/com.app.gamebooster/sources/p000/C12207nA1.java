package p000;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import android.view.ViewGroup;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BridgeReactContext;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.CatalystInstanceImpl;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JSExceptionHandler;
import com.facebook.react.bridge.JavaScriptExecutor;
import com.facebook.react.bridge.JavaScriptExecutorFactory;
import com.facebook.react.bridge.ModuleHolder;
import com.facebook.react.bridge.NativeModuleRegistry;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactCxxErrorHandler;
import com.facebook.react.bridge.ReactInstanceManagerInspectorTarget;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerProvider;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.bridge.queue.ReactQueueConfigurationSpec;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.internal.turbomodule.core.TurboModuleManager;
import com.facebook.react.modules.appregistry.AppRegistry;
import com.facebook.soloader.SoLoader;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: nA1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12207nA1 {

    /* renamed from: A */
    public static final String f52970A;

    /* renamed from: b */
    public volatile LifecycleState f52972b;

    /* renamed from: c */
    public C11197gz2 f52973c;

    /* renamed from: d */
    public volatile Thread f52974d;

    /* renamed from: e */
    public final JavaScriptExecutorFactory f52975e;

    /* renamed from: f */
    public final JSBundleLoader f52976f;

    /* renamed from: g */
    public final String f52977g;

    /* renamed from: h */
    public final ArrayList f52978h;

    /* renamed from: i */
    public final InterfaceC0096BS f52979i;

    /* renamed from: j */
    public final boolean f52980j;

    /* renamed from: k */
    public final boolean f52981k;

    /* renamed from: m */
    public volatile BridgeReactContext f52983m;

    /* renamed from: n */
    public final Context f52984n;

    /* renamed from: o */
    public InterfaceC7955qO f52985o;

    /* renamed from: p */
    public Activity f52986p;

    /* renamed from: q */
    public ReactInstanceManagerInspectorTarget f52987q;

    /* renamed from: u */
    public final ComponentCallbacks2C0209D9 f52991u;

    /* renamed from: v */
    public final JSExceptionHandler f52992v;

    /* renamed from: w */
    public final UIManagerProvider f52993w;

    /* renamed from: x */
    public final AbstractC12702qB1 f52994x;

    /* renamed from: y */
    public ArrayList f52995y;

    /* renamed from: a */
    public final Set f52971a = Collections.synchronizedSet(new HashSet());

    /* renamed from: l */
    public final Object f52982l = new Object();

    /* renamed from: r */
    public final List f52988r = Collections.synchronizedList(new ArrayList());

    /* renamed from: s */
    public volatile boolean f52989s = false;

    /* renamed from: t */
    public volatile Boolean f52990t = Boolean.FALSE;

    /* renamed from: z */
    public final boolean f52996z = true;

    static {
        YM0[] ym0Arr = YM0.f18507a;
        f52970A = C12207nA1.class.getSimpleName();
    }

    public C12207nA1(Application application, JavaScriptExecutorFactory javaScriptExecutorFactory, JSBundleLoader jSBundleLoader, String str, List list, boolean z, InterfaceC0697KS interfaceC0697KS, boolean z2, LifecycleState lifecycleState, JSExceptionHandler jSExceptionHandler, int i, int i2, UIManagerProvider uIManagerProvider, AbstractC12702qB1 abstractC12702qB1, TA1 ta1, InterfaceC7959qS interfaceC7959qS, InterfaceC8536yw interfaceC8536yw, InterfaceC9705Tm1 interfaceC9705Tm1) {
        InterfaceC0096BS c10029Zm1;
        AbstractC13498v50.m35056b(f52970A, "ReactInstanceManager.ctor()");
        try {
            SoLoader.m16269f(0, application);
            AbstractC1676ZI.m8905E(application);
            this.f52984n = application;
            Method method = null;
            this.f52986p = null;
            this.f52985o = null;
            this.f52975e = javaScriptExecutorFactory;
            this.f52976f = jSBundleLoader;
            this.f52977g = str;
            this.f52978h = new ArrayList();
            this.f52980j = z;
            this.f52981k = z2;
            AbstractC13263th0.m34717h("ReactInstanceManager.initDevSupportManager");
            C14084yj1 c14084yj1 = new C14084yj1(this);
            if (z) {
                try {
                    Object newInstance = Class.forName("com.facebook.react.devsupport.BridgeDevSupportManager").getConstructor(Context.class, InterfaceC11392iA1.class, String.class, Boolean.TYPE, SE1.class, C0495HS.class, Integer.TYPE, Map.class, TA1.class, InterfaceC7959qS.class, InterfaceC9705Tm1.class).newInstance(application, c14084yj1, str, Boolean.TRUE, null, null, Integer.valueOf(i), null, ta1, interfaceC7959qS, interfaceC9705Tm1);
                    AbstractC10379bz0.m10863o(newInstance, "null cannot be cast to non-null type com.facebook.react.devsupport.interfaces.DevSupportManager");
                    c10029Zm1 = (InterfaceC0096BS) newInstance;
                } catch (Exception unused) {
                    c10029Zm1 = new C10029Zm1(application);
                }
            } else {
                c10029Zm1 = new C13040sG1();
            }
            this.f52979i = c10029Zm1;
            Trace.endSection();
            this.f52972b = lifecycleState;
            this.f52991u = new ComponentCallbacks2C0209D9(application);
            this.f52992v = jSExceptionHandler;
            this.f52994x = abstractC12702qB1;
            synchronized (this.f52978h) {
                try {
                    AbstractC10379bz0.m10865q(AbstractC11196gz1.f45972a, "tag");
                    this.f52978h.add(new C1605YF(this, new C11718kA1(this), i2));
                    if (this.f52980j) {
                        this.f52978h.add(new C1947bM());
                    }
                    this.f52978h.addAll(list);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f52993w = uIManagerProvider;
            InterfaceC8536yw interfaceC8536yw2 = interfaceC8536yw != null ? interfaceC8536yw : U81.f15233c;
            if (C9999Yy1.f18936f == null) {
                C9999Yy1.f18936f = new C9999Yy1(interfaceC8536yw2);
            }
            if (this.f52980j) {
                c10029Zm1.mo618q();
            }
            try {
                method = C12207nA1.class.getMethod("g", Exception.class);
            } catch (NoSuchMethodException e) {
                AbstractC13498v50.m35063i("ReactInstanceHolder", "Failed to set cxx error handler function", e);
            }
            ReactCxxErrorHandler.setHandleErrorFunc(this, method);
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* renamed from: d */
    public static void m32597d(AB1 ab1, ReactContext reactContext) {
        AbstractC13498v50.m35056b("ReactNative", "ReactInstanceManager.detachRootViewFromInstance()");
        UiThreadUtil.assertOnUiThread();
        EB1 eb1 = (EB1) ab1;
        if (eb1.getState().compareAndSet(1, 0)) {
            int uIManagerType = eb1.getUIManagerType();
            if (uIManagerType == 2) {
                int rootViewTag = eb1.getRootViewTag();
                if (rootViewTag != -1) {
                    UIManager m4351G = LV1.m4351G(reactContext, uIManagerType);
                    if (m4351G != null) {
                        m4351G.stopSurface(rootViewTag);
                    } else {
                        AbstractC13498v50.m35073s("ReactNative", "Failed to stop surface, UIManager has already gone away");
                    }
                } else {
                    ReactSoftExceptionLogger.logSoftException(f52970A, new RuntimeException("detachRootViewFromInstance called with ReactRootView with invalid id"));
                }
            } else {
                ((AppRegistry) reactContext.getCatalystInstance().getJSModule(AppRegistry.class)).unmountApplicationComponentAtRootTag(eb1.getRootViewTag());
            }
            UiThreadUtil.assertOnUiThread();
            eb1.getState().compareAndSet(1, 0);
            ViewGroup rootViewGroup = eb1.getRootViewGroup();
            rootViewGroup.removeAllViews();
            rootViewGroup.setId(-1);
        }
    }

    /* renamed from: j */
    public static void m32598j(InterfaceC12047mB1 interfaceC12047mB1, C11054g61 c11054g61) {
        Iterable<ModuleHolder> c7755ni;
        new ArrayList().add("className: " + interfaceC12047mB1.getClass().getSimpleName().toString());
        AbstractC11621je0.m31682i("processPackage".concat(""));
        boolean z = interfaceC12047mB1 instanceof InterfaceC12210nB1;
        if (z) {
            ReactMarker.logMarker(ReactMarkerConstants.PROCESS_CORE_REACT_PACKAGE_START);
        }
        HashMap hashMap = c11054g61.f45379b;
        BridgeReactContext bridgeReactContext = c11054g61.f45378a;
        if (interfaceC12047mB1 instanceof AbstractC0515Hm) {
            c7755ni = ((AbstractC0515Hm) interfaceC12047mB1).getNativeModuleIterator$ReactAndroid_release(bridgeReactContext);
        } else {
            AbstractC13498v50.m35056b("ReactNative", interfaceC12047mB1.getClass().getSimpleName().concat(" is not a LazyReactPackage, falling back to old version."));
            c7755ni = new C7755ni(interfaceC12047mB1.createNativeModules(bridgeReactContext), 2);
        }
        for (ModuleHolder moduleHolder : c7755ni) {
            String name = moduleHolder.getName();
            ModuleHolder moduleHolder2 = (ModuleHolder) hashMap.get(name);
            if (moduleHolder2 != null && !moduleHolder.getCanOverrideExistingModule()) {
                throw new IllegalStateException(AbstractC0804Lz.m4594k("\nNative module ", name, " tried to override ", moduleHolder2.getClassName(), ".\n\nCheck the getPackages() method in MainApplication.java, it might be that module is being created twice.\nIf this was your intention, set canOverrideExistingModule=true. This error may also be present if the\npackage is present only once in getPackages() but is also automatically added later during build time\nby autolinking. Try removing the existing entry and rebuild.\n").toString());
            }
            hashMap.put(name, moduleHolder);
        }
        if (z) {
            ReactMarker.logMarker(ReactMarkerConstants.PROCESS_CORE_REACT_PACKAGE_END);
        }
        Trace.endSection();
    }

    /* renamed from: a */
    public final void m32599a(EB1 eb1) {
        UiThreadUtil.assertOnUiThread();
        synchronized (this.f52971a) {
            try {
                if (this.f52971a.add(eb1)) {
                    UiThreadUtil.assertOnUiThread();
                    eb1.getState().compareAndSet(1, 0);
                    ViewGroup rootViewGroup = eb1.getRootViewGroup();
                    rootViewGroup.removeAllViews();
                    rootViewGroup.setId(-1);
                } else {
                    AbstractC13498v50.m35062h("ReactNative", "ReactRoot was attached multiple times");
                }
                ReactContext m32602e = m32602e();
                if (this.f52974d == null && m32602e != null) {
                    m32600b(eb1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public final void m32600b(AB1 ab1) {
        int addRootView;
        AbstractC13498v50.m35056b("ReactNative", "ReactInstanceManager.attachRootViewToInstance()");
        EB1 eb1 = (EB1) ab1;
        if (eb1.getState().compareAndSet(0, 1)) {
            AbstractC13263th0.m34717h("attachRootViewToInstance");
            UIManager m4351G = LV1.m4351G(this.f52983m, eb1.getUIManagerType());
            if (m4351G == null) {
                throw new IllegalStateException("Unable to attach a rootView to ReactInstance when UIManager is not properly initialized.");
            }
            Bundle appProperties = eb1.getAppProperties();
            if (eb1.getUIManagerType() == 2) {
                addRootView = m4351G.startSurface(eb1.getRootViewGroup(), eb1.getJSModuleName(), appProperties == null ? new WritableNativeMap() : Arguments.fromBundle(appProperties), eb1.getWidthMeasureSpec(), eb1.getHeightMeasureSpec());
                eb1.setShouldLogContentAppeared(true);
            } else {
                addRootView = m4351G.addRootView(eb1.getRootViewGroup(), appProperties == null ? new WritableNativeMap() : Arguments.fromBundle(appProperties));
                eb1.setRootViewTag(addRootView);
                eb1.m1812k();
            }
            AbstractC13263th0.m34716g("pre_rootView.onAttachedToReactInstance", addRootView);
            UiThreadUtil.runOnUiThread(new RunnableC0042Ae(addRootView, eb1, 10));
            Trace.endSection();
        }
    }

    /* renamed from: c */
    public final BridgeReactContext m32601c(JavaScriptExecutor javaScriptExecutor, JSBundleLoader jSBundleLoader) {
        UIManager createUIManager;
        AbstractC12702qB1 abstractC12702qB1;
        AbstractC13498v50.m35056b("ReactNative", "ReactInstanceManager.createReactContext()");
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_REACT_CONTEXT_START, javaScriptExecutor.getName());
        BridgeReactContext bridgeReactContext = new BridgeReactContext(this.f52984n);
        JSExceptionHandler jSExceptionHandler = this.f52992v;
        if (jSExceptionHandler == null) {
            jSExceptionHandler = this.f52979i;
        }
        bridgeReactContext.setJSExceptionHandler(jSExceptionHandler);
        ArrayList arrayList = this.f52978h;
        C11054g61 c11054g61 = new C11054g61(bridgeReactContext);
        ReactMarker.logMarker(ReactMarkerConstants.PROCESS_PACKAGES_START);
        synchronized (this.f52978h) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    InterfaceC12047mB1 interfaceC12047mB1 = (InterfaceC12047mB1) it.next();
                    AbstractC13263th0.m34717h("createAndProcessCustomReactPackage");
                    try {
                        m32598j(interfaceC12047mB1, c11054g61);
                        Trace.endSection();
                    } finally {
                        Trace.endSection();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ReactMarker.logMarker(ReactMarkerConstants.PROCESS_PACKAGES_END);
        ReactMarker.logMarker(ReactMarkerConstants.BUILD_NATIVE_MODULE_REGISTRY_START);
        AbstractC13263th0.m34717h("buildNativeModuleRegistry");
        try {
            NativeModuleRegistry nativeModuleRegistry = new NativeModuleRegistry(c11054g61.f45378a, c11054g61.f45379b);
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.BUILD_NATIVE_MODULE_REGISTRY_END);
            CatalystInstanceImpl.Builder jSExceptionHandler2 = new CatalystInstanceImpl.Builder().setReactQueueConfigurationSpec(ReactQueueConfigurationSpec.createDefault()).setJSExecutor(javaScriptExecutor).setRegistry(nativeModuleRegistry).setJSBundleLoader(jSBundleLoader).setJSExceptionHandler(jSExceptionHandler);
            if (this.f52987q == null && InspectorFlags.getFuseboxEnabled()) {
                C12044mA1 c12044mA1 = new C12044mA1();
                c12044mA1.f52167a = new WeakReference(this);
                this.f52987q = new ReactInstanceManagerInspectorTarget(c12044mA1);
            }
            CatalystInstanceImpl.Builder inspectorTarget = jSExceptionHandler2.setInspectorTarget(this.f52987q);
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_CATALYST_INSTANCE_START);
            AbstractC13263th0.m34717h("createCatalystInstance");
            try {
                CatalystInstanceImpl build = inspectorTarget.build();
                Trace.endSection();
                ReactMarker.logMarker(ReactMarkerConstants.CREATE_CATALYST_INSTANCE_END);
                bridgeReactContext.initializeWithInstance(build);
                build.getRuntimeScheduler();
                if (((JA1) AbstractC1676ZI.f19141f).useTurboModules() && (abstractC12702qB1 = this.f52994x) != null) {
                    ArrayList arrayList2 = this.f52978h;
                    AbstractC10379bz0.m10865q(arrayList2, "packages");
                    abstractC12702qB1.f55388a = AbstractC8207tz.m34825u1(arrayList2);
                    abstractC12702qB1.f55389b = bridgeReactContext;
                    TurboModuleManager turboModuleManager = new TurboModuleManager(build.getRuntimeExecutor(), abstractC12702qB1.m33500a(), build.getJSCallInvokerHolder(), build.getNativeMethodCallInvokerHolder());
                    build.setTurboModuleRegistry(turboModuleManager);
                    Iterator<String> it2 = turboModuleManager.getEagerInitModuleNames().iterator();
                    while (it2.hasNext()) {
                        turboModuleManager.getModule(it2.next());
                    }
                }
                UIManagerProvider uIManagerProvider = this.f52993w;
                if (uIManagerProvider != null && (createUIManager = uIManagerProvider.createUIManager(bridgeReactContext)) != null) {
                    build.setFabricUIManager(createUIManager);
                    createUIManager.initialize();
                    build.setFabricUIManager(createUIManager);
                }
                ReactMarker.logMarker(ReactMarkerConstants.PRE_RUN_JS_BUNDLE_START);
                AbstractC13263th0.m34717h("runJSBundle");
                build.runJSBundle();
                return bridgeReactContext;
            } catch (Throwable th2) {
                Trace.endSection();
                ReactMarker.logMarker(ReactMarkerConstants.CREATE_CATALYST_INSTANCE_END);
                throw th2;
            }
        } catch (Throwable th3) {
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.BUILD_NATIVE_MODULE_REGISTRY_END);
            throw th3;
        }
    }

    /* renamed from: e */
    public final ReactContext m32602e() {
        BridgeReactContext bridgeReactContext;
        synchronized (this.f52982l) {
            bridgeReactContext = this.f52983m;
        }
        return bridgeReactContext;
    }

    /* renamed from: f */
    public final List m32603f(ReactApplicationContext reactApplicationContext) {
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_VIEW_MANAGERS_START);
        AbstractC13263th0.m34717h("createAllViewManagers");
        try {
            if (this.f52995y == null) {
                synchronized (this.f52978h) {
                    try {
                        if (this.f52995y == null) {
                            ArrayList arrayList = new ArrayList();
                            Iterator it = this.f52978h.iterator();
                            while (it.hasNext()) {
                                arrayList.addAll(((InterfaceC12047mB1) it.next()).createViewManagers(reactApplicationContext));
                            }
                            this.f52995y = arrayList;
                            Trace.endSection();
                            ReactMarker.logMarker(ReactMarkerConstants.CREATE_VIEW_MANAGERS_END);
                            return arrayList;
                        }
                    } finally {
                    }
                }
            }
            ArrayList arrayList2 = this.f52995y;
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_VIEW_MANAGERS_END);
            return arrayList2;
        } catch (Throwable th) {
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_VIEW_MANAGERS_END);
            throw th;
        }
    }

    /* renamed from: g */
    public void m32604g(Exception exc) {
        this.f52979i.handleException(exc);
    }

    /* renamed from: h */
    public final void m32605h() {
        UiThreadUtil.assertOnUiThread();
        InterfaceC7955qO interfaceC7955qO = this.f52985o;
        if (interfaceC7955qO != null) {
            interfaceC7955qO.mo6893a();
        }
    }

    /* renamed from: i */
    public final synchronized void m32606i(boolean z) {
        try {
            ReactContext m32602e = m32602e();
            if (m32602e != null) {
                if (!z) {
                    if (this.f52972b != LifecycleState.f26754b) {
                        if (this.f52972b == LifecycleState.f26753a) {
                        }
                    }
                }
                m32602e.onHostResume(this.f52986p);
            }
            this.f52972b = LifecycleState.f26755c;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: k */
    public final void m32607k() {
        InterfaceC0096BS interfaceC0096BS = this.f52979i;
        String str = f52970A;
        AbstractC13498v50.m35056b(str, "ReactInstanceManager.recreateReactContextInBackgroundInner()");
        C6505eZ c6505eZ = AbstractC11196gz1.f45972a;
        AbstractC10379bz0.m10865q(c6505eZ, "tag");
        UiThreadUtil.assertOnUiThread();
        if (this.f52980j && this.f52977g != null) {
            interfaceC0096BS.getClass();
            if (this.f52976f == null) {
                interfaceC0096BS.mo622u();
                return;
            } else {
                interfaceC0096BS.mo601B(new C0941O5(this, 25));
                return;
            }
        }
        AbstractC13498v50.m35056b(str, "ReactInstanceManager.recreateReactContextInBackgroundFromBundleLoader()");
        AbstractC10379bz0.m10865q(c6505eZ, "tag");
        JavaScriptExecutorFactory javaScriptExecutorFactory = this.f52975e;
        JSBundleLoader jSBundleLoader = this.f52976f;
        AbstractC13498v50.m35056b("ReactNative", "ReactInstanceManager.recreateReactContextInBackground()");
        UiThreadUtil.assertOnUiThread();
        C11197gz2 c11197gz2 = new C11197gz2(javaScriptExecutorFactory, jSBundleLoader);
        if (this.f52974d == null) {
            m32608l(c11197gz2);
        } else {
            this.f52973c = c11197gz2;
        }
    }

    /* renamed from: l */
    public final void m32608l(C11197gz2 c11197gz2) {
        AbstractC13498v50.m35056b("ReactNative", "ReactInstanceManager.runCreateReactContextOnNewThread()");
        UiThreadUtil.assertOnUiThread();
        ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGE_LOADING_START);
        synchronized (this.f52971a) {
            synchronized (this.f52982l) {
                try {
                    if (this.f52983m != null) {
                        m32610n(this.f52983m);
                        this.f52983m = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f52974d = new Thread(null, new RunnableC10383c01(22, this, c11197gz2), "create_react_context");
        ReactMarker.logMarker(ReactMarkerConstants.REACT_CONTEXT_THREAD_START);
        this.f52974d.start();
    }

    /* renamed from: m */
    public final void m32609m(BridgeReactContext bridgeReactContext) {
        AbstractC13498v50.m35056b("ReactNative", "ReactInstanceManager.setupReactContext()");
        ReactMarker.logMarker(ReactMarkerConstants.PRE_SETUP_REACT_CONTEXT_END);
        ReactMarker.logMarker(ReactMarkerConstants.SETUP_REACT_CONTEXT_START);
        AbstractC13263th0.m34717h("setupReactContext");
        synchronized (this.f52971a) {
            try {
                synchronized (this.f52982l) {
                    this.f52983m = bridgeReactContext;
                }
                CatalystInstance catalystInstance = bridgeReactContext.getCatalystInstance();
                R81.m6236m(catalystInstance);
                catalystInstance.initialize();
                this.f52979i.mo626y(bridgeReactContext);
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.f52991u.f2470b;
                if (!copyOnWriteArrayList.contains(catalystInstance)) {
                    copyOnWriteArrayList.add(catalystInstance);
                }
                ReactMarker.logMarker(ReactMarkerConstants.ATTACH_MEASURED_ROOT_VIEWS_START);
                Iterator it = this.f52971a.iterator();
                while (it.hasNext()) {
                    m32600b((AB1) it.next());
                }
                ReactMarker.logMarker(ReactMarkerConstants.ATTACH_MEASURED_ROOT_VIEWS_END);
            } catch (Throwable th) {
                throw th;
            }
        }
        UiThreadUtil.runOnUiThread(new RunnableC12808qs1(this, (InterfaceC11555jA1[]) this.f52988r.toArray(new InterfaceC11555jA1[this.f52988r.size()]), bridgeReactContext, 1));
        bridgeReactContext.runOnJSQueueThread(new RunnableC0399G6(9));
        bridgeReactContext.runOnNativeModulesQueueThread(new RunnableC0399G6(10));
        Trace.endSection();
        ReactMarker.logMarker(ReactMarkerConstants.SETUP_REACT_CONTEXT_END);
        ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGE_LOADING_END);
    }

    /* renamed from: n */
    public final void m32610n(BridgeReactContext bridgeReactContext) {
        AbstractC13498v50.m35056b("ReactNative", "ReactInstanceManager.tearDownReactContext()");
        UiThreadUtil.assertOnUiThread();
        if (this.f52972b == LifecycleState.f26755c) {
            bridgeReactContext.onHostPause();
        }
        synchronized (this.f52971a) {
            try {
                Iterator it = this.f52971a.iterator();
                while (it.hasNext()) {
                    m32597d((AB1) it.next(), bridgeReactContext);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ComponentCallbacks2C0209D9 componentCallbacks2C0209D9 = this.f52991u;
        CatalystInstance catalystInstance = bridgeReactContext.getCatalystInstance();
        componentCallbacks2C0209D9.getClass();
        AbstractC10379bz0.m10865q(catalystInstance, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        ((CopyOnWriteArrayList) componentCallbacks2C0209D9.f2470b).remove(catalystInstance);
        bridgeReactContext.destroy();
        this.f52979i.mo627z(bridgeReactContext);
    }
}
