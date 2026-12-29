package expo.modules.adapters.react;

import android.os.Trace;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import expo.modules.core.errors.ContextDestroyedException;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import p000.A20;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC11112gW0;
import p000.AbstractC1217SF;
import p000.AbstractC13263th0;
import p000.AbstractC1676ZI;
import p000.AbstractC8539yz;
import p000.C11736kI0;
import p000.C12672q11;
import p000.C12722qK1;
import p000.C13650w11;
import p000.C1476WF;
import p000.C40;
import p000.C6709hg;
import p000.D11;
import p000.E11;
import p000.EnumC13878xS0;
import p000.H11;
import p000.InterfaceC13314ty0;
import p000.T41;
import p000.Tn2;
import p000.ZE0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class NativeModulesProxy extends ReactContextBaseJavaModule {
    private static final String EXPORTED_METHODS_KEY = "exportedMethods";
    private static final String MODULES_CONSTANTS_KEY = "modulesConstants";
    private static final String NAME = "NativeUnimoduleProxy";
    private static final String UNDEFINED_METHOD_ERROR = "E_UNDEFINED_METHOD";
    private static final String VIEW_MANAGERS_METADATA_KEY = "viewManagersMetadata";
    private Map<String, Object> cachedConstants;
    private C11736kI0 mKotlinInteropModuleRegistry;
    private E11 mModuleRegistry;

    public NativeModulesProxy(ReactApplicationContext reactApplicationContext, E11 e11) {
        super(reactApplicationContext);
        this.mModuleRegistry = e11;
        H11 h11 = (H11) C40.f1579a.getValue();
        Objects.requireNonNull(h11);
        this.mKotlinInteropModuleRegistry = new C11736kI0(h11, e11, new WeakReference(reactApplicationContext));
    }

    @ReactMethod
    public void callMethod(String str, String str2, ReadableArray readableArray, Promise promise) {
        C11736kI0 c11736kI0 = this.mKotlinInteropModuleRegistry;
        c11736kI0.getClass();
        AbstractC10379bz0.m10865q(str, "name");
        if (!c11736kI0.m31901a().f2361b.containsKey(str)) {
            promise.reject(UNDEFINED_METHOD_ERROR, AbstractC0804Lz.m4594k("Method ", str2, " of Java module ", str, " is undefined."));
            return;
        }
        C11736kI0 c11736kI02 = this.mKotlinInteropModuleRegistry;
        ZE0 ze0 = new ZE0(promise);
        c11736kI02.getClass();
        AbstractC10379bz0.m10865q(str2, "method");
        AbstractC10379bz0.m10865q(readableArray, "arguments");
        try {
            C13650w11 m1434b = c11736kI02.m31901a().m1434b(str);
            if (m1434b != null) {
                Object[] array = readableArray.toArrayList().toArray();
                AbstractC10379bz0.m10864p(array, "toArray(...)");
                m1434b.m35298b(str2, array, ze0);
            } else {
                throw new IllegalArgumentException(("Trying to call '" + str2 + "' on the non-existing module '" + str + "'").toString());
            }
        } catch (CodedException e) {
            ze0.mo8870f(e);
        } catch (Throwable th) {
            ze0.mo8870f(new UnexpectedException(th));
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        Map<String, Object> map = this.cachedConstants;
        if (map != null) {
            return map;
        }
        E11 e11 = this.mModuleRegistry;
        synchronized (e11) {
            if (!e11.f3100c) {
                e11.m1720a();
                e11.f3100c = true;
            }
        }
        C11736kI0 kotlinInteropModuleRegistry = getKotlinInteropModuleRegistry();
        kotlinInteropModuleRegistry.m31902b();
        C6709hg c6709hg = kotlinInteropModuleRegistry.f50746a;
        c6709hg.getClass();
        AbstractC13263th0.m34717h("[ExpoModulesCore] AppContext.onCreate");
        try {
            c6709hg.f46451b.f55444c.m1436f();
            Trace.endSection();
            HashMap hashMap = new HashMap(3);
            hashMap.put(MODULES_CONSTANTS_KEY, new HashMap());
            hashMap.put(EXPORTED_METHODS_KEY, new HashMap());
            C11736kI0 c11736kI0 = this.mKotlinInteropModuleRegistry;
            c11736kI0.getClass();
            AbstractC13263th0.m34717h("[ExpoModulesCore] KotlinInteropModuleRegistry.viewManagersMetadata");
            try {
                D11 m31901a = c11736kI0.m31901a();
                ArrayList arrayList = new ArrayList();
                Iterator it = m31901a.iterator();
                while (it.hasNext()) {
                    C12672q11 c12672q11 = ((C13650w11) it.next()).f59470b;
                    Map map2 = c12672q11.f55266c;
                    ArrayList arrayList2 = new ArrayList(map2.size());
                    for (Map.Entry entry : map2.entrySet()) {
                        String str = (String) entry.getKey();
                        Tn2 tn2 = (Tn2) entry.getValue();
                        arrayList2.add(new Pair(AbstractC10379bz0.m10859k(str, "DEFAULT_MODULE_VIEW") ? c12672q11.f55264a : c12672q11.f55264a + "_" + str, AbstractC11112gW0.m29787f0(new Pair("propsNames", tn2.f14993f))));
                    }
                    AbstractC8539yz.m36252x0(arrayList2, arrayList);
                }
                Map m29447t0 = AbstractC10949fW0.m29447t0(arrayList);
                Trace.endSection();
                hashMap.put(VIEW_MANAGERS_METADATA_KEY, m29447t0);
                T41 t41 = AbstractC1217SF.f13761a;
                t41.getClass();
                t41.m6927t(EnumC13878xS0.f60387c, "✅ Constants were exported", null);
                this.cachedConstants = hashMap;
                return hashMap;
            } catch (Throwable th) {
                throw th;
            }
        } finally {
            Trace.endSection();
        }
    }

    public C11736kI0 getKotlinInteropModuleRegistry() {
        return this.mKotlinInteropModuleRegistry;
    }

    public E11 getModuleRegistry() {
        return this.mModuleRegistry;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    public ReactApplicationContext getReactContext() {
        return getReactApplicationContext();
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        super.invalidate();
        E11 e11 = this.mModuleRegistry;
        e11.getClass();
        ArrayList arrayList = new ArrayList(e11.f3098a.values());
        Iterator it = e11.f3099b.iterator();
        while (it.hasNext()) {
            InterfaceC13314ty0 interfaceC13314ty0 = (InterfaceC13314ty0) ((WeakReference) it.next()).get();
            if (interfaceC13314ty0 != null) {
                arrayList.add(interfaceC13314ty0);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((InterfaceC13314ty0) it2.next()).onDestroy();
        }
        C6709hg c6709hg = this.mKotlinInteropModuleRegistry.f50746a;
        C12722qK1 c12722qK1 = c6709hg.f46451b;
        AbstractC13263th0.m34717h("[ExpoModulesCore] AppContext.onDestroy");
        try {
            WeakReference weakReference = c12722qK1.f55442a;
            D11 d11 = c12722qK1.f55444c;
            ReactApplicationContext reactApplicationContext = (ReactApplicationContext) weakReference.get();
            if (reactApplicationContext != null) {
                reactApplicationContext.removeLifecycleEventListener(c6709hg.f46452c);
            }
            d11.m1435d(A20.f15b);
            d11.f2361b.clear();
            T41 t41 = AbstractC1217SF.f13761a;
            t41.getClass();
            EnumC13878xS0 enumC13878xS0 = EnumC13878xS0.f60387c;
            t41.m6927t(enumC13878xS0, "✅ ModuleRegistry was destroyed", null);
            AbstractC1676ZI.m8932k(c6709hg.f46455f, new ContextDestroyedException(0));
            AbstractC1676ZI.m8932k(c6709hg.f46456g, new ContextDestroyedException(0));
            AbstractC1676ZI.m8932k(c6709hg.f46454e, new ContextDestroyedException(0));
            ((C1476WF) c12722qK1.f55446e.f59469a).f52875a = null;
            c12722qK1.f55447f.m29235c();
            t41.m6927t(enumC13878xS0, "✅ AppContext was destroyed", null);
            Trace.endSection();
            t41.m6927t(enumC13878xS0, "✅ KotlinInteropModuleRegistry was destroyed", null);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public NativeModulesProxy(ReactApplicationContext reactApplicationContext, E11 e11, H11 h11) {
        super(reactApplicationContext);
        this.mModuleRegistry = e11;
        Objects.requireNonNull(h11);
        this.mKotlinInteropModuleRegistry = new C11736kI0(h11, e11, new WeakReference(reactApplicationContext));
    }
}
