package p000;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.JavaScriptModuleRegistry;
import com.facebook.react.bridge.WritableNativeArray;
import com.facebook.react.runtime.ReactHostImpl;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* renamed from: rq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8063rq implements InvocationHandler {

    /* renamed from: a */
    public final ReactHostImpl f56479a;

    /* renamed from: b */
    public final Class f56480b;

    public C8063rq(ReactHostImpl reactHostImpl, Class cls) {
        AbstractC10379bz0.m10865q(reactHostImpl, "reactHost");
        this.f56479a = reactHostImpl;
        this.f56480b = cls;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        WritableNativeArray writableNativeArray;
        AbstractC10379bz0.m10865q(obj, "proxy");
        AbstractC10379bz0.m10865q(method, "method");
        if (objArr != null) {
            writableNativeArray = Arguments.fromJavaArgs(objArr);
            AbstractC10379bz0.m10864p(writableNativeArray, "fromJavaArgs(...)");
        } else {
            writableNativeArray = new WritableNativeArray();
        }
        String jSModuleName = JavaScriptModuleRegistry.INSTANCE.getJSModuleName(this.f56480b);
        String name = method.getName();
        AbstractC10379bz0.m10864p(name, "getName(...)");
        this.f56479a.m16218a(jSModuleName, name, writableNativeArray);
        return null;
    }
}
