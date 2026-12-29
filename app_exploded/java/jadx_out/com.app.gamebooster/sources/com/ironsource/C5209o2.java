package com.ironsource;

import com.ironsource.mediationsdk.C5142d;
import java.util.Iterator;
import java.util.List;
import p000.AbstractC10379bz0;
import p000.C12994s00;

/* renamed from: com.ironsource.o2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5209o2 implements InterfaceC5228p2 {

    /* renamed from: a */
    private final C3440I9 f36807a;

    /* renamed from: b */
    private final C5142d f36808b;

    /* renamed from: c */
    private final C5415x2 f36809c;

    public C5209o2(C3440I9 c3440i9, C5142d c5142d, C5415x2 c5415x2) {
        AbstractC10379bz0.m10865q(c3440i9, "instanceInfo");
        AbstractC10379bz0.m10865q(c5142d, "auctionDataUtils");
        this.f36807a = c3440i9;
        this.f36808b = c5142d;
        this.f36809c = c5415x2;
    }

    @Override // com.ironsource.InterfaceC5228p2
    /* renamed from: a */
    public void mo23198a(String str) {
        List<String> list;
        AbstractC10379bz0.m10865q(str, "methodName");
        C5415x2 c5415x2 = this.f36809c;
        if (c5415x2 == null || (list = c5415x2.m24644b()) == null) {
            list = C12994s00.f56619a;
        }
        m23197a(list, str);
    }

    @Override // com.ironsource.InterfaceC5228p2
    /* renamed from: b */
    public void mo23199b(String str) {
        List<String> list;
        AbstractC10379bz0.m10865q(str, "methodName");
        C5415x2 c5415x2 = this.f36809c;
        if (c5415x2 == null || (list = c5415x2.m24642a()) == null) {
            list = C12994s00.f56619a;
        }
        m23197a(list, str);
    }

    @Override // com.ironsource.InterfaceC5228p2
    /* renamed from: c */
    public void mo23200c(String str) {
        List<String> list;
        AbstractC10379bz0.m10865q(str, "methodName");
        C5415x2 c5415x2 = this.f36809c;
        if (c5415x2 == null || (list = c5415x2.m24646c()) == null) {
            list = C12994s00.f56619a;
        }
        m23197a(list, str);
    }

    /* renamed from: a */
    private final void m23197a(List<String> list, String str) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.f36808b.m22574a(str, this.f36807a.m18603e(), C5142d.m22568b().m22572a(it.next(), this.f36807a.m18603e(), this.f36807a.m18604f(), this.f36807a.m18602d(), "", "", "", ""));
        }
    }
}
