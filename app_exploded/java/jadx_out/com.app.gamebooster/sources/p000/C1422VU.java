package p000;

/* renamed from: VU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1422VU extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f16273f;

    /* renamed from: g */
    public final /* synthetic */ C1491WU f16274g;

    /* renamed from: h */
    public int f16275h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1422VU(C1491WU c1491wu, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f16274g = c1491wu;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f16273f = obj;
        this.f16275h |= Integer.MIN_VALUE;
        return this.f16274g.emit(null, this);
    }
}
