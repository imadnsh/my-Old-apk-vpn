package p000;

/* renamed from: nA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7721nA extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f52967f;

    /* renamed from: g */
    public final /* synthetic */ C0748L9 f52968g;

    /* renamed from: h */
    public int f52969h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7721nA(C0748L9 c0748l9, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f52968g = c0748l9;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f52967f = obj;
        this.f52969h |= Integer.MIN_VALUE;
        return this.f52968g.emit(null, this);
    }
}
