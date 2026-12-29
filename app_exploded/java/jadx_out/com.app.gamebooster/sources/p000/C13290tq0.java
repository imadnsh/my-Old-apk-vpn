package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: tq0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13290tq0 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ int f58015i = 0;

    /* renamed from: j */
    public final /* synthetic */ String f58016j;

    /* renamed from: k */
    public final /* synthetic */ InterfaceC11202h11 f58017k;

    /* renamed from: l */
    public final /* synthetic */ long f58018l;

    /* renamed from: m */
    public final /* synthetic */ int f58019m;

    /* renamed from: n */
    public final /* synthetic */ Object f58020n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13290tq0(C9714Tr0 c9714Tr0, String str, InterfaceC11202h11 interfaceC11202h11, long j, int i, int i2) {
        super(2);
        this.f58020n = c9714Tr0;
        this.f58016j = str;
        this.f58017k = interfaceC11202h11;
        this.f58018l = j;
        this.f58019m = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f58015i) {
            case 0:
                ((Number) obj2).intValue();
                C9714Tr0 c9714Tr0 = (C9714Tr0) this.f58020n;
                AbstractC13453uq0.m34995a(c9714Tr0, this.f58016j, this.f58017k, this.f58018l, (InterfaceC1537XB) obj, Cg2.m1345r0(1), this.f58019m);
                break;
            default:
                ((Number) obj2).intValue();
                AbstractC11317hl1 abstractC11317hl1 = (AbstractC11317hl1) this.f58020n;
                AbstractC13453uq0.m34996b(abstractC11317hl1, this.f58016j, this.f58017k, this.f58018l, (InterfaceC1537XB) obj, Cg2.m1345r0(this.f58019m | 1));
                break;
        }
        return Ti2.f14964a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13290tq0(AbstractC11317hl1 abstractC11317hl1, String str, InterfaceC11202h11 interfaceC11202h11, long j, int i) {
        super(2);
        this.f58020n = abstractC11317hl1;
        this.f58016j = str;
        this.f58017k = interfaceC11202h11;
        this.f58018l = j;
        this.f58019m = i;
    }
}
