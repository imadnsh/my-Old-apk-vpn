package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class N90 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f9940f;

    /* renamed from: g */
    public int f9941g;

    /* renamed from: h */
    public final /* synthetic */ J90 f9942h;

    /* renamed from: i */
    public J90 f9943i;

    /* renamed from: j */
    public A90 f9944j;

    /* renamed from: k */
    public Throwable f9945k;

    /* renamed from: l */
    public long f9946l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N90(J90 j90, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f9942h = j90;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f9940f = obj;
        this.f9941g |= Integer.MIN_VALUE;
        return this.f9942h.collect(null, this);
    }
}
