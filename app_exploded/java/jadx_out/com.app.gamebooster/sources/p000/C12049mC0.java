package p000;

/* renamed from: mC0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C12049mC0 extends AbstractC6404d1 {

    /* renamed from: f */
    public final OB0 f52195f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12049mC0(AbstractC13190tB0 abstractC13190tB0, OB0 ob0, String str) {
        super(abstractC13190tB0, str);
        AbstractC10379bz0.m10865q(abstractC13190tB0, "json");
        AbstractC10379bz0.m10865q(ob0, "value");
        this.f52195f = ob0;
        this.f42974a.add("primitive");
    }

    @Override // p000.AbstractC6404d1
    /* renamed from: T */
    public final OB0 mo28645T() {
        return this.f52195f;
    }

    @Override // p000.AbstractC6404d1
    /* renamed from: n */
    public final OB0 mo28650n(String str) {
        AbstractC10379bz0.m10865q(str, "tag");
        if (str == "primitive") {
            return this.f52195f;
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag");
    }

    @Override // p000.InterfaceC7519kC
    /* renamed from: x */
    public final int mo4084x(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return 0;
    }
}
