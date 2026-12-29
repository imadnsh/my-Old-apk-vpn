package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: dr1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10683dr1 extends P32 implements Function2 {

    /* renamed from: f */
    public int f43662f;

    /* renamed from: g */
    public /* synthetic */ Object f43663g;

    /* renamed from: h */
    public final /* synthetic */ P32 f43664h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C10683dr1(Function2 function2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f43664h = (P32) function2;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [P32, kotlin.jvm.functions.Function2] */
    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C10683dr1 c10683dr1 = new C10683dr1(this.f43664h, interfaceC8489yF);
        c10683dr1.f43663g = obj;
        return c10683dr1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C10683dr1) create((AbstractC10356br1) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [P32, kotlin.jvm.functions.Function2] */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f43662f;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I31 i31 = (I31) this.f43663g;
            AbstractC13426uh0.m34954S(obj);
            return i31;
        }
        AbstractC13426uh0.m34954S(obj);
        I31 m10744c = ((AbstractC10356br1) this.f43663g).m10744c();
        this.f43663g = m10744c;
        this.f43662f = 1;
        return this.f43664h.invoke(m10744c, this) == enumC1281TG ? enumC1281TG : m10744c;
    }
}
