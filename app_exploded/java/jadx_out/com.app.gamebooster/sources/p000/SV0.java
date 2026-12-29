package p000;

import java.util.Iterator;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SV0 {
    /* renamed from: a */
    public static void m6736a(Object obj, Object obj2) {
        PV0 pv0 = (PV0) obj;
        if (obj2 != null) {
            throw new ClassCastException();
        }
        if (pv0.isEmpty()) {
            return;
        }
        Iterator it = pv0.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw null;
        }
    }

    /* renamed from: b */
    public static PV0 m6737b(Object obj, Object obj2) {
        PV0 pv0 = (PV0) obj;
        PV0 pv02 = (PV0) obj2;
        if (!pv02.isEmpty()) {
            if (!pv0.f11602a) {
                pv0 = pv0.m5645c();
            }
            pv0.m5644b();
            if (!pv02.isEmpty()) {
                pv0.putAll(pv02);
            }
        }
        return pv0;
    }
}
