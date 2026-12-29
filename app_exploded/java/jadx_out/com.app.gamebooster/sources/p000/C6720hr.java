package p000;

/* renamed from: hr */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6720hr extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f46627f;

    /* renamed from: g */
    public final /* synthetic */ C7496jr f46628g;

    /* renamed from: h */
    public int f46629h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6720hr(C7496jr c7496jr, AbstractC0017AF abstractC0017AF) {
        super(abstractC0017AF);
        this.f46628g = c7496jr;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f46627f = obj;
        this.f46629h |= Integer.MIN_VALUE;
        Object m31782D = C7496jr.m31782D(this.f46628g, this);
        return m31782D == EnumC1281TG.f14601a ? m31782D : new C0930Nv(m31782D);
    }
}
