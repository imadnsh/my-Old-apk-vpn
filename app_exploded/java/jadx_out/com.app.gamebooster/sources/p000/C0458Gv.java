package p000;

/* renamed from: Gv */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0458Gv extends AbstractC0017AF {

    /* renamed from: f */
    public C0061Av f5350f;

    /* renamed from: g */
    public Object f5351g;

    /* renamed from: h */
    public /* synthetic */ Object f5352h;

    /* renamed from: i */
    public final /* synthetic */ C0061Av f5353i;

    /* renamed from: j */
    public int f5354j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0458Gv(C0061Av c0061Av, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f5353i = c0061Av;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f5352h = obj;
        this.f5354j |= Integer.MIN_VALUE;
        return this.f5353i.emit(null, this);
    }
}
