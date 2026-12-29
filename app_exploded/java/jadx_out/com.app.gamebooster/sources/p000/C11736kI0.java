package p000;

import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.turbomodule.core.CallInvokerHolderImpl;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import expo.modules.kotlin.jni.JSIContext;
import java.lang.ref.WeakReference;

/* renamed from: kI0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11736kI0 {

    /* renamed from: a */
    public final C6709hg f50746a;

    public C11736kI0(H11 h11, E11 e11, WeakReference weakReference) {
        AbstractC10379bz0.m10865q(e11, "legacyModuleRegistry");
        this.f50746a = new C6709hg(h11, e11, weakReference);
    }

    /* renamed from: a */
    public final D11 m31901a() {
        return this.f50746a.f46451b.f55444c;
    }

    /* renamed from: b */
    public final void m31902b() {
        JavaScriptContextHolder javaScriptContextHolder;
        C12722qK1 c12722qK1 = this.f50746a.f46451b;
        synchronized (c12722qK1) {
            if (c12722qK1.f55445d != null) {
                T41 t41 = AbstractC1217SF.f13761a;
                t41.getClass();
                t41.m6927t(EnumC13878xS0.f60388d, "⚠️ JSI interop was already installed", null);
                return;
            }
            AbstractC13263th0.m34717h("[ExpoModulesCore] " + (c12722qK1 + ".installJSIContext"));
            try {
                c12722qK1.f55445d = new JSIContext();
                ReactApplicationContext reactApplicationContext = (ReactApplicationContext) c12722qK1.f55442a.get();
                if (reactApplicationContext != null && (javaScriptContextHolder = reactApplicationContext.getJavaScriptContextHolder()) != null) {
                    long context = javaScriptContextHolder.getContext();
                    Long valueOf = Long.valueOf(context);
                    if (context == 0) {
                        valueOf = null;
                    }
                    if (valueOf == null) {
                        AbstractC1217SF.f13761a.m6923p("❌ Cannot install JSI interop - JS runtime pointer is null", null);
                    } else {
                        long longValue = valueOf.longValue();
                        if (reactApplicationContext.isBridgeless()) {
                            JSIContext m33519a = c12722qK1.m33519a();
                            RuntimeExecutor runtimeExecutor = reactApplicationContext.getCatalystInstance().getRuntimeExecutor();
                            AbstractC10379bz0.m10862n(runtimeExecutor);
                            m33519a.m29238h(c12722qK1, longValue, runtimeExecutor);
                        } else {
                            JSIContext m33519a2 = c12722qK1.m33519a();
                            CallInvokerHolder jSCallInvokerHolder = reactApplicationContext.getCatalystInstance().getJSCallInvokerHolder();
                            AbstractC10379bz0.m10863o(jSCallInvokerHolder, "null cannot be cast to non-null type com.facebook.react.turbomodule.core.CallInvokerHolderImpl");
                            m33519a2.m29237g(c12722qK1, longValue, (CallInvokerHolderImpl) jSCallInvokerHolder);
                        }
                        T41 t412 = AbstractC1217SF.f13761a;
                        t412.getClass();
                        t412.m6927t(EnumC13878xS0.f60387c, "✅ JSI interop was installed", null);
                    }
                }
            } finally {
                try {
                } finally {
                }
            }
        }
    }
}
