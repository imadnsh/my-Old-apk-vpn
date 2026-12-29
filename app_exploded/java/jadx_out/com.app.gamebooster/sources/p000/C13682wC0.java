package p000;

/* renamed from: wC0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C13682wC0 extends AbstractC6404d1 {

    /* renamed from: f */
    public final C14005yB0 f59586f;

    /* renamed from: g */
    public final int f59587g;

    /* renamed from: h */
    public int f59588h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13682wC0(AbstractC13190tB0 abstractC13190tB0, C14005yB0 c14005yB0) {
        super(abstractC13190tB0, null);
        AbstractC10379bz0.m10865q(abstractC13190tB0, "json");
        AbstractC10379bz0.m10865q(c14005yB0, "value");
        this.f59586f = c14005yB0;
        this.f59587g = c14005yB0.f60956a.size();
        this.f59588h = -1;
    }

    @Override // p000.AbstractC6404d1
    /* renamed from: R */
    public final String mo28643R(AQ1 aq1, int i) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return String.valueOf(i);
    }

    @Override // p000.AbstractC6404d1
    /* renamed from: T */
    public final OB0 mo28645T() {
        return this.f59586f;
    }

    @Override // p000.AbstractC6404d1
    /* renamed from: n */
    public final OB0 mo28650n(String str) {
        AbstractC10379bz0.m10865q(str, "tag");
        return (OB0) this.f59586f.f60956a.get(Integer.parseInt(str));
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: x */
    public final int mo4084x(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        int i = this.f59588h;
        if (i >= this.f59587g - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.f59588h = i2;
        return i2;
    }
}
