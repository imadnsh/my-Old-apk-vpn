package p000;

import android.os.SystemClock;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ZR0 {

    /* renamed from: a */
    public final InterfaceC11974ln0 f19268a;

    public ZR0(InterfaceC11974ln0 interfaceC11974ln0) {
        AbstractC10379bz0.m10865q(interfaceC11974ln0, "platformProvider");
        this.f19268a = interfaceC11974ln0;
    }

    /* renamed from: a */
    public final Map m8963a() {
        Collection collection;
        Object invoke;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String uuid = UUID.randomUUID().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        linkedHashMap.put("log.record.uid", uuid);
        KS0 ks0 = (KS0) this.f19268a;
        YR0.m8606a(linkedHashMap, "ossdk.app_id", (String) ks0.f7941r.getValue());
        YR0.m8606a(linkedHashMap, "ossdk.onesignal_id", (String) ks0.f7942s.getValue());
        YR0.m8606a(linkedHashMap, "ossdk.push_subscription_id", (String) ks0.f7943t.getValue());
        linkedHashMap.put("app.state", ks0.m4125a());
        linkedHashMap.put("process.uptime", String.valueOf(SystemClock.uptimeMillis() - KS0.f7923z));
        String name = Thread.currentThread().getName();
        AbstractC10379bz0.m10864p(name, "getName(...)");
        linkedHashMap.put("thread.name", name);
        try {
            C13338u60 c13338u60 = ((C12357o60) ((InterfaceC13115sm0) ks0.f7924a.invoke())).f53746b;
            C13611vo1 c13611vo1 = c13338u60.f58198a;
            C12523p60 c12523p60 = new C12523p60(c13338u60);
            synchronized (c13611vo1) {
                invoke = c12523p60.invoke();
            }
            collection = (List) invoke;
        } catch (Throwable unused) {
            collection = C12994s00.f56619a;
        }
        if (!collection.isEmpty()) {
            linkedHashMap.put("ossdk.feature_flags", AbstractC8207tz.m34802X0(AbstractC8207tz.m34818n1(collection), ",", null, null, null, 62));
        }
        return AbstractC10949fW0.m29448u0(linkedHashMap);
    }
}
