package p000;

/* renamed from: eA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6478eA extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f43871f;

    /* renamed from: g */
    public final /* synthetic */ C6546fA f43872g;

    /* renamed from: h */
    public int f43873h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6478eA(C6546fA c6546fA, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f43872g = c6546fA;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f43871f = obj;
        this.f43873h |= Integer.MIN_VALUE;
        return this.f43872g.emit(null, this);
    }
}
