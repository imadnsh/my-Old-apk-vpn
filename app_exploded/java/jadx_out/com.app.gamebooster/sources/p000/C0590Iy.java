package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Iy */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0590Iy extends P32 implements Function2 {

    /* renamed from: f */
    public int f6768f;

    /* renamed from: g */
    public final /* synthetic */ C0803Ly f6769g;

    /* renamed from: h */
    public final /* synthetic */ long f6770h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0590Iy(C0803Ly c0803Ly, long j, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.f6769g = c0803Ly;
        this.f6770h = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new C0590Iy(this.f6769g, this.f6770h, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0590Iy) create((InterfaceC1218SG) obj, (InterfaceC8489yF) obj2)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.f6768f;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            C0803Ly c0803Ly = this.f6769g;
            C0335F7 c0335f7 = c0803Ly.f9052c;
            long j = this.f6770h;
            float m34279d = C13089sd1.m34279d(j);
            float m34280e = C13089sd1.m34280e(j);
            float mo1656f0 = IK1.m3494s0(c0803Ly).f20688z.mo1656f0(AbstractC13573vb2.f59188f);
            boolean z = c0803Ly.f9053d;
            long j2 = c0803Ly.f9057h;
            this.f6768f = 1;
            if (AbstractC13573vb2.m35167p(c0335f7, m34279d, m34280e, mo1656f0, z, j2, this) == enumC1281TG) {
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
