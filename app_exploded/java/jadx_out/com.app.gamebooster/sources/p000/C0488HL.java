package p000;

import java.util.Collection;
import kotlin.jvm.functions.Function1;

/* renamed from: HL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0488HL extends EI0 implements Function1 {

    /* renamed from: i */
    public final /* synthetic */ C8754Bx0 f5654i;

    /* renamed from: j */
    public final /* synthetic */ HK0 f5655j;

    /* renamed from: k */
    public final /* synthetic */ InterfaceC1218SG f5656k;

    /* renamed from: l */
    public final /* synthetic */ String f5657l;

    /* renamed from: m */
    public final /* synthetic */ String f5658m;

    /* renamed from: n */
    public final /* synthetic */ int f5659n;

    /* renamed from: o */
    public final /* synthetic */ int f5660o;

    /* renamed from: p */
    public final /* synthetic */ Function1 f5661p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC11588jP1 f5662q;

    /* renamed from: r */
    public final /* synthetic */ C1285TK f5663r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0488HL(C8754Bx0 c8754Bx0, HK0 hk0, InterfaceC1218SG interfaceC1218SG, String str, String str2, int i, int i2, Function1 function1, InterfaceC11588jP1 interfaceC11588jP1, C1285TK c1285tk) {
        super(1);
        this.f5654i = c8754Bx0;
        this.f5655j = hk0;
        this.f5656k = interfaceC1218SG;
        this.f5657l = str;
        this.f5658m = str2;
        this.f5659n = i;
        this.f5660o = i2;
        this.f5661p = function1;
        this.f5662q = interfaceC11588jP1;
        this.f5663r = c1285tk;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        C12394oK0 c12394oK0 = (C12394oK0) obj;
        Iterable iterable = this.f5654i;
        AbstractC10379bz0.m10865q(iterable, "<this>");
        if (iterable instanceof Collection) {
            i = ((Collection) iterable).size();
        } else {
            C8700Ax0 it = iterable.iterator();
            int i2 = 0;
            while (it.f700c) {
                it.next();
                i2++;
                if (i2 < 0) {
                    Uv2.m7521o0();
                    throw null;
                }
            }
            i = i2;
        }
        C8352wB c8352wB = new C8352wB(new C0414GL(this.f5654i, this.f5655j, this.f5656k, this.f5657l, this.f5658m, this.f5659n, this.f5660o, this.f5661p, this.f5662q, this.f5663r), true, 1040623618);
        c12394oK0.f53918g.m2985a(i, new C12229nK0(C12394oK0.f53916h, C10.f1524n, c8352wB));
        return Ti2.f14964a;
    }
}
