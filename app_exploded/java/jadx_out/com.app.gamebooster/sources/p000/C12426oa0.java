package p000;

/* renamed from: oa0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12426oa0 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f54064f;

    /* renamed from: g */
    public int f54065g;

    /* renamed from: h */
    public final /* synthetic */ C6488eK f54066h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12426oa0(C6488eK c6488eK, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f54066h = c6488eK;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f54064f = obj;
        this.f54065g |= Integer.MIN_VALUE;
        return this.f54066h.emit(null, this);
    }
}
