package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: nG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7727nG extends P32 implements Function2 {

    /* renamed from: f */
    public int f53080f;

    /* renamed from: g */
    public final /* synthetic */ C10768eN0 f53081g;

    /* renamed from: h */
    public final /* synthetic */ V31 f53082h;

    /* renamed from: i */
    public final /* synthetic */ O82 f53083i;

    /* renamed from: j */
    public final /* synthetic */ C12694q82 f53084j;

    /* renamed from: k */
    public final /* synthetic */ C10038Zr0 f53085k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7727nG(C10768eN0 c10768eN0, V31 v31, O82 o82, C12694q82 c12694q82, C10038Zr0 c10038Zr0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f53081g = c10768eN0;
        this.f53082h = v31;
        this.f53083i = o82;
        this.f53084j = c12694q82;
        this.f53085k = c10038Zr0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C7727nG(this.f53081g, this.f53082h, this.f53083i, this.f53084j, this.f53085k, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C7727nG) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f53080f;
        C10768eN0 c10768eN0 = this.f53081g;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                C6556fK m31659T = AbstractC11621je0.m31659T(new C1761ab(this.f53082h, 3));
                C0061Av c0061Av = new C0061Av(c10768eN0, this.f53083i, this.f53084j, this.f53085k, 2);
                this.f53080f = 1;
                if (m31659T.collect(c0061Av, this) == enumC1281TG) {
                    return enumC1281TG;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
            }
            Cg2.m1296J(c10768eN0);
            return Ti2.f14964a;
        } catch (Throwable th) {
            Cg2.m1296J(c10768eN0);
            throw th;
        }
    }
}
