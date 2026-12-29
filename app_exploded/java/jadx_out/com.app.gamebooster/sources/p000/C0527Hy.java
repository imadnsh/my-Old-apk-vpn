package p000;

/* renamed from: Hy */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0527Hy extends P32 implements InterfaceC9040He0 {

    /* renamed from: f */
    public final /* synthetic */ int f6111f;

    /* renamed from: g */
    public /* synthetic */ long f6112g;

    /* renamed from: h */
    public final /* synthetic */ Object f6113h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0527Hy(Object obj, InterfaceC8489yF interfaceC8489yF, int i) {
        super(3, interfaceC8489yF);
        this.f6111f = i;
        this.f6113h = obj;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C13089sd1 c13089sd1 = (C13089sd1) obj2;
        switch (this.f6111f) {
            case 0:
                long j = c13089sd1.f57104a;
                C0527Hy c0527Hy = new C0527Hy((C0803Ly) this.f6113h, (InterfaceC8489yF) obj3, 0);
                c0527Hy.f6112g = j;
                Ti2 ti2 = Ti2.f14964a;
                c0527Hy.invokeSuspend(ti2);
                return ti2;
            default:
                long j2 = c13089sd1.f57104a;
                C0527Hy c0527Hy2 = new C0527Hy((C10297bW1) this.f6113h, (InterfaceC8489yF) obj3, 1);
                c0527Hy2.f6112g = j2;
                Ti2 ti22 = Ti2.f14964a;
                c0527Hy2.invokeSuspend(ti22);
                return ti22;
        }
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        int i = this.f6111f;
        Ti2 ti2 = Ti2.f14964a;
        Object obj2 = this.f6113h;
        switch (i) {
            case 0:
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                AbstractC13426uh0.m34954S(obj);
                long j = this.f6112g;
                C0803Ly c0803Ly = (C0803Ly) obj2;
                c0803Ly.f9055f = C13089sd1.m34279d(j);
                c0803Ly.f9056g = C13089sd1.m34280e(j);
                break;
            default:
                EnumC1281TG enumC1281TG2 = EnumC1281TG.f14601a;
                AbstractC13426uh0.m34954S(obj);
                long j2 = this.f6112g;
                C10297bW1 c10297bW1 = (C10297bW1) obj2;
                c10297bW1.f21847m.m4182i((c10297bW1.f21841g ? c10297bW1.f21840f.m4510h() - C13089sd1.m34279d(j2) : C13089sd1.m34279d(j2)) - c10297bW1.f21846l.m4181h());
                break;
        }
        return ti2;
    }
}
