package com.facebook.react.runtime;

import android.app.Activity;
import android.content.Context;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashBridgeNotAllowedSoftException;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.uimanager.UIManagerModule;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC10700dx0;
import p000.AbstractC8323vk;
import p000.C0567Ib;
import p000.C10084a91;
import p000.C10251bA2;
import p000.C11887lC1;
import p000.C12196n62;
import p000.C12851r62;
import p000.C13040sG1;
import p000.C13132sr2;
import p000.C2041cn;
import p000.C7840oq;
import p000.C7983qq;
import p000.C9191Jz1;
import p000.C9245Kz1;
import p000.C9299Lz1;
import p000.C9407Nz1;
import p000.C9461Oz1;
import p000.C9623Rz1;
import p000.C9893Wz1;
import p000.CallableC6414d9;
import p000.CallableC7701mr;
import p000.ComponentCallbacks2C0209D9;
import p000.ExecutorC8284v9;
import p000.G40;
import p000.InterfaceC0096BS;
import p000.InterfaceC11555jA1;
import p000.InterfaceC13840xA1;
import p000.InterfaceC7539kV;
import p000.InterfaceC7955qO;
import p000.InterfaceC8425xF;
import p000.InterfaceC9029Gz1;
import p000.Ow2;
import p000.R81;
import p000.RunnableC10740eA1;
import p000.U51;
import p000.V81;

@InterfaceC7539kV
@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m32050d2 = {"Lcom/facebook/react/runtime/ReactHostImpl;", "LGz1;", "", "message", "LTi2;", "setPausedInDebuggerMessage", "(Ljava/lang/String;)V", "url", "Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "loadNetworkResource", "(Ljava/lang/String;Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;)V", "", "getHostMetadata", "()Ljava/util/Map;", "hostMetadata", "Tz1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ReactHostImpl implements InterfaceC9029Gz1 {

    /* renamed from: A */
    public static final AtomicInteger f26802A = new AtomicInteger(0);

    /* renamed from: a */
    public final Context f26803a;

    /* renamed from: b */
    public final G40 f26804b;

    /* renamed from: c */
    public final ComponentFactory f26805c;

    /* renamed from: d */
    public final Executor f26806d;

    /* renamed from: e */
    public final Executor f26807e;

    /* renamed from: f */
    public final boolean f26808f;

    /* renamed from: g */
    public final boolean f26809g;

    /* renamed from: h */
    public final InterfaceC0096BS f26810h;

    /* renamed from: i */
    public final ComponentCallbacks2C0209D9 f26811i;

    /* renamed from: j */
    public final HashSet f26812j;

    /* renamed from: k */
    public final C7840oq f26813k;

    /* renamed from: l */
    public ReactInstance f26814l;

    /* renamed from: m */
    public final C7840oq f26815m;

    /* renamed from: n */
    public final AtomicReference f26816n;

    /* renamed from: o */
    public final AtomicReference f26817o;

    /* renamed from: p */
    public final Ow2 f26818p;

    /* renamed from: q */
    public final C10251bA2 f26819q;

    /* renamed from: r */
    public final int f26820r;

    /* renamed from: s */
    public C9623Rz1 f26821s;

    /* renamed from: t */
    public InterfaceC7955qO f26822t;

    /* renamed from: u */
    public final CopyOnWriteArrayList f26823u;

    /* renamed from: v */
    public final CopyOnWriteArrayList f26824v;

    /* renamed from: w */
    public ReactHostInspectorTarget f26825w;

    /* renamed from: x */
    public C12851r62 f26826x;

    /* renamed from: y */
    public C12851r62 f26827y;

    /* renamed from: z */
    public C12851r62 f26828z;

    public ReactHostImpl(Context context, G40 g40, ComponentFactory componentFactory, boolean z) {
        ExecutorC8284v9 executorC8284v9 = U51.f15181c;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();
        AbstractC10379bz0.m10864p(newSingleThreadExecutor, "newSingleThreadExecutor(...)");
        C12851r62 c12851r62 = C12851r62.f55951g;
        this.f26803a = context;
        this.f26804b = g40;
        this.f26805c = componentFactory;
        this.f26806d = newSingleThreadExecutor;
        this.f26807e = executorC8284v9;
        this.f26808f = true;
        this.f26809g = z;
        Context applicationContext = context.getApplicationContext();
        AbstractC10379bz0.m10864p(applicationContext, "getApplicationContext(...)");
        this.f26810h = z ? new C7983qq(applicationContext, new C9893Wz1(this), g40.f4764b.getJSMainModuleName()) : new C13040sG1();
        this.f26811i = new ComponentCallbacks2C0209D9(context);
        this.f26812j = new HashSet();
        C12851r62 c12851r622 = C12851r62.f55951g;
        this.f26813k = new C7840oq(C10084a91.m9222k(null));
        this.f26815m = new C7840oq(null);
        this.f26816n = new AtomicReference();
        this.f26817o = new AtomicReference(new WeakReference(null));
        Ow2 ow2 = new Ow2(8);
        this.f26818p = ow2;
        C10251bA2 c10251bA2 = new C10251bA2();
        c10251bA2.f21691a = ow2;
        c10251bA2.f21692b = LifecycleState.f26753a;
        this.f26819q = c10251bA2;
        this.f26820r = f26802A.getAndIncrement();
        this.f26823u = new CopyOnWriteArrayList();
        this.f26824v = new CopyOnWriteArrayList();
    }

    @InterfaceC7539kV
    private final Map<String, String> getHostMetadata() {
        return V81.m7577l(this.f26803a);
    }

    @InterfaceC7539kV
    private final void loadNetworkResource(String url, InspectorNetworkRequestListener listener) {
        AbstractC10700dx0.m28950a(url, listener);
    }

    @InterfaceC7539kV
    private final void setPausedInDebuggerMessage(String message) {
        InterfaceC0096BS interfaceC0096BS = this.f26810h;
        if (message == null) {
            interfaceC0096BS.mo615n();
        } else {
            interfaceC0096BS.mo621t(message, new C13132sr2(this, 25));
        }
    }

    /* renamed from: a */
    public final void m16218a(String str, String str2, WritableNativeArray writableNativeArray) {
        AbstractC10379bz0.m10865q(str, "moduleName");
        StringBuilder sb = new StringBuilder("callFunctionOnModule(\"");
        sb.append(str);
        sb.append("\", \"");
        String m4595l = AbstractC0804Lz.m4595l(str2, "\")", sb);
        C0567Ib c0567Ib = new C0567Ib(str, str2, writableNativeArray, 8);
        C12851r62 c12851r62 = C12851r62.f55951g;
        ((C12851r62) this.f26813k.m33083a()).m33767g(new C9407Nz1(this, m4595l, c0567Ib, 0), U51.f15182d);
    }

    /* renamed from: b */
    public final ReactContext m16219b() {
        return (ReactContext) this.f26815m.m33084b();
    }

    /* renamed from: c */
    public final NativeModule m16220c(Class cls) {
        InterfaceC13840xA1 interfaceC13840xA1;
        if (cls.equals(UIManagerModule.class)) {
            ReactSoftExceptionLogger.logSoftExceptionVerbose("ReactHost", new ReactNoCrashBridgeNotAllowedSoftException("getNativeModule(UIManagerModule.class) cannot be called when the bridge is disabled"));
        }
        ReactInstance reactInstance = this.f26814l;
        if (reactInstance == null || (interfaceC13840xA1 = (InterfaceC13840xA1) cls.getAnnotation(InterfaceC13840xA1.class)) == null) {
            return null;
        }
        return reactInstance.m16237e(interfaceC13840xA1.name());
    }

    /* renamed from: d */
    public final C12851r62 m16221d(String str, Exception exc) {
        Object m33083a;
        Executor executor = this.f26806d;
        Executor executor2 = this.f26807e;
        String str2 = "getOrCreateDestroyTask()";
        m16224g("getOrCreateDestroyTask()");
        m16226i("getOrCreateDestroyTask()", str, exc);
        C12851r62 c12851r62 = this.f26828z;
        if (c12851r62 != null) {
            return c12851r62;
        }
        C2041cn c2041cn = new C2041cn(this, "Destroy", str, str2, 4);
        m16225h("getOrCreateDestroyTask()", "Resetting createReactInstance task ref");
        C7840oq c7840oq = this.f26813k;
        synchronized (c7840oq) {
            m33083a = c7840oq.m33083a();
            c7840oq.m33086d();
        }
        C12851r62 m33761a = C12851r62.m33761a(((C12851r62) m33083a).m33762b(new C9191Jz1(this, c2041cn, str, 1), executor2).m33762b(new C9245Kz1(c2041cn, this, 4), executor).m33762b(new C9191Jz1(c2041cn, this, str), executor2).m33762b(new C9245Kz1(c2041cn, this, 5), executor), new C9299Lz1(this, str, 1));
        this.f26828z = m33761a;
        return m33761a;
    }

    /* renamed from: e */
    public final C12851r62 m16222e(String str) {
        Object m33083a;
        Executor executor = this.f26807e;
        Executor executor2 = this.f26806d;
        String str2 = "getOrCreateReloadTask()";
        m16224g("getOrCreateReloadTask()");
        m16226i("getOrCreateReloadTask()", str, null);
        C12851r62 c12851r62 = this.f26827y;
        if (c12851r62 != null) {
            return c12851r62;
        }
        C2041cn c2041cn = new C2041cn(this, "Reload", str, str2, 4);
        m16225h("getOrCreateReloadTask()", "Resetting createReactInstance task ref");
        C7840oq c7840oq = this.f26813k;
        synchronized (c7840oq) {
            m33083a = c7840oq.m33083a();
            c7840oq.m33086d();
        }
        int i = 0;
        C12851r62 m33762b = ((C12851r62) m33083a).m33762b(new C9191Jz1(this, c2041cn, str, i), executor).m33762b(new C9245Kz1(c2041cn, this, i), executor2).m33762b(new C9245Kz1(c2041cn, this, 1), executor).m33762b(new C9245Kz1(c2041cn, this, 2), executor2).m33762b(new C9245Kz1(c2041cn, this, 3), executor2).m33762b(new C9299Lz1(this, str, 0), executor2);
        this.f26827y = m33762b;
        return m33762b;
    }

    /* renamed from: f */
    public final void m16223f(Exception exc) {
        String str = "handleHostException(message = \"" + exc.getMessage() + "\")";
        m16224g(str);
        if (this.f26809g) {
            this.f26810h.handleException(exc);
        } else {
            this.f26804b.m2485b(exc);
        }
        AbstractC10379bz0.m10865q(str, "reason");
        C12851r62 c12851r62 = C12851r62.f55951g;
        C10084a91.m9220g(new CallableC7701mr(this, str, exc, 2), this.f26806d);
    }

    /* renamed from: g */
    public final void m16224g(String str) {
        this.f26818p.m5462m("ReactHost{" + this.f26820r + "}." + str);
    }

    /* renamed from: h */
    public final void m16225h(String str, String str2) {
        this.f26818p.m5462m("ReactHost{" + this.f26820r + "}." + str + ": " + str2);
    }

    /* renamed from: i */
    public final void m16226i(String str, String str2, Exception exc) {
        String str3 = "raiseSoftException(" + str + ")";
        m16225h(str3, str2);
        ReactSoftExceptionLogger.logSoftException("ReactHost", new ReactNoCrashSoftException(AbstractC8323vk.m35212w(str3, ": ", str2), exc));
    }

    /* renamed from: j */
    public final C12851r62 m16227j(String str) {
        C12851r62 c12851r62 = C12851r62.f55951g;
        return C10084a91.m9220g(new CallableC6414d9(9, this, str), this.f26806d);
    }

    /* renamed from: k */
    public final void m16228k(InterfaceC11555jA1 interfaceC11555jA1) {
        AbstractC10379bz0.m10865q(interfaceC11555jA1, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f26823u.remove(interfaceC11555jA1);
    }

    /* renamed from: l */
    public final void m16229l(Activity activity) {
        this.f26816n.set(activity);
        if (activity != null) {
            this.f26817o.set(new WeakReference(activity));
        }
    }

    /* renamed from: m */
    public final void m16230m(String str, ReactInstance reactInstance) {
        m16225h(str, "Stopping all React Native surfaces");
        synchronized (this.f26812j) {
            Iterator it = this.f26812j.iterator();
            while (it.hasNext()) {
                C11887lC1 c11887lC1 = (C11887lC1) it.next();
                reactInstance.m16241i(c11887lC1);
                UiThreadUtil.runOnUiThread(new RunnableC10740eA1(c11887lC1, 5));
            }
        }
    }

    /* renamed from: n */
    public final void m16231n(ReactInstance reactInstance) {
        if (reactInstance != null) {
            if (InspectorFlags.getFuseboxEnabled()) {
                ReactHostInspectorTarget reactHostInspectorTarget = this.f26825w;
                boolean z = false;
                if (reactHostInspectorTarget != null && reactHostInspectorTarget.isValid()) {
                    z = true;
                }
                R81.m6235l(z, "Host inspector target destroyed before instance was unregistered");
            }
            reactInstance.unregisterFromInspector();
        }
    }

    /* renamed from: o */
    public final C12851r62 m16232o(final int i) {
        C12851r62 c12851r62 = this.f26827y;
        if (c12851r62 != null) {
            m16225h("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is reloading. Return reload task.");
            return c12851r62;
        }
        C12851r62 c12851r622 = this.f26828z;
        if (c12851r622 != null) {
            if (i < 4) {
                m16225h("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down.Wait for teardown to finish, before trying again (try count = " + i + ").");
                InterfaceC8425xF interfaceC8425xF = new InterfaceC8425xF() { // from class: Iz1
                    @Override // p000.InterfaceC8425xF
                    /* renamed from: a */
                    public final Object mo3716a(C12851r62 c12851r623) {
                        AtomicInteger atomicInteger = ReactHostImpl.f26802A;
                        AbstractC10379bz0.m10865q(c12851r623, "it");
                        return ReactHostImpl.this.m16232o(i + 1);
                    }
                };
                Executor executor = this.f26806d;
                AbstractC10379bz0.m10865q(executor, "executor");
                return c12851r622.m33762b(new C12196n62(interfaceC8425xF, 1), executor);
            }
            m16226i("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down. Not wait for teardown to finish: reached max retries.", null);
        }
        m16224g("getOrCreateReactInstanceTask()");
        return (C12851r62) this.f26813k.m33085c(new C9461Oz1(this, 0));
    }
}
