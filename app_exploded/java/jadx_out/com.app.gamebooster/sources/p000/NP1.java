package p000;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class NP1 {

    /* renamed from: a */
    public static final AtomicInteger f10120a = new AtomicInteger(0);

    /* renamed from: a */
    public static final void m4971a(C10537cx0 c10537cx0, KP1 kp1) {
        C7826oi c7826oi = c10537cx0.f42951c;
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(kp1, 10));
        if (m29786e0 < 16) {
            m29786e0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
        Iterator it = kp1.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(((XP1) entry.getKey()).f17645a, entry.getValue());
        }
        c7826oi.m33063c(linkedHashMap, "properties");
    }

    /* renamed from: b */
    public static final InterfaceC11202h11 m4972b(InterfaceC11202h11 interfaceC11202h11, Function1 function1) {
        return interfaceC11202h11.then(new C0324Ex(function1));
    }

    /* renamed from: c */
    public static final InterfaceC11202h11 m4973c(InterfaceC11202h11 interfaceC11202h11, boolean z, Function1 function1) {
        return interfaceC11202h11.then(new C6449dh(function1, z));
    }
}
