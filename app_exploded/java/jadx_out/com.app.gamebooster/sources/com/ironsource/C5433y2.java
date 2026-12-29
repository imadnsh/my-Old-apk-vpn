package com.ironsource;

import com.ironsource.mediationsdk.C5161e;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p000.AbstractC10379bz0;
import p000.RunnableC11393iA2;

/* renamed from: com.ironsource.y2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5433y2 implements InterfaceC5277rd {

    /* renamed from: a */
    private final C4908b1 f38220a;

    /* renamed from: b */
    private final C5161e f38221b;

    /* renamed from: c */
    private boolean f38222c;

    public C5433y2(C4908b1 c4908b1, C5161e c5161e) {
        AbstractC10379bz0.m10865q(c4908b1, "adTools");
        AbstractC10379bz0.m10865q(c5161e, "auctionHandler");
        this.f38220a = c4908b1;
        this.f38221b = c5161e;
    }

    @Override // com.ironsource.InterfaceC5277rd
    /* renamed from: a */
    public void mo23584a(AbstractC3286A abstractC3286A, String str, C3387Fa c3387Fa) {
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
        AbstractC10379bz0.m10865q(c3387Fa, "publisherDataHolder");
        this.f38221b.m22709a(abstractC3286A.m17548h(), abstractC3286A.m17557r(), abstractC3286A.m17553m(), str);
        m24721a(c3387Fa, abstractC3286A);
    }

    @Override // com.ironsource.InterfaceC5277rd
    /* renamed from: a */
    public void mo23585a(List<? extends AbstractC3286A> list, AbstractC3286A abstractC3286A) {
        AbstractC10379bz0.m10865q(list, "waterfallInstances");
        AbstractC10379bz0.m10865q(abstractC3286A, "winnerInstance");
        if (this.f38222c) {
            return;
        }
        this.f38222c = true;
        C3415H2 m17548h = abstractC3286A.m17548h();
        this.f38221b.m22708a(m17548h, abstractC3286A.m17557r(), abstractC3286A.m17553m());
        ArrayList<String> arrayList = new ArrayList<>();
        ConcurrentHashMap<String, C3415H2> concurrentHashMap = new ConcurrentHashMap<>();
        for (AbstractC3286A abstractC3286A2 : list) {
            arrayList.add(abstractC3286A2.m17555p());
            concurrentHashMap.put(abstractC3286A2.m17555p(), abstractC3286A2.m17548h());
        }
        this.f38221b.m22710a(arrayList, concurrentHashMap, abstractC3286A.m17557r(), abstractC3286A.m17553m(), m17548h);
    }

    /* renamed from: a */
    private final void m24721a(C3387Fa c3387Fa, AbstractC3286A abstractC3286A) {
        C5216o9 c5216o9 = new C5216o9(abstractC3286A.mo17545e());
        Iterator it = new HashSet(c3387Fa.m18353a()).iterator();
        while (it.hasNext()) {
            this.f38220a.m18883b(new RunnableC11393iA2(this, (ImpressionDataListener) it.next(), c5216o9, 19));
            this.f38220a.m24638f().m19313h().m18456a(c5216o9);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m24722a(C5433y2 c5433y2, ImpressionDataListener impressionDataListener, C5216o9 c5216o9) {
        IronLog.CALLBACK.verbose(C5413x0.m24624a(c5433y2.f38220a, "onImpressionSuccess ".concat(impressionDataListener.getClass().getSimpleName()), (String) null, 2, (Object) null));
        impressionDataListener.onImpressionSuccess(c5216o9);
    }
}
