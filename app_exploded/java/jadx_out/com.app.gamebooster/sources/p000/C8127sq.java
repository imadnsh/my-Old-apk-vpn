package p000;

import android.content.Context;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.bridge.interop.InteropModuleRegistry;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import com.ironsource.C5126m4;
import io.sentry.android.core.AbstractC6925S;
import java.lang.reflect.Proxy;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: sq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8127sq extends ReactApplicationContext implements InterfaceC11204h20 {

    /* renamed from: a */
    public final ReactHostImpl f57264a;

    /* renamed from: b */
    public final AtomicReference f57265b;

    /* renamed from: c */
    public final String f57266c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8127sq(Context context, ReactHostImpl reactHostImpl) {
        super(context);
        AbstractC10379bz0.m10865q(context, "context");
        this.f57264a = reactHostImpl;
        this.f57265b = new AtomicReference();
        this.f57266c = C8127sq.class.getSimpleName();
        if (AbstractC1676ZI.m8921U()) {
            initializeInteropModules();
        }
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final void destroy() {
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final void emitDeviceEvent(String str, Object obj) {
        AbstractC10379bz0.m10865q(str, C5126m4.i.f35978m0);
        WritableNativeArray fromJavaArgs = Arguments.fromJavaArgs(new Object[]{str, obj});
        AbstractC10379bz0.m10864p(fromJavaArgs, "fromJavaArgs(...)");
        this.f57264a.m16218a("RCTDeviceEventEmitter", "emit", fromJavaArgs);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final CatalystInstance getCatalystInstance() {
        AbstractC6925S.m30769z(this.f57266c, "[WARNING] Bridgeless doesn't support CatalystInstance. Accessing an API that's not part of the new architecture is not encouraged usage.");
        return new C7916pq(this.f57264a);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final UIManager getFabricUIManager() {
        ReactInstance reactInstance = this.f57264a.f26814l;
        if (reactInstance != null) {
            return reactInstance.f26835f;
        }
        return null;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final CallInvokerHolder getJSCallInvokerHolder() {
        ReactHostImpl reactHostImpl = this.f57264a;
        ReactInstance reactInstance = reactHostImpl.f26814l;
        if (reactInstance != null) {
            return reactInstance.getJSCallInvokerHolder();
        }
        reactHostImpl.m16226i("getJSCallInvokerHolder()", "Tried to get JSCallInvokerHolder while instance is not ready", null);
        return null;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final JavaScriptModule getJSModule(Class cls) {
        JavaScriptModule interopModule;
        AbstractC10379bz0.m10865q(cls, "jsInterface");
        InteropModuleRegistry interopModuleRegistry = this.mInteropModuleRegistry;
        if (interopModuleRegistry != null && (interopModule = interopModuleRegistry.getInteropModule(cls)) != null) {
            return interopModule;
        }
        Object newProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new C8063rq(this.f57264a, cls));
        AbstractC10379bz0.m10863o(newProxyInstance, "null cannot be cast to non-null type com.facebook.react.bridge.JavaScriptModule");
        return (JavaScriptModule) newProxyInstance;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final JavaScriptContextHolder getJavaScriptContextHolder() {
        ReactInstance reactInstance = this.f57264a.f26814l;
        if (reactInstance != null) {
            return reactInstance.f26836g;
        }
        return null;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final NativeModule getNativeModule(Class cls) {
        AbstractC10379bz0.m10865q(cls, "nativeModuleInterface");
        return this.f57264a.m16220c(cls);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final Collection getNativeModules() {
        Collection<NativeModule> modules;
        ReactInstance reactInstance = this.f57264a.f26814l;
        return (reactInstance == null || (modules = reactInstance.f26831b.getModules()) == null) ? C12994s00.f56619a : modules;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final String getSourceURL() {
        return (String) this.f57265b.get();
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final void handleException(Exception exc) {
        AbstractC10379bz0.m10865q(exc, "e");
        this.f57264a.m16223f(exc);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final boolean hasActiveCatalystInstance() {
        return this.f57264a.f26814l != null;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final boolean hasActiveReactInstance() {
        return this.f57264a.f26814l != null;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final boolean hasCatalystInstance() {
        return false;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final boolean hasNativeModule(Class cls) {
        InterfaceC13840xA1 interfaceC13840xA1;
        AbstractC10379bz0.m10865q(cls, "nativeModuleInterface");
        ReactInstance reactInstance = this.f57264a.f26814l;
        if (reactInstance == null || (interfaceC13840xA1 = (InterfaceC13840xA1) cls.getAnnotation(InterfaceC13840xA1.class)) == null) {
            return false;
        }
        return reactInstance.f26831b.hasModule(interfaceC13840xA1.name());
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final boolean hasReactInstance() {
        return this.f57264a.f26814l != null;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final boolean isBridgeless() {
        return true;
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final void registerSegment(int i, String str, Callback callback) {
        AbstractC10379bz0.m10865q(str, "path");
        AbstractC10379bz0.m10865q(callback, "callback");
        ReactHostImpl reactHostImpl = this.f57264a;
        reactHostImpl.getClass();
        String str2 = "registerSegment(segmentId = \"" + i + "\", path = \"" + str + "\")";
        reactHostImpl.m16225h(str2, "Schedule");
        C1721Zz c1721Zz = new C1721Zz(i, 1, reactHostImpl, str2, str, callback);
        C12851r62 c12851r62 = C12851r62.f55951g;
        ((C12851r62) reactHostImpl.f26813k.m33083a()).m33767g(new C9407Nz1(reactHostImpl, str2, c1721Zz, 0), U51.f15182d);
    }

    @Override // com.facebook.react.bridge.ReactContext
    public final NativeModule getNativeModule(String str) {
        AbstractC10379bz0.m10865q(str, "name");
        ReactInstance reactInstance = this.f57264a.f26814l;
        if (reactInstance != null) {
            return reactInstance.m16237e(str);
        }
        return null;
    }
}
