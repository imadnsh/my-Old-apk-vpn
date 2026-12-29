package p000;

import com.app.gamebooster.Utils;
import kotlin.jvm.functions.Function2;

/* renamed from: Hv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9074Hv0 extends P32 implements Function2 {

    /* renamed from: f */
    public int f6086f;

    /* renamed from: g */
    public final /* synthetic */ C9128Iv0 f6087g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9074Hv0(C9128Iv0 c9128Iv0, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f6087g = c9128Iv0;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C9074Hv0(this.f6087g, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C9074Hv0) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f6086f;
        if (i != 0 && i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        do {
            C9128Iv0 c9128Iv0 = this.f6087g;
            if (c9128Iv0.f6694d != EnumC13305tv0.f58071c) {
                return Ti2.f14964a;
            }
            int m29587r = C10987fk0.m29587r(Utils.getLoadProgress(), 0, 99);
            Integer num = c9128Iv0.f6700j;
            if (num == null || num.intValue() != m29587r) {
                c9128Iv0.f6700j = Integer.valueOf(m29587r);
                if (c9128Iv0.f6704n) {
                    c9128Iv0.f6691a.invoke(Integer.valueOf(m29587r));
                }
            }
            this.f6086f = 1;
        } while (FB1.m2152Y(300L, this) != enumC1281TG);
        return enumC1281TG;
    }
}
