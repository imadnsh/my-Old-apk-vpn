package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Sk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9647Sk1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f14102f;

    /* renamed from: g */
    public /* synthetic */ Object f14103g;

    /* renamed from: h */
    public final /* synthetic */ AbstractC9917Xk1 f14104h;

    /* renamed from: i */
    public final /* synthetic */ int f14105i;

    /* renamed from: j */
    public final /* synthetic */ float f14106j;

    /* renamed from: k */
    public final /* synthetic */ InterfaceC6771id f14107k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9647Sk1(AbstractC9917Xk1 abstractC9917Xk1, int i, float f, InterfaceC6771id interfaceC6771id, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f14104h = abstractC9917Xk1;
        this.f14105i = i;
        this.f14106j = f;
        this.f14107k = interfaceC6771id;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C9647Sk1 c9647Sk1 = new C9647Sk1(this.f14104h, this.f14105i, this.f14106j, this.f14107k, interfaceC8489yF);
        c9647Sk1.f14103g = obj;
        return c9647Sk1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9647Sk1) create((FN1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        int i;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i2 = this.f14102f;
        Ti2 ti2 = Ti2.f14964a;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return ti2;
        }
        AbstractC13426uh0.m34954S(obj);
        FN1 fn1 = (FN1) this.f14103g;
        AbstractC9917Xk1 abstractC9917Xk1 = this.f14104h;
        C12888rM0 c12888rM0 = new C12888rM0(fn1, abstractC9917Xk1, 1);
        this.f14102f = 1;
        float f = AbstractC10025Zk1.f19555a;
        int i3 = this.f14105i;
        abstractC9917Xk1.f17967s.m4511i(abstractC9917Xk1.m8256k(new Integer(i3).intValue()));
        boolean z = i3 > abstractC9917Xk1.f17953e;
        int m33802e = (c12888rM0.m33802e() - abstractC9917Xk1.f17953e) + 1;
        if (((z && i3 > c12888rM0.m33802e()) || (!z && i3 < abstractC9917Xk1.f17953e)) && Math.abs(i3 - abstractC9917Xk1.f17953e) >= 3) {
            if (z) {
                i = i3 - m33802e;
                int i4 = abstractC9917Xk1.f17953e;
                if (i < i4) {
                    i = i4;
                }
            } else {
                int i5 = m33802e + i3;
                i = abstractC9917Xk1.f17953e;
                if (i5 <= i) {
                    i = i5;
                }
            }
            c12888rM0.m33803f(i);
        }
        Object m29063g = AbstractC6490eM.m29063g(c12888rM0.m33799b(i3) + this.f14106j, this.f14107k, new C6719hq(12, new VE1(), c12888rM0), this, 4);
        if (m29063g != enumC1281TG) {
            m29063g = ti2;
        }
        return m29063g == enumC1281TG ? enumC1281TG : ti2;
    }
}
