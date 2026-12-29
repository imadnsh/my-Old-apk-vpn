package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.AbstractC8272uz;

/* renamed from: com.ironsource.Y0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3718Y0 extends C5285s2 {

    /* renamed from: e */
    private final Map<String, C3466K> f30204e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3718Y0(List<? extends NetworkSettings> list, int i) {
        super(list, i);
        AbstractC10379bz0.m10865q(list, "providers");
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(list, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0 < 16 ? 16 : m29786e0);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(((NetworkSettings) it.next()).getProviderName(), new C3466K(i));
        }
        this.f30204e = linkedHashMap;
    }

    /* renamed from: a */
    public final void m20225a(C4962dh c4962dh) {
        AbstractC10379bz0.m10865q(c4962dh, "waterfallInstances");
        List<AbstractC3286A> m21551b = c4962dh.m21551b();
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(m21551b, 10));
        if (m29786e0 < 16) {
            m29786e0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
        for (AbstractC3286A abstractC3286A : m21551b) {
            linkedHashMap.put(abstractC3286A.m17555p(), abstractC3286A.m17559t());
        }
        m20223a(linkedHashMap);
    }

    @Override // com.ironsource.C5285s2
    /* renamed from: a */
    public String mo20224a(String str) {
        String m18735d;
        AbstractC10379bz0.m10865q(str, "instanceName");
        C3466K c3466k = this.f30204e.get(str);
        return (c3466k == null || (m18735d = c3466k.m18735d()) == null) ? "" : m18735d;
    }

    /* renamed from: a */
    private final void m20223a(Map<String, C3430I> map) {
        for (Map.Entry<String, C3466K> entry : this.f30204e.entrySet()) {
            entry.getValue().m18734a(map.get(entry.getKey()));
        }
    }
}
