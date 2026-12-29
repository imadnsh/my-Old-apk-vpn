package p000;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: gE1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11077gE1 implements PN0 {

    /* renamed from: a */
    public final /* synthetic */ int f45452a;

    /* renamed from: b */
    public final Object f45453b;

    public /* synthetic */ C11077gE1(Object obj, int i) {
        this.f45452a = i;
        this.f45453b = obj;
    }

    @Override // p000.PN0
    public final void onStateChanged(XN0 xn0, EN0 en0) {
        switch (this.f45452a) {
            case 0:
                HL1 hl1 = (HL1) this.f45453b;
                if (en0 != EN0.ON_CREATE) {
                    throw new AssertionError("Next event must be ON_CREATE");
                }
                xn0.getLifecycle().mo3079b(this);
                Bundle m1857a = hl1.getSavedStateRegistry().m1857a("androidx.savedstate.Restarter");
                if (m1857a == null) {
                    return;
                }
                ArrayList<String> stringArrayList = m1857a.getStringArrayList("classes_to_restore");
                if (stringArrayList == null) {
                    throw new IllegalStateException("SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                }
                for (String str : stringArrayList) {
                    try {
                        Class<? extends U> asSubclass = Class.forName(str, false, C11077gE1.class.getClassLoader()).asSubclass(CL1.class);
                        AbstractC10379bz0.m10862n(asSubclass);
                        try {
                            Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                            declaredConstructor.setAccessible(true);
                            try {
                                Object newInstance = declaredConstructor.newInstance(null);
                                AbstractC10379bz0.m10862n(newInstance);
                                if (!(hl1 instanceof InterfaceC13449uo2)) {
                                    throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + hl1).toString());
                                }
                                C13286to2 viewModelStore = ((InterfaceC13449uo2) hl1).getViewModelStore();
                                EL1 savedStateRegistry = hl1.getSavedStateRegistry();
                                viewModelStore.getClass();
                                LinkedHashMap linkedHashMap = viewModelStore.f58010a;
                                Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                while (it.hasNext()) {
                                    String str2 = (String) it.next();
                                    AbstractC10379bz0.m10865q(str2, "key");
                                    AbstractC12305no2 abstractC12305no2 = (AbstractC12305no2) linkedHashMap.get(str2);
                                    if (abstractC12305no2 != null) {
                                        LV1.m4385i(abstractC12305no2, savedStateRegistry, hl1.getLifecycle());
                                    }
                                }
                                if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                    savedStateRegistry.m1860d();
                                }
                            } catch (Exception e) {
                                throw new RuntimeException(AbstractC8323vk.m35202m("Failed to instantiate ", str), e);
                            }
                        } catch (NoSuchMethodException e2) {
                            throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                        }
                    } catch (ClassNotFoundException e3) {
                        throw new RuntimeException(AbstractC8323vk.m35203n("Class ", str, " wasn't found"), e3);
                    }
                }
                return;
            case 1:
                ComponentActivity componentActivity = (ComponentActivity) this.f45453b;
                ComponentActivity.access$ensureViewModelStore(componentActivity);
                componentActivity.getLifecycle().mo3079b(this);
                return;
            case 2:
                new HashMap();
                InterfaceC8664Af0[] interfaceC8664Af0Arr = (InterfaceC8664Af0[]) this.f45453b;
                if (interfaceC8664Af0Arr.length > 0) {
                    InterfaceC8664Af0 interfaceC8664Af0 = interfaceC8664Af0Arr[0];
                    throw null;
                }
                if (interfaceC8664Af0Arr.length <= 0) {
                    return;
                }
                InterfaceC8664Af0 interfaceC8664Af02 = interfaceC8664Af0Arr[0];
                throw null;
            case 3:
                if (en0 != EN0.ON_CREATE) {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + en0).toString());
                }
                xn0.getLifecycle().mo3079b(this);
                ((AL1) this.f45453b).m156b();
                return;
            default:
                C11771kZ1 c11771kZ1 = (C11771kZ1) this.f45453b;
                switch (AbstractC11282hZ1.f46364a[en0.ordinal()]) {
                    case 1:
                        ((EventDispatcher) c11771kZ1.f57989c).mo85g(new C11445iZ1(LV1.m4349E((ReactContext) c11771kZ1.f57988b), "topWillAppear", c11771kZ1.f57987a, "onWillAppear"));
                        return;
                    case 2:
                        ((EventDispatcher) c11771kZ1.f57989c).mo85g(new C11445iZ1(LV1.m4349E((ReactContext) c11771kZ1.f57988b), "topDidAppear", c11771kZ1.f57987a, "onDidAppear"));
                        return;
                    case 3:
                        ((EventDispatcher) c11771kZ1.f57989c).mo85g(new C11445iZ1(LV1.m4349E((ReactContext) c11771kZ1.f57988b), "topWillDisappear", c11771kZ1.f57987a, "onWillDisappear"));
                        return;
                    case 4:
                        ((EventDispatcher) c11771kZ1.f57989c).mo85g(new C11445iZ1(LV1.m4349E((ReactContext) c11771kZ1.f57988b), "topDidDisappear", c11771kZ1.f57987a, "onDidDisappear"));
                        return;
                    case 5:
                        xn0.getLifecycle().mo3079b(this);
                        return;
                    case 6:
                    case 7:
                        return;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
        }
    }

    public C11077gE1(HN0 hn0, C11771kZ1 c11771kZ1) {
        this.f45452a = 4;
        AbstractC10379bz0.m10865q(hn0, "screenLifecycle");
        AbstractC10379bz0.m10865q(c11771kZ1, "appearanceEventEmitter");
        this.f45453b = c11771kZ1;
        hn0.mo3078a(this);
    }
}
