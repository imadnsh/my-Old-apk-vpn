package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class U90 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f15262f;

    /* renamed from: g */
    public final /* synthetic */ C0714Kc f15263g;

    /* renamed from: h */
    public int f15264h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U90(C0714Kc c0714Kc, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f15263g = c0714Kc;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f15262f = obj;
        this.f15264h |= Integer.MIN_VALUE;
        return this.f15263g.emit(null, this);
    }
}
