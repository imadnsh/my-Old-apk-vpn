package p000;

/* renamed from: ca0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C10467ca0 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f22609f;

    /* renamed from: g */
    public int f22610g;

    /* renamed from: h */
    public A90 f22611h;

    /* renamed from: i */
    public final /* synthetic */ Q90 f22612i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10467ca0(Q90 q90, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f22612i = q90;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f22609f = obj;
        this.f22610g |= Integer.MIN_VALUE;
        return this.f22612i.emit(null, this);
    }
}
