package p000;

import android.os.Trace;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.BaseViewManager;
import expo.modules.adapters.react.FabricComponentsRegistry;
import expo.modules.adapters.react.ModuleRegistryReadyNotifier;
import expo.modules.adapters.react.NativeModulesProxy;
import expo.modules.adapters.react.ReactAdapterPackage;
import expo.modules.kotlin.ExpoBridgeModule;
import expo.modules.kotlin.views.GroupViewManagerWrapper;
import expo.modules.kotlin.views.SimpleViewManagerWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class F11 implements InterfaceC12047mB1 {

    /* renamed from: a */
    public C9076Hw0 f3914a;

    /* renamed from: b */
    public ReactAdapterPackage f3915b;

    /* renamed from: c */
    public NativeModulesProxy f3916c;

    /* renamed from: d */
    public ArrayList f3917d;

    /* renamed from: e */
    public FabricComponentsRegistry f3918e;

    /* renamed from: a */
    public final synchronized NativeModulesProxy m2064a(ReactApplicationContext reactApplicationContext, E11 e11) {
        try {
            NativeModulesProxy nativeModulesProxy = this.f3916c;
            if (nativeModulesProxy != null && nativeModulesProxy.getReactContext() != reactApplicationContext) {
                this.f3916c = null;
            }
            if (this.f3916c == null) {
                NativeModulesProxy nativeModulesProxy2 = new NativeModulesProxy(reactApplicationContext, e11 != null ? e11 : this.f3914a.m3375z(reactApplicationContext));
                this.f3916c = nativeModulesProxy2;
                C11736kI0 kotlinInteropModuleRegistry = nativeModulesProxy2.getKotlinInteropModuleRegistry();
                NativeModulesProxy nativeModulesProxy3 = this.f3916c;
                kotlinInteropModuleRegistry.getClass();
                AbstractC10379bz0.m10865q(nativeModulesProxy3, "proxyModule");
                kotlinInteropModuleRegistry.f50746a.f46457h = new WeakReference(nativeModulesProxy3);
            }
            if (e11 != null && e11 != this.f3916c.getModuleRegistry()) {
                AbstractC1217SF.f13761a.m6923p("❌ NativeModuleProxy was configured with a different instance of the modules registry.", null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f3916c;
    }

    @Override // p000.InterfaceC12047mB1
    public final List createNativeModules(ReactApplicationContext reactApplicationContext) {
        NativeModulesProxy m2064a = m2064a(reactApplicationContext, null);
        E11 moduleRegistry = m2064a.getModuleRegistry();
        Iterator it = this.f3915b.mo7087e(reactApplicationContext).iterator();
        while (it.hasNext()) {
            moduleRegistry.m1721b((InterfaceC13314ty0) it.next());
        }
        ArrayList arrayList = new ArrayList(2);
        NativeModulesProxy m2064a2 = m2064a(reactApplicationContext, moduleRegistry);
        arrayList.add(m2064a2);
        arrayList.add(new ModuleRegistryReadyNotifier(moduleRegistry));
        Iterator it2 = ((C13191tB1) moduleRegistry.f3098a.get(C13191tB1.class)).f57604a.iterator();
        while (it2.hasNext()) {
            arrayList.addAll(((InterfaceC12047mB1) it2.next()).createNativeModules(reactApplicationContext));
        }
        arrayList.add(new ExpoBridgeModule(reactApplicationContext, new WeakReference(m2064a2)));
        if (this.f3917d == null) {
            return arrayList;
        }
        C11736kI0 kotlinInteropModuleRegistry = m2064a.getKotlinInteropModuleRegistry();
        ArrayList arrayList2 = this.f3917d;
        kotlinInteropModuleRegistry.getClass();
        AbstractC10379bz0.m10865q(arrayList2, "viewWrapperHolders");
        AbstractC13263th0.m34717h("[ExpoModulesCore] KotlinInteropModuleRegistry.updateModuleHoldersInViewManagers");
        try {
            ArrayList arrayList3 = new ArrayList(AbstractC8272uz.m35021t0(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((InterfaceC12308np2) it3.next()).getViewWrapperDelegate());
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                C10838eo2 c10838eo2 = (C10838eo2) it4.next();
                C13650w11 m1434b = kotlinInteropModuleRegistry.m31901a().m1434b(c10838eo2.f44414a.f59470b.f55264a);
                if (m1434b == null) {
                    throw new IllegalArgumentException(("Cannot update the module holder for " + c10838eo2.f44414a.f59470b.f55264a + ".").toString());
                }
                c10838eo2.f44414a = m1434b;
            }
            Trace.endSection();
            return arrayList;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // p000.InterfaceC12047mB1
    public final List createViewManagers(ReactApplicationContext reactApplicationContext) {
        BaseViewManager simpleViewManagerWrapper;
        C9076Hw0 c9076Hw0 = this.f3914a;
        HashSet hashSet = (HashSet) c9076Hw0.f6091c;
        if (hashSet == null) {
            c9076Hw0.f6091c = new HashSet();
            for (InterfaceC9699Tj1 interfaceC9699Tj1 : (List) c9076Hw0.f6090b) {
                if (interfaceC9699Tj1 instanceof InterfaceC12047mB1) {
                    ((HashSet) c9076Hw0.f6091c).addAll(((InterfaceC12047mB1) interfaceC9699Tj1).createViewManagers(reactApplicationContext));
                }
            }
            hashSet = (HashSet) c9076Hw0.f6091c;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        NativeModulesProxy m2064a = m2064a(reactApplicationContext, null);
        Objects.requireNonNull(m2064a);
        C11736kI0 kotlinInteropModuleRegistry = m2064a.getKotlinInteropModuleRegistry();
        kotlinInteropModuleRegistry.getClass();
        AbstractC13263th0.m34717h("[ExpoModulesCore] KotlinInteropModuleRegistry.exportViewManagers");
        try {
            D11 m31901a = kotlinInteropModuleRegistry.m31901a();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = m31901a.iterator();
            while (it.hasNext()) {
                C13650w11 c13650w11 = (C13650w11) it.next();
                Map map = c13650w11.f59470b.f55266c;
                ArrayList arrayList3 = new ArrayList(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    Tn2 tn2 = (Tn2) entry.getValue();
                    C10838eo2 c10838eo2 = new C10838eo2(c13650w11, tn2, AbstractC10379bz0.m10859k(str, "DEFAULT_MODULE_VIEW") ? c13650w11.f59470b.f55264a : null);
                    int ordinal = (ViewGroup.class.isAssignableFrom(tn2.f14990c) ? EnumC10511co2.f22785b : EnumC10511co2.f22784a).ordinal();
                    if (ordinal == 0) {
                        simpleViewManagerWrapper = new SimpleViewManagerWrapper(c10838eo2);
                    } else {
                        if (ordinal != 1) {
                            throw new NoWhenBranchMatchedException();
                        }
                        simpleViewManagerWrapper = new GroupViewManagerWrapper(c10838eo2);
                    }
                    arrayList3.add(simpleViewManagerWrapper);
                }
                AbstractC8539yz.m36252x0(arrayList3, arrayList2);
            }
            Trace.endSection();
            AbstractC13263th0.m34717h("[ExpoModulesCore] KotlinInteropModuleRegistry.extractViewManagersDelegateHolders");
            try {
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (next instanceof InterfaceC12308np2) {
                        arrayList4.add(next);
                    }
                }
                Trace.endSection();
                this.f3917d = arrayList4;
                arrayList.addAll(arrayList2);
                this.f3918e = new FabricComponentsRegistry(arrayList2);
                return arrayList;
            } finally {
                Trace.endSection();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
