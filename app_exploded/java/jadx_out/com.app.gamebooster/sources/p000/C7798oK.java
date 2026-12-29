package p000;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* renamed from: oK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7798oK extends P32 implements Function1 {

    /* renamed from: f */
    public Throwable f53913f;

    /* renamed from: g */
    public int f53914g;

    /* renamed from: h */
    public final /* synthetic */ C0022AK f53915h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7798oK(C0022AK c0022ak, InterfaceC8489yF interfaceC8489yF) {
        super(1, interfaceC8489yF);
        this.f53915h = c0022ak;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
        return new C7798oK(this.f53915h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C7798oK) create((InterfaceC8489yF) obj)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        AbstractC10221b02 abstractC10221b02;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f53914g;
        C0022AK c0022ak = this.f53915h;
        try {
        } catch (Throwable th2) {
            VU1 m143g = c0022ak.m143g();
            this.f53913f = th2;
            this.f53914g = 2;
            Integer m7631a = m143g.m7631a();
            if (m7631a != enumC1281TG) {
                th = th2;
                obj = m7631a;
            }
        }
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            this.f53914g = 1;
            obj = C0022AK.m141f(c0022ak, true, this);
            if (obj == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = this.f53913f;
                AbstractC13426uh0.m34954S(obj);
                abstractC10221b02 = new C10586dD1(th, ((Number) obj).intValue());
                return new Pair(abstractC10221b02, Boolean.TRUE);
            }
            AbstractC13426uh0.m34954S(obj);
        }
        abstractC10221b02 = (AbstractC10221b02) obj;
        return new Pair(abstractC10221b02, Boolean.TRUE);
    }
}
