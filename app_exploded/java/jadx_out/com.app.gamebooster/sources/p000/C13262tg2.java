package p000;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: tg2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C13262tg2 {

    /* renamed from: a */
    public final LinkedHashMap f57908a;

    public C13262tg2(LinkedHashMap linkedHashMap) {
        this.f57908a = linkedHashMap;
    }

    /* renamed from: a */
    public final C13262tg2 m34680a() {
        LinkedHashMap linkedHashMap = this.f57908a;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC11112gW0.m29786e0(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            RA0 ra0 = (RA0) entry.getValue();
            linkedHashMap2.put(key, new RA0(ra0.f12931a, ra0.f12932b, ra0.f12933c, true));
        }
        return new C13262tg2(linkedHashMap2);
    }
}
