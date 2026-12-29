package p000;

import android.os.Trace;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.UIConstantsProviderBinding;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* renamed from: fA1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* synthetic */ class C10903fA1 implements UIConstantsProviderBinding.ConstantsForViewManagerProvider, UIConstantsProviderBinding.ConstantsProvider {

    /* renamed from: a */
    public final /* synthetic */ ReactInstance f44686a;

    /* renamed from: b */
    public final /* synthetic */ HashMap f44687b;

    public /* synthetic */ C10903fA1(ReactInstance reactInstance, HashMap hashMap) {
        this.f44686a = reactInstance;
        this.f44687b = hashMap;
    }

    @Override // com.facebook.react.uimanager.UIConstantsProviderBinding.ConstantsProvider
    public NativeMap getConstants() {
        HashMap hashMap = this.f44687b;
        C11066gA1 c11066gA1 = ReactInstance.f26829h;
        C1320Ts c1320Ts = this.f44686a.f26833d;
        ArrayList arrayList = new ArrayList(((HashMap) c1320Ts.m7124Z()).values());
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_START);
        new ArrayList().add("Lazy: " + Boolean.FALSE.toString());
        AbstractC11621je0.m31682i("CreateUIManagerConstants".concat(""));
        try {
            LinkedHashMap m8537s = AbstractC1609YI.m8537s(arrayList, null, hashMap);
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
            HashSet m7127b0 = c1320Ts.m7127b0();
            if (!m7127b0.isEmpty()) {
                m8537s.put("ViewManagerNames", new ArrayList(m7127b0));
                m8537s.put("LazyViewManagersEnabled", Boolean.TRUE);
            }
            WritableNativeMap makeNativeMap = Arguments.makeNativeMap(m8537s);
            AbstractC10379bz0.m10864p(makeNativeMap, "makeNativeMap(...)");
            return makeNativeMap;
        } catch (Throwable th) {
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_CONSTANTS_END);
            throw th;
        }
    }

    @Override // com.facebook.react.uimanager.UIConstantsProviderBinding.ConstantsForViewManagerProvider
    public NativeMap getConstantsForViewManager(String str) {
        HashMap hashMap = this.f44687b;
        C11066gA1 c11066gA1 = ReactInstance.f26829h;
        AbstractC10379bz0.m10865q(str, "viewManagerName");
        ViewManager mo7109G = this.f44686a.f26833d.mo7109G(str);
        if (mo7109G == null) {
            return null;
        }
        IH0 ih0 = new IH0("ReactInstance.getConstantsForViewManager", 1);
        String name = mo7109G.getName();
        AbstractC10379bz0.m10864p(name, "getName(...)");
        ih0.m3441a(name, "ViewManager");
        ih0.m3441a(Boolean.TRUE, "Lazy");
        ih0.m3442b();
        try {
            WritableNativeMap makeNativeMap = Arguments.makeNativeMap(AbstractC1609YI.m8538t(mo7109G, null, hashMap));
            AbstractC10379bz0.m10864p(makeNativeMap, "makeNativeMap(...)");
            return makeNativeMap;
        } finally {
            Trace.endSection();
        }
    }
}
