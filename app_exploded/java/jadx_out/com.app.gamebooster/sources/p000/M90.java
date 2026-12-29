package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class M90 extends AbstractC0017AF {

    /* renamed from: f */
    public C1491WU f9195f;

    /* renamed from: g */
    public /* synthetic */ Object f9196g;

    /* renamed from: h */
    public final /* synthetic */ C1491WU f9197h;

    /* renamed from: i */
    public int f9198i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M90(C1491WU c1491wu, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f9197h = c1491wu;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f9196g = obj;
        this.f9198i |= Integer.MIN_VALUE;
        return this.f9197h.emit(null, this);
    }
}
