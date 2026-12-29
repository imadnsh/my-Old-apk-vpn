package p000;

import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactContext;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Kh2 implements InterfaceC13314ty0 {

    /* renamed from: a */
    public ReactContext f8119a;

    /* renamed from: b */
    public WeakHashMap f8120b;

    @Override // p000.InterfaceC13314ty0
    /* renamed from: a */
    public final List mo4162a() {
        return Arrays.asList(Kh2.class, Kh2.class, Kh2.class);
    }

    @Override // p000.InterfaceC13314ty0
    public final void onDestroy() {
        WeakHashMap weakHashMap = this.f8120b;
        Iterator it = new ArrayList(weakHashMap.values()).iterator();
        while (it.hasNext()) {
            ((LifecycleEventListener) it.next()).onHostDestroy();
        }
        Iterator it2 = weakHashMap.values().iterator();
        while (it2.hasNext()) {
            this.f8119a.removeLifecycleEventListener((LifecycleEventListener) it2.next());
        }
        weakHashMap.clear();
    }
}
