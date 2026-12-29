package com.ironsource;

import com.ironsource.C3503M0;
import com.ironsource.mediationsdk.IronSource;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.C12994s00;

/* renamed from: com.ironsource.P5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3562P5 implements InterfaceC3485L0 {

    /* renamed from: a */
    private final IronSource.EnumC5137a f29567a;

    /* renamed from: b */
    private final C3503M0 f29568b;

    /* renamed from: c */
    private final List<InterfaceC3485L0> f29569c;

    /* renamed from: d */
    private final C5254q9 f29570d;

    /* renamed from: e */
    private final C3568Pb f29571e;

    /* renamed from: f */
    private final C3339Cg f29572f;

    /* renamed from: g */
    private final C5064j2 f29573g;

    /* renamed from: h */
    private final C3520N f29574h;

    /* renamed from: i */
    private final C3411Gg f29575i;

    /* renamed from: j */
    private final C5239pd f29576j;

    public C3562P5(IronSource.EnumC5137a enumC5137a, C3503M0.b bVar, List<? extends InterfaceC3485L0> list, AbstractC3308B3 abstractC3308B3) {
        AbstractC10379bz0.m10865q(enumC5137a, C5216o9.f36907f);
        AbstractC10379bz0.m10865q(bVar, "level");
        AbstractC10379bz0.m10865q(list, "eventsInterfaces");
        this.f29567a = enumC5137a;
        C3503M0 c3503m0 = new C3503M0(enumC5137a, bVar, this, abstractC3308B3);
        this.f29568b = c3503m0;
        this.f29569c = AbstractC8207tz.m34826v1(list);
        C5254q9 c5254q9 = c3503m0.f28914e;
        AbstractC10379bz0.m10864p(c5254q9, "init");
        this.f29570d = c5254q9;
        C3568Pb c3568Pb = c3503m0.f28915f;
        AbstractC10379bz0.m10864p(c3568Pb, "load");
        this.f29571e = c3568Pb;
        C3339Cg c3339Cg = c3503m0.f28916g;
        AbstractC10379bz0.m10864p(c3339Cg, "token");
        this.f29572f = c3339Cg;
        C5064j2 c5064j2 = c3503m0.f28917h;
        AbstractC10379bz0.m10864p(c5064j2, C3629T1.f29868f);
        this.f29573g = c5064j2;
        C3520N c3520n = c3503m0.f28918i;
        AbstractC10379bz0.m10864p(c3520n, "adInteraction");
        this.f29574h = c3520n;
        C3411Gg c3411Gg = c3503m0.f28919j;
        AbstractC10379bz0.m10864p(c3411Gg, "troubleshoot");
        this.f29575i = c3411Gg;
        C5239pd c5239pd = c3503m0.f28920k;
        AbstractC10379bz0.m10864p(c5239pd, "operational");
        this.f29576j = c5239pd;
    }

    /* renamed from: a */
    public final C3520N m19304a() {
        return this.f29574h;
    }

    /* renamed from: b */
    public final C5064j2 m19307b() {
        return this.f29573g;
    }

    /* renamed from: c */
    public final List<InterfaceC3485L0> m19308c() {
        return this.f29569c;
    }

    /* renamed from: d */
    public final C5254q9 m19309d() {
        return this.f29570d;
    }

    /* renamed from: e */
    public final C3568Pb m19310e() {
        return this.f29571e;
    }

    /* renamed from: f */
    public final C5239pd m19311f() {
        return this.f29576j;
    }

    /* renamed from: g */
    public final C3339Cg m19312g() {
        return this.f29572f;
    }

    /* renamed from: h */
    public final C3411Gg m19313h() {
        return this.f29575i;
    }

    @Override // com.ironsource.InterfaceC3485L0
    /* renamed from: a */
    public Map<String, Object> mo17867a(EnumC3449J0 enumC3449J0) {
        AbstractC10379bz0.m10865q(enumC3449J0, "event");
        HashMap hashMap = new HashMap();
        Iterator<InterfaceC3485L0> it = this.f29569c.iterator();
        while (it.hasNext()) {
            Map<String, Object> mo17867a = it.next().mo17867a(enumC3449J0);
            AbstractC10379bz0.m10864p(mo17867a, "getEventsAdditionalDataMap(...)");
            hashMap.putAll(mo17867a);
        }
        return hashMap;
    }

    /* renamed from: a */
    public final void m19305a(InterfaceC3485L0 interfaceC3485L0) {
        AbstractC10379bz0.m10865q(interfaceC3485L0, "eventInterface");
        this.f29569c.add(interfaceC3485L0);
    }

    /* renamed from: a */
    public final void m19306a(boolean z) {
        if (z) {
            this.f29571e.m19349a(true);
        } else {
            if (!z) {
                if (this.f29567a == IronSource.EnumC5137a.BANNER) {
                    this.f29571e.m19356d();
                    return;
                } else {
                    this.f29571e.m19349a(false);
                    return;
                }
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public /* synthetic */ C3562P5(IronSource.EnumC5137a enumC5137a, C3503M0.b bVar, List list, AbstractC3308B3 abstractC3308B3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC5137a, bVar, (i & 4) != 0 ? C12994s00.f56619a : list, (i & 8) != 0 ? null : abstractC3308B3);
    }
}
