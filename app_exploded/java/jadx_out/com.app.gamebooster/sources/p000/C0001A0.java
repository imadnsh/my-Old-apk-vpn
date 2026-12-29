package p000;

/* renamed from: A0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0001A0 extends AbstractC0017AF {

    /* renamed from: f */
    public XK1 f2f;

    /* renamed from: g */
    public /* synthetic */ Object f3g;

    /* renamed from: h */
    public final /* synthetic */ C6556fK f4h;

    /* renamed from: i */
    public int f5i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0001A0(C6556fK c6556fK, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f4h = c6556fK;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f3g = obj;
        this.f5i |= Integer.MIN_VALUE;
        return this.f4h.collect(null, this);
    }
}
