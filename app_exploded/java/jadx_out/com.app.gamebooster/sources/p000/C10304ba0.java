package p000;

/* renamed from: ba0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10304ba0 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f21859f;

    /* renamed from: g */
    public int f21860g;

    /* renamed from: h */
    public A90 f21861h;

    /* renamed from: i */
    public final /* synthetic */ Q90 f21862i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10304ba0(Q90 q90, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f21862i = q90;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f21859f = obj;
        this.f21860g |= Integer.MIN_VALUE;
        return this.f21862i.emit(null, this);
    }
}
