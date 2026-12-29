package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class P90 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f11372f;

    /* renamed from: g */
    public final /* synthetic */ Q90 f11373g;

    /* renamed from: h */
    public int f11374h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P90(Q90 q90, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f11373g = q90;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f11372f = obj;
        this.f11374h |= Integer.MIN_VALUE;
        return this.f11373g.emit(null, this);
    }
}
