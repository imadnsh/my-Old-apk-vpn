package expo.modules.kotlin.jni;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.turbomodule.core.CallInvokerHolderImpl;
import com.facebook.soloader.SoLoader;
import com.vungle.ads.internal.protos.Sdk;
import expo.modules.kotlin.exception.Exceptions$AppContextLost;
import expo.modules.kotlin.exception.JavaScriptEvaluateException;
import expo.modules.kotlin.sharedobjects.SharedObject;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.C0473H9;
import p000.C12722qK1;
import p000.C12903rT1;
import p000.C13650w11;
import p000.C1401V9;
import p000.D11;
import p000.Ow2;

@Metadata(m32049d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0082 ¢\u0006\u0004\b\u0007\u0010\bJ(\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0082 ¢\u0006\u0004\b\u0010\u0010\u0011J(\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0082 ¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0086 ¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dH\u0086 ¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u001dH\u0086 ¢\u0006\u0004\b \u0010\u001fJ\u0010\u0010!\u001a\u00020\u000fH\u0086 ¢\u0006\u0004\b!\u0010\u0005J \u0010%\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u001dH\u0086 ¢\u0006\u0004\b%\u0010&J\u0019\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010'\u001a\u00020\u0016H\u0007¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020+2\u0006\u0010'\u001a\u00020\u0016H\u0007¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00160.H\u0007¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020\u000f2\u0006\u00102\u001a\u0002012\u0006\u0010$\u001a\u00020\u001dH\u0007¢\u0006\u0004\b3\u00104J\u0019\u00105\u001a\u0004\u0018\u00010\u001d2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b7\u00108J#\u0010:\u001a\u00020\u000f2\n\u00102\u001a\u0006\u0012\u0002\b\u0003092\u0006\u0010$\u001a\u00020\u001dH\u0007¢\u0006\u0004\b:\u0010;J\u001d\u0010<\u001a\u0004\u0018\u00010\u001d2\n\u00102\u001a\u0006\u0012\u0002\b\u000309H\u0007¢\u0006\u0004\b<\u0010=J\u0011\u0010>\u001a\u0004\u0018\u00010(H\u0007¢\u0006\u0004\b>\u0010?R\u0014\u0010@\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006B"}, m32050d2 = {"Lexpo/modules/kotlin/jni/JSIContext;", "Lexpo/modules/kotlin/jni/Destructible;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "<init>", "()V", "Lcom/facebook/jni/HybridData;", "initHybrid", "()Lcom/facebook/jni/HybridData;", "", "jsRuntimePointer", "Lexpo/modules/kotlin/jni/JNIDeallocator;", "jniDeallocator", "Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;", "jsInvokerHolder", "LTi2;", "installJSI", "(JLexpo/modules/kotlin/jni/JNIDeallocator;Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;)V", "Lcom/facebook/react/bridge/RuntimeExecutor;", "runtimeExecutor", "installJSIForBridgeless", "(JLexpo/modules/kotlin/jni/JNIDeallocator;Lcom/facebook/react/bridge/RuntimeExecutor;)V", "", "script", "Lexpo/modules/kotlin/jni/JavaScriptValue;", "evaluateScript", "(Ljava/lang/String;)Lexpo/modules/kotlin/jni/JavaScriptValue;", "evaluateVoidScript", "(Ljava/lang/String;)V", "Lexpo/modules/kotlin/jni/JavaScriptObject;", "global", "()Lexpo/modules/kotlin/jni/JavaScriptObject;", "createObject", "drainJSEventLoop", "", "id", "js", "setNativeStateForSharedObject", "(ILexpo/modules/kotlin/jni/JavaScriptObject;)V", "name", "Lexpo/modules/kotlin/jni/JavaScriptModuleObject;", "getJavaScriptModuleObject", "(Ljava/lang/String;)Lexpo/modules/kotlin/jni/JavaScriptModuleObject;", "", "hasModule", "(Ljava/lang/String;)Z", "", "getJavaScriptModulesName", "()[Ljava/lang/String;", "", "native", "registerSharedObject", "(Ljava/lang/Object;Lexpo/modules/kotlin/jni/JavaScriptObject;)V", "getSharedObject", "(I)Lexpo/modules/kotlin/jni/JavaScriptObject;", "deleteSharedObject", "(I)V", "Ljava/lang/Class;", "registerClass", "(Ljava/lang/Class;Lexpo/modules/kotlin/jni/JavaScriptObject;)V", "getJavascriptClass", "(Ljava/lang/Class;)Lexpo/modules/kotlin/jni/JavaScriptObject;", "getCoreModuleObject", "()Lexpo/modules/kotlin/jni/JavaScriptModuleObject;", "mHybridData", "Lcom/facebook/jni/HybridData;", "expo-modules-core_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class JSIContext implements Destructible, AutoCloseable {

    /* renamed from: a */
    public WeakReference f44518a;
    private final HybridData mHybridData = initHybrid();

    static {
        SoLoader.m16276m("expo-modules-core");
    }

    private final native HybridData initHybrid();

    private final native void installJSI(long jsRuntimePointer, JNIDeallocator jniDeallocator, CallInvokerHolderImpl jsInvokerHolder);

    private final native void installJSIForBridgeless(long jsRuntimePointer, JNIDeallocator jniDeallocator, RuntimeExecutor runtimeExecutor);

    @Override // expo.modules.kotlin.jni.Destructible
    /* renamed from: c */
    public final void mo29234c() {
        this.mHybridData.resetNative();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        mo29234c();
    }

    public final native JavaScriptObject createObject();

    public final void deleteSharedObject(int id) {
        C0473H9 c0473h9;
        Pair pair;
        C12722qK1 c12722qK1 = (C12722qK1) m29236e().get();
        if (c12722qK1 == null || (c0473h9 = c12722qK1.f55448g) == null) {
            return;
        }
        synchronized (c0473h9) {
            pair = (Pair) ((LinkedHashMap) c0473h9.f5505d).remove(new C12903rT1(id));
        }
        if (pair != null) {
            SharedObject sharedObject = (SharedObject) pair.f51157a;
            sharedObject.f44526a = 0;
            sharedObject.mo29227a();
        }
    }

    public final native void drainJSEventLoop();

    /* renamed from: e */
    public final WeakReference m29236e() {
        WeakReference weakReference = this.f44518a;
        if (weakReference != null) {
            return weakReference;
        }
        AbstractC10379bz0.m10851d0("runtimeContextHolder");
        throw null;
    }

    public final native JavaScriptValue evaluateScript(String script) throws JavaScriptEvaluateException;

    public final native void evaluateVoidScript(String script) throws JavaScriptEvaluateException;

    public final void finalize() {
        mo29234c();
    }

    /* renamed from: g */
    public final void m29237g(C12722qK1 c12722qK1, long j, CallInvokerHolderImpl callInvokerHolderImpl) {
        AbstractC10379bz0.m10865q(c12722qK1, "runtimeContext");
        this.f44518a = new WeakReference(c12722qK1);
        installJSI(j, c12722qK1.f55447f, callInvokerHolderImpl);
    }

    public final JavaScriptModuleObject getCoreModuleObject() {
        C13650w11 c13650w11;
        C12722qK1 c12722qK1 = (C12722qK1) m29236e().get();
        if (c12722qK1 == null || (c13650w11 = c12722qK1.f55446e) == null) {
            return null;
        }
        return (JavaScriptModuleObject) c13650w11.f59472d.getValue();
    }

    public final JavaScriptModuleObject getJavaScriptModuleObject(String name) {
        D11 d11;
        C13650w11 m1434b;
        AbstractC10379bz0.m10865q(name, "name");
        C12722qK1 c12722qK1 = (C12722qK1) m29236e().get();
        if (c12722qK1 == null || (d11 = c12722qK1.f55444c) == null || (m1434b = d11.m1434b(name)) == null) {
            return null;
        }
        return (JavaScriptModuleObject) m1434b.f59472d.getValue();
    }

    public final String[] getJavaScriptModulesName() {
        D11 d11;
        LinkedHashMap linkedHashMap;
        Set keySet;
        String[] strArr;
        C12722qK1 c12722qK1 = (C12722qK1) m29236e().get();
        return (c12722qK1 == null || (d11 = c12722qK1.f55444c) == null || (linkedHashMap = d11.f2361b) == null || (keySet = linkedHashMap.keySet()) == null || (strArr = (String[]) keySet.toArray(new String[0])) == null) ? new String[0] : strArr;
    }

    public final JavaScriptObject getJavascriptClass(Class<?> r2) {
        Ow2 ow2;
        AbstractC10379bz0.m10865q(r2, "native");
        C12722qK1 c12722qK1 = (C12722qK1) m29236e().get();
        if (c12722qK1 == null || (ow2 = c12722qK1.f55449h) == null) {
            return null;
        }
        return (JavaScriptObject) ((LinkedHashMap) ow2.f11278a).get(r2);
    }

    public final JavaScriptObject getSharedObject(int id) {
        SharedObject m33828a;
        JavaScriptWeakObject javaScriptWeakObject;
        C12722qK1 c12722qK1 = (C12722qK1) m29236e().get();
        JavaScriptObject javaScriptObject = null;
        if (c12722qK1 == null || (m33828a = C12903rT1.m33828a(id, c12722qK1)) == null) {
            return null;
        }
        C0473H9 c0473h9 = c12722qK1.f55448g;
        c0473h9.getClass();
        synchronized (c0473h9) {
            Pair pair = (Pair) ((LinkedHashMap) c0473h9.f5505d).get(new C12903rT1(m33828a.f44526a));
            if (pair != null && (javaScriptWeakObject = (JavaScriptWeakObject) pair.f51158b) != null) {
                javaScriptObject = javaScriptWeakObject.lock();
            }
        }
        return javaScriptObject;
    }

    public final native JavaScriptObject global();

    /* renamed from: h */
    public final void m29238h(C12722qK1 c12722qK1, long j, RuntimeExecutor runtimeExecutor) {
        AbstractC10379bz0.m10865q(c12722qK1, "runtimeContext");
        this.f44518a = new WeakReference(c12722qK1);
        installJSIForBridgeless(j, c12722qK1.f55447f, runtimeExecutor);
    }

    public final boolean hasModule(String name) {
        D11 d11;
        AbstractC10379bz0.m10865q(name, "name");
        C12722qK1 c12722qK1 = (C12722qK1) m29236e().get();
        if (c12722qK1 == null || (d11 = c12722qK1.f55444c) == null) {
            return false;
        }
        return d11.f2361b.containsKey(name);
    }

    public final void registerClass(Class<?> r4, JavaScriptObject js) {
        Ow2 ow2;
        AbstractC10379bz0.m10865q(r4, "native");
        AbstractC10379bz0.m10865q(js, "js");
        C12722qK1 c12722qK1 = (C12722qK1) m29236e().get();
        if (c12722qK1 == null || (ow2 = c12722qK1.f55449h) == null) {
            return;
        }
        js.m29250b(new C1401V9(5, ow2, r4));
        ((LinkedHashMap) ow2.f11278a).put(r4, js);
    }

    public final void registerSharedObject(Object r6, JavaScriptObject js) {
        C0473H9 c0473h9;
        int i;
        AbstractC10379bz0.m10865q(r6, "native");
        AbstractC10379bz0.m10865q(js, "js");
        C12722qK1 c12722qK1 = (C12722qK1) m29236e().get();
        if (c12722qK1 == null || (c0473h9 = c12722qK1.f55448g) == null) {
            return;
        }
        SharedObject sharedObject = (SharedObject) r6;
        synchronized (c0473h9) {
            i = c0473h9.f5503b;
            c0473h9.f5503b = i + 1;
        }
        sharedObject.f44526a = i;
        JavaScriptObject.m29248e(i, js);
        C12722qK1 c12722qK12 = (C12722qK1) ((WeakReference) c0473h9.f5504c).get();
        if (c12722qK12 == null) {
            throw new Exceptions$AppContextLost();
        }
        c12722qK12.m33519a().setNativeStateForSharedObject(i, js);
        if (sharedObject instanceof SharedRef) {
            JavaScriptObject.m29249f(js);
        }
        JavaScriptWeakObject createWeak = js.createWeak();
        synchronized (c0473h9) {
            ((LinkedHashMap) c0473h9.f5505d).put(new C12903rT1(i), new Pair(sharedObject, createWeak));
        }
        if (sharedObject.f44527b.get() == null) {
            sharedObject.f44527b = new WeakReference(c12722qK12);
        }
    }

    public final native void setNativeStateForSharedObject(int id, JavaScriptObject js);
}
