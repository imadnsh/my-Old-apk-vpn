package p000;

/* renamed from: Un1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C9761Un1 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f15723f;

    /* renamed from: g */
    public int f15724g;

    /* renamed from: h */
    public final /* synthetic */ C6488eK f15725h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9761Un1(C6488eK c6488eK, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f15725h = c6488eK;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f15723f = obj;
        this.f15724g |= Integer.MIN_VALUE;
        return this.f15725h.emit(null, this);
    }
}
