package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.Of */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3554Of extends C3668V4 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3554Of(AbstractC3377F0 abstractC3377F0, C4962dh c4962dh) {
        super(abstractC3377F0, c4962dh);
        AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
        AbstractC10379bz0.m10865q(c4962dh, "waterfallInstances");
    }

    /* renamed from: b */
    private final int m19263b(AbstractC3286A abstractC3286A) {
        return abstractC3286A.m17548h().m18517l();
    }

    @Override // com.ironsource.AbstractC3394G
    /* renamed from: a */
    public boolean mo18390a(AbstractC3286A abstractC3286A, C4962dh c4962dh) {
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
        AbstractC10379bz0.m10865q(c4962dh, "waterfallInstances");
        return m19262a(c4962dh) < m19263b(abstractC3286A);
    }

    /* renamed from: a */
    private final int m19262a(C4962dh c4962dh) {
        Integer num;
        List<AbstractC3286A> m21551b = c4962dh.m21551b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : m21551b) {
            if (((AbstractC3286A) obj).m17563x()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Integer valueOf = Integer.valueOf(m19263b((AbstractC3286A) it.next()));
            while (it.hasNext()) {
                Integer valueOf2 = Integer.valueOf(m19263b((AbstractC3286A) it.next()));
                if (valueOf.compareTo(valueOf2) > 0) {
                    valueOf = valueOf2;
                }
            }
            num = valueOf;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return Integer.MAX_VALUE;
    }
}
