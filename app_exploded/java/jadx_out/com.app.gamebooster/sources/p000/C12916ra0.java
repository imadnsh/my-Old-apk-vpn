package p000;

/* renamed from: ra0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C12916ra0 extends AbstractC0017AF {

    /* renamed from: f */
    public C0714Kc f56215f;

    /* renamed from: g */
    public YE1 f56216g;

    /* renamed from: h */
    public /* synthetic */ Object f56217h;

    /* renamed from: i */
    public final /* synthetic */ C0714Kc f56218i;

    /* renamed from: j */
    public int f56219j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12916ra0(C0714Kc c0714Kc, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f56218i = c0714Kc;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f56217h = obj;
        this.f56219j |= Integer.MIN_VALUE;
        return this.f56218i.emit(null, this);
    }
}
