package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Av0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8696Av0 extends P32 implements Function2 {

    /* renamed from: f */
    public /* synthetic */ Object f665f;

    /* renamed from: g */
    public final /* synthetic */ C9128Iv0 f666g;

    /* renamed from: h */
    public final /* synthetic */ Q51 f667h;

    /* renamed from: i */
    public final /* synthetic */ int f668i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8696Av0(C9128Iv0 c9128Iv0, Q51 q51, int i, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f666g = c9128Iv0;
        this.f667h = q51;
        this.f668i = i;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C8696Av0 c8696Av0 = new C8696Av0(this.f666g, this.f667h, this.f668i, interfaceC8489yF);
        c8696Av0.f665f = obj;
        return c8696Av0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C8696Av0 c8696Av0 = (C8696Av0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2);
        Ti2 ti2 = Ti2.f14964a;
        c8696Av0.invokeSuspend(ti2);
        return ti2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        InterfaceC1218SG interfaceC1218SG = (InterfaceC1218SG) this.f665f;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        AbstractC13426uh0.m34954S(obj);
        C9128Iv0 c9128Iv0 = this.f666g;
        EnumC13305tv0 enumC13305tv0 = c9128Iv0.f6694d;
        EnumC13305tv0 enumC13305tv02 = EnumC13305tv0.f58069a;
        Ti2 ti2 = Ti2.f14964a;
        Q51 q51 = this.f667h;
        if (enumC13305tv0 != enumC13305tv02) {
            q51.invoke(C9182Jv0.f7514a);
            return ti2;
        }
        c9128Iv0.f6694d = EnumC13305tv0.f58070b;
        c9128Iv0.f6695e = q51;
        c9128Iv0.f6697g = false;
        c9128Iv0.f6700j = null;
        c9128Iv0.m3698c();
        C14217zZ1 c14217zZ1 = c9128Iv0.f6702l;
        if (c14217zZ1 != null) {
            c14217zZ1.mo8854c(null);
        }
        C0027AP c0027ap = AbstractC0624JU.f7176a;
        c9128Iv0.f6702l = AbstractC13263th0.m34687G(interfaceC1218SG, ExecutorC0554IO.f6345b, null, new C14281zv0(c9128Iv0, this.f668i, null), 2);
        return ti2;
    }
}
