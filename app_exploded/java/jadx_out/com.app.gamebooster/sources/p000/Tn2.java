package p000;

import android.content.Context;
import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import expo.modules.adapters.react.NativeModulesProxy;
import expo.modules.kotlin.exception.CodedException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Tn2 {

    /* renamed from: a */
    public final String f14988a;

    /* renamed from: b */
    public final C2025ca f14989b;

    /* renamed from: c */
    public final Class f14990c;

    /* renamed from: d */
    public final Map f14991d;

    /* renamed from: e */
    public final List f14992e;

    /* renamed from: f */
    public final List f14993f;

    public Tn2(String str, C2025ca c2025ca, Class cls, LinkedHashMap linkedHashMap, List list) {
        AbstractC10379bz0.m10865q(linkedHashMap, "props");
        this.f14988a = str;
        this.f14989b = c2025ca;
        this.f14990c = cls;
        this.f14991d = linkedHashMap;
        this.f14992e = list;
        this.f14993f = AbstractC8207tz.m34825u1(linkedHashMap.keySet());
    }

    /* renamed from: a */
    public static void m7099a(View view, CodedException codedException) {
        Object obj;
        Object obj2;
        C9136Iz0 c9136Iz0;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        Context context = view.getContext();
        NativeModulesProxy nativeModulesProxy = null;
        ReactContext reactContext = context instanceof ReactContext ? (ReactContext) context : null;
        if (reactContext == null) {
            return;
        }
        if (reactContext.isBridgeless()) {
            Collection<NativeModule> nativeModules = ((S92) reactContext).f13719a.getNativeModules();
            if (nativeModules != null) {
                Iterator<T> it = nativeModules.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    } else {
                        obj2 = it.next();
                        if (((NativeModule) obj2) instanceof NativeModulesProxy) {
                            break;
                        }
                    }
                }
                obj = (NativeModule) obj2;
            } else {
                obj = null;
            }
            if (obj instanceof NativeModulesProxy) {
                nativeModulesProxy = (NativeModulesProxy) obj;
            }
        } else {
            CatalystInstance catalystInstance = reactContext.getCatalystInstance();
            Object nativeModule = catalystInstance != null ? catalystInstance.getNativeModule("NativeUnimoduleProxy") : null;
            if (nativeModule instanceof NativeModulesProxy) {
                nativeModulesProxy = (NativeModulesProxy) nativeModule;
            }
        }
        if (nativeModulesProxy == null || (c9136Iz0 = (C9136Iz0) nativeModulesProxy.getKotlinInteropModuleRegistry().f50746a.f46459j.getValue()) == null) {
            return;
        }
        c9136Iz0.m3715d(codedException);
    }
}
