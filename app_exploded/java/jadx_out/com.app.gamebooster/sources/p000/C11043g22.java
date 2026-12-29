package p000;

/* renamed from: g22, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11043g22 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f45354f;

    /* renamed from: g */
    public final /* synthetic */ C11206h22 f45355g;

    /* renamed from: h */
    public int f45356h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11043g22(C11206h22 c11206h22, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f45355g = c11206h22;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f45354f = obj;
        this.f45356h |= Integer.MIN_VALUE;
        this.f45355g.collect(null, this);
        return EnumC1281TG.f14601a;
    }
}
