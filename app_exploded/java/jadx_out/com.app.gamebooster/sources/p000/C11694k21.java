package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: k21, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11694k21 extends P32 implements Function2 {

    /* renamed from: f */
    public int f50556f;

    /* renamed from: g */
    public /* synthetic */ Object f50557g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC8203tv f50558h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11694k21(InterfaceC8203tv interfaceC8203tv, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f50558h = interfaceC8203tv;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C11694k21 c11694k21 = new C11694k21(this.f50558h, interfaceC8489yF);
        c11694k21.f50557g = obj;
        return c11694k21;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C11694k21) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        ZA0 za0;
        Throwable th;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f50556f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C14217zZ1 m34687G = AbstractC13263th0.m34687G((InterfaceC1218SG) this.f50557g, null, null, new C11531j21(2, null), 3);
            try {
                InterfaceC8203tv interfaceC8203tv = this.f50558h;
                this.f50557g = m34687G;
                this.f50556f = 1;
                Object mo129d = interfaceC8203tv.mo129d(this);
                if (mo129d == enumC1281TG) {
                    return enumC1281TG;
                }
                za0 = m34687G;
                obj = mo129d;
            } catch (Throwable th2) {
                za0 = m34687G;
                th = th2;
                za0.mo8854c(null);
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            za0 = (ZA0) this.f50557g;
            try {
                AbstractC13426uh0.m34954S(obj);
            } catch (Throwable th3) {
                th = th3;
                za0.mo8854c(null);
                throw th;
            }
        }
        C11368i21 c11368i21 = (C11368i21) obj;
        za0.mo8854c(null);
        return c11368i21;
    }
}
