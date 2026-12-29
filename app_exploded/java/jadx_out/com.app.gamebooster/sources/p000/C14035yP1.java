package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: yP1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C14035yP1 extends AbstractC11248hI1 implements Function2 {

    /* renamed from: f */
    public int f61097f;

    /* renamed from: g */
    public /* synthetic */ Object f61098g;

    /* renamed from: h */
    public final /* synthetic */ long f61099h;

    /* renamed from: i */
    public final /* synthetic */ XE1 f61100i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14035yP1(long j, XE1 xe1, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f61099h = j;
        this.f61100i = xe1;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        C14035yP1 c14035yP1 = new C14035yP1(this.f61099h, this.f61100i, interfaceC8489yF);
        c14035yP1.f61098g = obj;
        return c14035yP1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C14035yP1) create((InterfaceC7978ql) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object, java.util.List] */
    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        InterfaceC7978ql interfaceC7978ql;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f61097f;
        XE1 xe1 = this.f61100i;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            InterfaceC7978ql interfaceC7978ql2 = (InterfaceC7978ql) this.f61098g;
            C2025ca c2025ca = new C2025ca(xe1, 12);
            this.f61098g = interfaceC7978ql2;
            this.f61097f = 1;
            Object m29781c = AbstractC6633gW.m29781c(interfaceC7978ql2, this.f61099h, c2025ca, this);
            if (m29781c == enumC1281TG) {
                return enumC1281TG;
            }
            interfaceC7978ql = interfaceC7978ql2;
            obj = m29781c;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7978ql = (InterfaceC7978ql) this.f61098g;
            AbstractC13426uh0.m34954S(obj);
        }
        if (((C9765Up1) obj) != null && (xe1.f17533a & 9223372034707292159L) != 9205357640488583168L) {
            return EnumC0033AV.f235b;
        }
        C9765Up1 c9765Up1 = (C9765Up1) AbstractC8207tz.m34795Q0(((X32) interfaceC7978ql).f17386f.f18979f.f8964a);
        if (!AbstractC12586pY0.m33281i(c9765Up1)) {
            return EnumC0033AV.f237d;
        }
        c9765Up1.m7423a();
        return EnumC0033AV.f234a;
    }
}
