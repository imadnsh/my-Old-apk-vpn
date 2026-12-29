package p000;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;

/* renamed from: Jb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0631Jb extends P32 implements Function1 {

    /* renamed from: f */
    public C7482jd f7245f;

    /* renamed from: g */
    public TE1 f7246g;

    /* renamed from: h */
    public int f7247h;

    /* renamed from: i */
    public final /* synthetic */ C0844Mb f7248i;

    /* renamed from: j */
    public final /* synthetic */ Object f7249j;

    /* renamed from: k */
    public final /* synthetic */ C11544j62 f7250k;

    /* renamed from: l */
    public final /* synthetic */ long f7251l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0631Jb(C0844Mb c0844Mb, Object obj, C11544j62 c11544j62, long j, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f7248i = c0844Mb;
        this.f7249j = obj;
        this.f7250k = c11544j62;
        this.f7251l = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C0631Jb(this.f7248i, this.f7249j, this.f7250k, this.f7251l, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C0631Jb) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        C7482jd c7482jd;
        TE1 te1;
        C11544j62 c11544j62 = this.f7250k;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f7247h;
        C0844Mb c0844Mb = this.f7248i;
        try {
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                c0844Mb.f9412c.f50151c = (AbstractC7902pd) ((C12278nf2) c0844Mb.f9410a).f53374a.invoke(this.f7249j);
                c0844Mb.f9414e.setValue(c11544j62.f49802c);
                c0844Mb.f9413d.setValue(Boolean.TRUE);
                C7482jd c7482jd2 = c0844Mb.f9412c;
                C7482jd c7482jd3 = new C7482jd(c7482jd2.f50149a, c7482jd2.f50150b.getValue(), AbstractC1609YI.m8524f(c7482jd2.f50151c), c7482jd2.f50152d, Long.MIN_VALUE, c7482jd2.f50154f);
                TE1 te12 = new TE1();
                long j = this.f7251l;
                C0567Ib c0567Ib = new C0567Ib(c0844Mb, c7482jd3, te12, 0);
                this.f7245f = c7482jd3;
                this.f7246g = te12;
                this.f7247h = 1;
                if (AbstractC6490eM.m29060d(c7482jd3, c11544j62, j, c0567Ib, this) == enumC1281TG) {
                    return enumC1281TG;
                }
                c7482jd = c7482jd3;
                te1 = te12;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                te1 = this.f7246g;
                c7482jd = this.f7245f;
                AbstractC13426uh0.m34954S(obj);
            }
            EnumC1564Xc enumC1564Xc = te1.f14597a ? EnumC1564Xc.f17790a : EnumC1564Xc.f17791b;
            C0844Mb.m4752b(c0844Mb);
            return new C6641gd(c7482jd, enumC1564Xc);
        } catch (CancellationException e) {
            C0844Mb.m4752b(c0844Mb);
            throw e;
        }
    }
}
