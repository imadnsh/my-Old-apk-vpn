package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: bO1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10281bO1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f21773f;

    /* renamed from: g */
    public /* synthetic */ long f21774g;

    /* renamed from: h */
    public final /* synthetic */ C10444cO1 f21775h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10281bO1(C10444cO1 c10444cO1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f21775h = c10444cO1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C10281bO1 c10281bO1 = new C10281bO1(this.f21775h, interfaceC8489yF);
        c10281bO1.f21774g = ((C13089sd1) obj).f57104a;
        return c10281bO1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        long j = ((C13089sd1) obj).f57104a;
        C10281bO1 c10281bO1 = new C10281bO1(this.f21775h, (InterfaceC8489yF) obj2);
        c10281bO1.f21774g = j;
        return c10281bO1.invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f21773f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            return obj;
        }
        AbstractC13426uh0.m34954S(obj);
        long j = this.f21774g;
        C11912lO1 c11912lO1 = this.f21775h.f22491z;
        this.f21773f = 1;
        Object m6368a = RN1.m6368a(c11912lO1, j, this);
        return m6368a == enumC1281TG ? enumC1281TG : m6368a;
    }
}
