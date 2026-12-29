package p000;

import java.util.List;

/* renamed from: xC0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13845xC0 extends C13519vC0 {

    /* renamed from: j */
    public final C10908fC0 f60209j;

    /* renamed from: k */
    public final List f60210k;

    /* renamed from: l */
    public final int f60211l;

    /* renamed from: m */
    public int f60212m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13845xC0(AbstractC13190tB0 abstractC13190tB0, C10908fC0 c10908fC0) {
        super(abstractC13190tB0, c10908fC0, (String) null, 12);
        AbstractC10379bz0.m10865q(abstractC13190tB0, "json");
        AbstractC10379bz0.m10865q(c10908fC0, "value");
        this.f60209j = c10908fC0;
        List m34825u1 = AbstractC8207tz.m34825u1(c10908fC0.f44791a.keySet());
        this.f60210k = m34825u1;
        this.f60211l = m34825u1.size() * 2;
        this.f60212m = -1;
    }

    @Override // p000.C13519vC0, p000.AbstractC6404d1
    /* renamed from: R */
    public final String mo28643R(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return (String) this.f60210k.get(i / 2);
    }

    @Override // p000.C13519vC0, p000.AbstractC6404d1
    /* renamed from: T */
    public final OB0 mo28645T() {
        return this.f60209j;
    }

    @Override // p000.C13519vC0
    /* renamed from: Y */
    public final C10908fC0 mo28645T() {
        return this.f60209j;
    }

    @Override // p000.C13519vC0, p000.AbstractC6404d1, p000.InterfaceC7519kC
    /* renamed from: b */
    public final void mo2186b(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
    }

    @Override // p000.C13519vC0, p000.AbstractC6404d1
    /* renamed from: n */
    public final OB0 mo28650n(String str) {
        AbstractC10379bz0.m10865q(str, "tag");
        return this.f60212m % 2 == 0 ? QB0.m5934b(str) : (OB0) AbstractC10949fW0.m29435h0(str, this.f60209j);
    }

    @Override // p000.C13519vC0, p000.InterfaceC7519kC
    /* renamed from: x */
    public final int mo4084x(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        int i = this.f60212m;
        if (i >= this.f60211l - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.f60212m = i2;
        return i2;
    }
}
