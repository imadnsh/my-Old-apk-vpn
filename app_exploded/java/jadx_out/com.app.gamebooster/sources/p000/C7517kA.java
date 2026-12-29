package p000;

/* renamed from: kA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7517kA extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f50668f;

    /* renamed from: g */
    public final /* synthetic */ C7590lA f50669g;

    /* renamed from: h */
    public int f50670h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7517kA(C7590lA c7590lA, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f50669g = c7590lA;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f50668f = obj;
        this.f50670h |= Integer.MIN_VALUE;
        return this.f50669g.emit(null, this);
    }
}
