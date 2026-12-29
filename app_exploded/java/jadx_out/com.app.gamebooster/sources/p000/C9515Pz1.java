package p000;

import android.os.Trace;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.MemoryPressureListener;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactHostInspectorTarget;
import com.facebook.react.runtime.ReactInstance;
import com.safedk.android.utils.C5672n;
import java.io.File;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.Call;
import okhttp3.Request;

/* renamed from: Pz1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* synthetic */ class C9515Pz1 implements InterfaceC8425xF {

    /* renamed from: a */
    public final /* synthetic */ int f12113a;

    /* renamed from: b */
    public final /* synthetic */ ReactHostImpl f12114b;

    public /* synthetic */ C9515Pz1(ReactHostImpl reactHostImpl, int i) {
        this.f12113a = i;
        this.f12114b = reactHostImpl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [Rz1, java.lang.Object] */
    @Override // p000.InterfaceC8425xF
    /* renamed from: a */
    public final Object mo3716a(C12851r62 c12851r62) {
        int i = this.f12113a;
        int i2 = 2;
        char c = 1;
        char c2 = 1;
        final ReactHostImpl reactHostImpl = this.f12114b;
        switch (i) {
            case 0:
                AtomicInteger atomicInteger = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                Object m33764d = c12851r62.m33764d();
                if (m33764d == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                JSBundleLoader jSBundleLoader = (JSBundleLoader) m33764d;
                C7840oq c7840oq = reactHostImpl.f26815m;
                InterfaceC0096BS interfaceC0096BS = reactHostImpl.f26810h;
                C8127sq c8127sq = (C8127sq) c7840oq.m33085c(new C9461Oz1(reactHostImpl, i2));
                c8127sq.setJSExceptionHandler(interfaceC0096BS);
                reactHostImpl.m16225h("getOrCreateReactInstanceTask()", "Creating ReactInstance");
                G40 g40 = reactHostImpl.f26804b;
                ComponentFactory componentFactory = reactHostImpl.f26805c;
                InterfaceC0096BS interfaceC0096BS2 = reactHostImpl.f26810h;
                C9461Oz1 c9461Oz1 = new C9461Oz1(reactHostImpl, c == true ? 1 : 0);
                boolean z = reactHostImpl.f26809g;
                if (reactHostImpl.f26825w == null && InspectorFlags.getFuseboxEnabled()) {
                    reactHostImpl.f26825w = new ReactHostInspectorTarget(reactHostImpl);
                }
                ReactInstance reactInstance = new ReactInstance(c8127sq, g40, componentFactory, interfaceC0096BS2, c9461Oz1, z, reactHostImpl.f26825w);
                reactHostImpl.f26814l = reactInstance;
                final WeakReference weakReference = new WeakReference(reactInstance);
                ?? r4 = new MemoryPressureListener() { // from class: Rz1
                    @Override // com.facebook.react.bridge.MemoryPressureListener
                    public final void handleMemoryPressure(int i3) {
                        ReactHostImpl.this.f26806d.execute(new RunnableC0042Ae(weakReference, i3, 9));
                    }
                };
                reactHostImpl.f26821s = r4;
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) reactHostImpl.f26811i.f2470b;
                if (!copyOnWriteArrayList.contains(r4)) {
                    copyOnWriteArrayList.add(r4);
                }
                reactInstance.f26834e.getNativeModulesQueueThread().runOnQueue(new RunnableC10740eA1(reactInstance, 0));
                reactHostImpl.m16225h("getOrCreateReactInstanceTask()", "Loading JS Bundle");
                AbstractC13263th0.m34717h("ReactInstance.loadJSBundle");
                jSBundleLoader.loadScript(new C13316ty2(reactInstance));
                Trace.endSection();
                reactHostImpl.m16225h("getOrCreateReactInstanceTask()", "Calling DevSupportManagerBase.onNewReactContextCreated(reactContext)");
                interfaceC0096BS.mo626y(c8127sq);
                c8127sq.runOnJSQueueThread(new RunnableC0399G6(8));
                return new C9731Tz1(reactInstance, c8127sq, reactHostImpl.f26827y != null);
            case 1:
                AtomicInteger atomicInteger2 = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                Object m33764d2 = c12851r62.m33764d();
                if (m33764d2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (!((Boolean) m33764d2).booleanValue()) {
                    C12851r62 c12851r622 = C12851r62.f55951g;
                    return C10084a91.m9222k(reactHostImpl.f26804b.m2484a());
                }
                reactHostImpl.m16224g("loadJSBundleFromMetro()");
                C13340u62 c13340u62 = new C13340u62();
                InterfaceC0096BS interfaceC0096BS3 = reactHostImpl.f26810h;
                AbstractC10379bz0.m10863o(interfaceC0096BS3, "null cannot be cast to non-null type com.facebook.react.devsupport.DevSupportManagerBase");
                AbstractC0622JS abstractC0622JS = (AbstractC0622JS) interfaceC0096BS3;
                C8438xS c8438xS = abstractC0622JS.f7148h;
                String str = abstractC0622JS.f7143c;
                if (str == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                c8438xS.getClass();
                EnumC8172tS[] enumC8172tSArr = EnumC8172tS.f57701a;
                String m35750a = C8438xS.m35750a(c8438xS, str, c8438xS.f60379c.m7123Y(), 24);
                C9785Uz1 c9785Uz1 = new C9785Uz1(reactHostImpl, m35750a, abstractC0622JS, c13340u62);
                AbstractC10379bz0.m10865q(m35750a, "bundleURL");
                ReactMarker.logMarker(ReactMarkerConstants.DOWNLOAD_START);
                try {
                    URL url = new URL(m35750a);
                    int port = url.getPort() != -1 ? url.getPort() : url.getDefaultPort();
                    C0495HS c0495hs = abstractC0622JS.f7144d;
                    if (c0495hs != null) {
                        String string = abstractC0622JS.f7141a.getString(2131951750, url.getHost() + ":" + port);
                        AbstractC10379bz0.m10864p(string, "getString(...)");
                        UiThreadUtil.runOnUiThread(new RunnableC7579l(29, c0495hs, string));
                    }
                    abstractC0622JS.f7160t = true;
                } catch (MalformedURLException e) {
                    AbstractC13498v50.m35062h("ReactNative", "Bundle url format is invalid. \n\n" + e);
                }
                C0383Fr c0383Fr = new C0383Fr();
                C0495HS c0495hs2 = new C0495HS(abstractC0622JS, c0383Fr, c9785Uz1);
                File file = abstractC0622JS.f7155o;
                Request.Builder builder = new Request.Builder();
                AbstractC10379bz0.m10865q(file, "outputFile");
                C0583Ir c0583Ir = c8438xS.f60381e;
                c0583Ir.getClass();
                Call newCall = c0583Ir.f6633a.newCall(builder.url(m35750a).addHeader(C5672n.f41222c, "multipart/mixed").build());
                c0583Ir.f6634b = newCall;
                if (newCall == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                newCall.enqueue(new C0454Gr(c0583Ir, c0495hs2, file, c0383Fr));
                return (C12851r62) c13340u62.f58202a;
            case 2:
                AtomicInteger atomicInteger3 = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                if (!c12851r62.m33766f()) {
                    return null;
                }
                Exception m33763c = c12851r62.m33763c();
                if (m33763c == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                reactHostImpl.m16223f(m33763c);
                return null;
            case 3:
                AtomicInteger atomicInteger4 = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                if (!c12851r62.m33766f()) {
                    return c12851r62;
                }
                Exception m33763c2 = c12851r62.m33763c();
                if (m33763c2 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (reactHostImpl.f26809g) {
                    reactHostImpl.f26810h.handleException(m33763c2);
                } else {
                    reactHostImpl.f26804b.m2485b(m33763c2);
                }
                return reactHostImpl.m16221d("Reload failed", m33763c2);
            default:
                ExecutorC8284v9 executorC8284v9 = U51.f15182d;
                AtomicInteger atomicInteger5 = ReactHostImpl.f26802A;
                AbstractC10379bz0.m10865q(c12851r62, "task");
                if (!c12851r62.m33766f()) {
                    return c12851r62.m33762b(new C9569Qz1(c2 == true ? 1 : 0), executorC8284v9);
                }
                Exception m33763c3 = c12851r62.m33763c();
                if (m33763c3 == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                if (reactHostImpl.f26809g) {
                    reactHostImpl.f26810h.handleException(m33763c3);
                } else {
                    reactHostImpl.f26804b.m2485b(m33763c3);
                }
                return reactHostImpl.m16221d("getOrCreateStartTask() failure: " + m33763c3.getMessage(), m33763c3).m33762b(new C12196n62(m33763c3, i2), executorC8284v9);
        }
    }
}
