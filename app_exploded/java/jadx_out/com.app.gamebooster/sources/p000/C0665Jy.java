package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Jy */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0665Jy extends P32 implements Function2 {

    /* renamed from: f */
    public int f7533f;

    /* renamed from: g */
    public /* synthetic */ Object f7534g;

    /* renamed from: h */
    public final /* synthetic */ C0803Ly f7535h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0665Jy(C0803Ly c0803Ly, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f7535h = c0803Ly;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C0665Jy c0665Jy = new C0665Jy(this.f7535h, interfaceC8489yF);
        c0665Jy.f7534g = obj;
        return c0665Jy;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0665Jy) create((InterfaceC9981Yp1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f7533f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC9981Yp1 interfaceC9981Yp1 = (InterfaceC9981Yp1) this.f7534g;
            C0803Ly c0803Ly = this.f7535h;
            C0527Hy c0527Hy = new C0527Hy(c0803Ly, null, 0);
            C8150t7 c8150t7 = new C8150t7(c0803Ly, 11);
            this.f7533f = 1;
            if (AbstractC10402c62.m10987d(interfaceC9981Yp1, null, c0527Hy, c8150t7, this, 3) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
