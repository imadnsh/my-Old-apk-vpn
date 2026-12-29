package com.facebook.react.runtime;

import android.content.res.AssetManager;
import android.os.Trace;
import android.view.ViewGroup;
import com.facebook.jni.HybridData;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.bridge.RuntimeScheduler;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.queue.MessageQueueThread;
import com.facebook.react.bridge.queue.MessageQueueThreadSpec;
import com.facebook.react.bridge.queue.ReactQueueConfigurationImpl;
import com.facebook.react.bridge.queue.ReactQueueConfigurationSpec;
import com.facebook.react.defaults.DefaultTurboModuleManagerDelegate;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.FabricUIManagerBinding;
import com.facebook.react.fabric.SurfaceHandlerBinding;
import com.facebook.react.fabric.events.EventBeatManager;
import com.facebook.react.interfaces.exceptionmanager.ReactJsExceptionHandler;
import com.facebook.react.internal.turbomodule.core.TurboModuleManager;
import com.facebook.react.modules.core.JavaTimerManager;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.hermes.HermesInstance;
import com.facebook.react.turbomodule.core.CallInvokerHolderImpl;
import com.facebook.react.turbomodule.core.NativeMethodCallInvokerHolderImpl;
import com.facebook.react.uimanager.ComponentNameResolverBinding;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.UIConstantsProviderBinding;
import com.facebook.soloader.SoLoader;
import com.ironsource.C5087k6;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import p000.AbstractC10216az0;
import p000.AbstractC10379bz0;
import p000.AbstractC12702qB1;
import p000.AbstractC13263th0;
import p000.AbstractC13498v50;
import p000.AbstractC1676ZI;
import p000.AbstractC8207tz;
import p000.C10903fA1;
import p000.C11066gA1;
import p000.C11229hA1;
import p000.C11887lC1;
import p000.C12088mV0;
import p000.C1320Ts;
import p000.C1673ZF;
import p000.C1947bM;
import p000.C8127sq;
import p000.C9428Oj0;
import p000.C9461Oz1;
import p000.C9999Yy1;
import p000.ComponentCallbacks2C10185ao2;
import p000.EnumC9945Xy1;
import p000.G40;
import p000.InterfaceC0096BS;
import p000.InterfaceC7539kV;
import p000.InterfaceC7955qO;
import p000.JA1;
import p000.Ow2;
import p000.U81;

@InterfaceC7539kV
@Metadata(m32049d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001:\u0003DEFJ\u0010\u0010\u0003\u001a\u00020\u0002H\u0086 ¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0086 ¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0086 ¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\rH\u0087 ¢\u0006\u0004\b\u0010\u0010\u0011J\\\u0010$\u001a\u00020#2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0083 ¢\u0006\u0004\b$\u0010%J \u0010(\u001a\u00020\r2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020\bH\u0082 ¢\u0006\u0004\b(\u0010)J \u0010-\u001a\u00020\r2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\bH\u0082 ¢\u0006\u0004\b-\u0010.J\u0010\u00100\u001a\u00020/H\u0082 ¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0005H\u0082 ¢\u0006\u0004\b2\u0010\u0007J\u0010\u00104\u001a\u000203H\u0082 ¢\u0006\u0004\b4\u00105J\u0010\u00107\u001a\u000206H\u0082 ¢\u0006\u0004\b7\u00108J \u0010<\u001a\u00020\r2\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020\bH\u0082 ¢\u0006\u0004\b<\u0010=J\u0018\u0010?\u001a\u00020\r2\u0006\u0010>\u001a\u000209H\u0082 ¢\u0006\u0004\b?\u0010@R\u001a\u0010A\u001a\u00020#8\u0002X\u0083\u0004¢\u0006\f\n\u0004\bA\u0010B\u0012\u0004\bC\u0010\u0011¨\u0006G"}, m32050d2 = {"Lcom/facebook/react/runtime/ReactInstance;", "", "Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;", "getJSCallInvokerHolder", "()Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;", "Lcom/facebook/react/bridge/RuntimeExecutor;", "getBufferedRuntimeExecutor", "()Lcom/facebook/react/bridge/RuntimeExecutor;", "", "moduleName", "methodName", "Lcom/facebook/react/bridge/NativeArray;", "args", "LTi2;", "callFunctionOnModule", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/NativeArray;)V", "unregisterFromInspector", "()V", "Lcom/facebook/react/runtime/JSRuntimeFactory;", "jsRuntimeFactory", "Lcom/facebook/react/bridge/queue/MessageQueueThread;", "jsMessageQueueThread", "nativeModulesMessageQueueThread", "Lcom/facebook/react/modules/core/JavaTimerManager;", "timerManager", "Lcom/facebook/react/runtime/JSTimerExecutor;", "jsTimerExecutor", "Lcom/facebook/react/interfaces/exceptionmanager/ReactJsExceptionHandler;", "jReactExceptionsManager", "Lcom/facebook/react/runtime/BindingsInstaller;", "jBindingsInstaller", "", "isProfiling", "Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "reactHostInspectorTarget", "Lcom/facebook/jni/HybridData;", "initHybrid", "(Lcom/facebook/react/runtime/JSRuntimeFactory;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/bridge/queue/MessageQueueThread;Lcom/facebook/react/modules/core/JavaTimerManager;Lcom/facebook/react/runtime/JSTimerExecutor;Lcom/facebook/react/interfaces/exceptionmanager/ReactJsExceptionHandler;Lcom/facebook/react/runtime/BindingsInstaller;ZLcom/facebook/react/runtime/ReactHostInspectorTarget;)Lcom/facebook/jni/HybridData;", C5087k6.c.f35393b, "sourceURL", "loadJSBundleFromFile", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/res/AssetManager;", "assetManager", "assetURL", "loadJSBundleFromAssets", "(Landroid/content/res/AssetManager;Ljava/lang/String;)V", "Lcom/facebook/react/turbomodule/core/NativeMethodCallInvokerHolderImpl;", "getNativeMethodCallInvokerHolder", "()Lcom/facebook/react/turbomodule/core/NativeMethodCallInvokerHolderImpl;", "getUnbufferedRuntimeExecutor", "Lcom/facebook/react/bridge/RuntimeScheduler;", "getRuntimeScheduler", "()Lcom/facebook/react/bridge/RuntimeScheduler;", "", "getJavaScriptContext", "()J", "", "segmentId", "segmentPath", "registerSegmentNative", "(ILjava/lang/String;)V", "pressureLevel", "handleMemoryPressureJs", "(I)V", "mHybridData", "Lcom/facebook/jni/HybridData;", "getMHybridData$annotations", "hA1", "Ts", "gA1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ReactInstance {

    /* renamed from: h */
    public static final C11066gA1 f26829h = new C11066gA1();

    /* renamed from: a */
    public final C8127sq f26830a;

    /* renamed from: b */
    public final TurboModuleManager f26831b;

    /* renamed from: c */
    public final JavaTimerManager f26832c;

    /* renamed from: d */
    public final C1320Ts f26833d;

    /* renamed from: e */
    public final ReactQueueConfigurationImpl f26834e;

    /* renamed from: f */
    public final FabricUIManager f26835f;

    /* renamed from: g */
    public final JavaScriptContextHolder f26836g;

    @InterfaceC7539kV
    private final HybridData mHybridData;

    static {
        SoLoader.m16276m("rninstance");
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [Sz1] */
    public ReactInstance(C8127sq c8127sq, G40 g40, ComponentFactory componentFactory, InterfaceC0096BS interfaceC0096BS, C9461Oz1 c9461Oz1, boolean z, ReactHostInspectorTarget reactHostInspectorTarget) {
        AbstractC10379bz0.m10865q(g40, "delegate");
        AbstractC10379bz0.m10865q(componentFactory, "componentFactory");
        AbstractC10379bz0.m10865q(interfaceC0096BS, "devSupportManager");
        this.f26830a = c8127sq;
        AbstractC13263th0.m34717h("ReactInstance.initialize");
        MessageQueueThreadSpec.Companion companion = MessageQueueThreadSpec.INSTANCE;
        ReactQueueConfigurationImpl create = ReactQueueConfigurationImpl.INSTANCE.create(new ReactQueueConfigurationSpec(companion.newBackgroundThreadSpec("v_native"), companion.newBackgroundThreadSpec("v_js")), c9461Oz1);
        this.f26834e = create;
        AbstractC13498v50.m35056b("ReactInstance", "Calling initializeMessageQueueThreads()");
        c8127sq.initializeMessageQueueThreads(create);
        MessageQueueThread jSQueueThread = create.getJSQueueThread();
        MessageQueueThread nativeModulesQueueThread = create.getNativeModulesQueueThread();
        U81 u81 = U81.f15233c;
        if (C9999Yy1.f18936f == null) {
            C9999Yy1.f18936f = new C9999Yy1(u81);
        }
        interfaceC0096BS.mo618q();
        JSTimerExecutor m29740a = C11066gA1.m29740a();
        C9999Yy1 c9999Yy1 = C9999Yy1.f18936f;
        if (c9999Yy1 == null) {
            throw new IllegalStateException("ReactChoreographer needs to be initialized.");
        }
        JavaTimerManager javaTimerManager = new JavaTimerManager(c8127sq, m29740a, c9999Yy1, interfaceC0096BS);
        this.f26832c = javaTimerManager;
        this.mHybridData = initHybrid(new HermesInstance(HermesInstance.initHybrid(false)), jSQueueThread, nativeModulesQueueThread, javaTimerManager, m29740a, new C11229hA1(this, c9461Oz1), null, InspectorFlags.getIsProfilingBuild(), reactHostInspectorTarget);
        this.f26836g = new JavaScriptContextHolder(getJavaScriptContext());
        AbstractC13263th0.m34717h("ReactInstance.initialize#initTurboModules");
        ArrayList arrayList = new ArrayList();
        final ReactHostImpl reactHostImpl = c8127sq.f57264a;
        arrayList.add(new C1673ZF(reactHostImpl.f26810h, new InterfaceC7955qO() { // from class: Sz1
            @Override // p000.InterfaceC7955qO
            /* renamed from: a */
            public final void mo6893a() {
                AtomicInteger atomicInteger = ReactHostImpl.f26802A;
                UiThreadUtil.assertOnUiThread();
                InterfaceC7955qO interfaceC7955qO = ReactHostImpl.this.f26822t;
                if (interfaceC7955qO != null) {
                    interfaceC7955qO.mo6893a();
                }
            }
        }));
        if (z) {
            arrayList.add(new C1947bM());
        }
        arrayList.addAll(g40.f4764b.getPackages());
        AbstractC12702qB1 abstractC12702qB1 = g40.f4765c;
        abstractC12702qB1.getClass();
        abstractC12702qB1.f55388a = AbstractC8207tz.m34825u1(arrayList);
        abstractC12702qB1.f55389b = c8127sq;
        DefaultTurboModuleManagerDelegate m33500a = abstractC12702qB1.m33500a();
        RuntimeExecutor unbufferedRuntimeExecutor = getUnbufferedRuntimeExecutor();
        this.f26831b = new TurboModuleManager(unbufferedRuntimeExecutor, m33500a, getJSCallInvokerHolder(), getNativeMethodCallInvokerHolder());
        Trace.endSection();
        AbstractC13263th0.m34717h("ReactInstance.initialize#initFabric");
        C1320Ts c1320Ts = new C1320Ts(arrayList, c8127sq);
        this.f26833d = c1320Ts;
        ComponentNameResolverBinding.install(unbufferedRuntimeExecutor, new Ow2(this));
        if (((JA1) AbstractC1676ZI.f19141f).useNativeViewConfigsInBridgelessMode()) {
            HashMap hashMap = new HashMap();
            UIConstantsProviderBinding.install(unbufferedRuntimeExecutor, new C12088mV0(26), new C10903fA1(this, hashMap), new C10903fA1(this, hashMap));
        }
        EventBeatManager eventBeatManager = new EventBeatManager();
        FabricUIManager fabricUIManager = new FabricUIManager(c8127sq, new ComponentCallbacks2C10185ao2(c1320Ts), eventBeatManager);
        this.f26835f = fabricUIManager;
        AbstractC1676ZI.m8905E(c8127sq);
        new FabricUIManagerBinding().register(getBufferedRuntimeExecutor(), getRuntimeScheduler(), fabricUIManager, eventBeatManager, componentFactory);
        fabricUIManager.initialize();
        Trace.endSection();
        Trace.endSection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @InterfaceC7539kV
    public static final native JSTimerExecutor createJSTimerExecutor();

    private final native long getJavaScriptContext();

    private final native NativeMethodCallInvokerHolderImpl getNativeMethodCallInvokerHolder();

    private final native RuntimeScheduler getRuntimeScheduler();

    private final native RuntimeExecutor getUnbufferedRuntimeExecutor();

    private final native void handleMemoryPressureJs(int pressureLevel);

    @InterfaceC7539kV
    private final native HybridData initHybrid(JSRuntimeFactory jsRuntimeFactory, MessageQueueThread jsMessageQueueThread, MessageQueueThread nativeModulesMessageQueueThread, JavaTimerManager timerManager, JSTimerExecutor jsTimerExecutor, ReactJsExceptionHandler jReactExceptionsManager, BindingsInstaller jBindingsInstaller, boolean isProfiling, ReactHostInspectorTarget reactHostInspectorTarget);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loadJSBundleFromAssets(AssetManager assetManager, String assetURL);

    /* JADX INFO: Access modifiers changed from: private */
    public final native void loadJSBundleFromFile(String fileName, String sourceURL);

    private final native void registerSegmentNative(int segmentId, String segmentPath);

    public final native void callFunctionOnModule(String moduleName, String methodName, NativeArray args);

    /* renamed from: d */
    public final void m16236d() {
        AbstractC13498v50.m35056b("ReactInstance", "ReactInstance.destroy() is called.");
        this.f26834e.destroy();
        this.f26831b.invalidate();
        this.f26835f.invalidate();
        JavaTimerManager javaTimerManager = this.f26832c;
        javaTimerManager.getClass();
        WeakHashMap weakHashMap = C9428Oj0.f11073g;
        ReactApplicationContext reactApplicationContext = javaTimerManager.f26786a;
        AbstractC10216az0.m10519o(reactApplicationContext).f11075b.remove(javaTimerManager);
        reactApplicationContext.removeLifecycleEventListener(javaTimerManager);
        javaTimerManager.m16197c();
        if (javaTimerManager.f26799n) {
            javaTimerManager.f26788c.m8778d(EnumC9945Xy1.f18158e, javaTimerManager.f26796k);
            javaTimerManager.f26799n = false;
        }
        this.mHybridData.resetNative();
        this.f26836g.clear();
    }

    /* renamed from: e */
    public final NativeModule m16237e(String str) {
        NativeModule module;
        AbstractC10379bz0.m10865q(str, "nativeModuleName");
        synchronized (this.f26831b) {
            module = this.f26831b.getModule(str);
        }
        return module;
    }

    /* renamed from: f */
    public final void m16238f(int i) {
        try {
            handleMemoryPressureJs(i);
        } catch (NullPointerException unused) {
            ReactSoftExceptionLogger.logSoftException("ReactInstance", new ReactNoCrashSoftException("Native method handleMemoryPressureJs is called earlier than librninstance.so got ready."));
        }
    }

    /* renamed from: g */
    public final void m16239g(int i, String str) {
        registerSegmentNative(i, str);
    }

    public final native RuntimeExecutor getBufferedRuntimeExecutor();

    public final native CallInvokerHolderImpl getJSCallInvokerHolder();

    /* renamed from: h */
    public final void m16240h(C11887lC1 c11887lC1) {
        AbstractC10379bz0.m10865q(c11887lC1, "surface");
        SurfaceHandlerBinding surfaceHandlerBinding = c11887lC1.f51402a;
        AbstractC13498v50.m35056b("ReactInstance", "startSurface() is called with surface: " + surfaceHandlerBinding.getSurfaceId());
        AbstractC13263th0.m34717h("ReactInstance.startSurface");
        ViewGroup viewGroup = (ViewGroup) c11887lC1.f51404c.get();
        if (viewGroup == null) {
            throw new IllegalStateException("Starting surface without a view is not supported, use prerenderSurface instead.");
        }
        if (viewGroup.getId() != -1) {
            ReactSoftExceptionLogger.logSoftException("ReactInstance", new IllegalViewOperationException("surfaceView's is NOT equal to View.NO_ID before calling startSurface."));
            viewGroup.setId(-1);
        }
        boolean isRunning = surfaceHandlerBinding.isRunning();
        FabricUIManager fabricUIManager = this.f26835f;
        if (isRunning) {
            fabricUIManager.attachRootView(surfaceHandlerBinding, viewGroup);
        } else {
            fabricUIManager.startSurface(surfaceHandlerBinding, c11887lC1.f51403b, viewGroup);
        }
        Trace.endSection();
    }

    /* renamed from: i */
    public final void m16241i(C11887lC1 c11887lC1) {
        AbstractC10379bz0.m10865q(c11887lC1, "surface");
        SurfaceHandlerBinding surfaceHandlerBinding = c11887lC1.f51402a;
        AbstractC13498v50.m35056b("ReactInstance", "stopSurface() is called with surface: " + surfaceHandlerBinding.getSurfaceId());
        this.f26835f.stopSurface(surfaceHandlerBinding);
    }

    public final native void unregisterFromInspector();
}
