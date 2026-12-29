package p000;

/* renamed from: dK */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C6425dK extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f43307f;

    /* renamed from: g */
    public int f43308g;

    /* renamed from: h */
    public final /* synthetic */ C6488eK f43309h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6425dK(C6488eK c6488eK, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f43309h = c6488eK;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f43307f = obj;
        this.f43308g |= Integer.MIN_VALUE;
        return this.f43309h.emit(null, this);
    }
}
