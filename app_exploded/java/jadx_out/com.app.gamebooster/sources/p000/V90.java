package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class V90 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f16078f;

    /* renamed from: g */
    public int f16079g;

    /* renamed from: h */
    public final /* synthetic */ W90 f16080h;

    /* renamed from: i */
    public Q90 f16081i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V90(W90 w90, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f16080h = w90;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f16078f = obj;
        this.f16079g |= Integer.MIN_VALUE;
        return this.f16080h.collect(null, this);
    }
}
