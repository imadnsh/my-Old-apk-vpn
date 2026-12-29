package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class K90 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f7704f;

    /* renamed from: g */
    public int f7705g;

    /* renamed from: h */
    public final /* synthetic */ J90 f7706h;

    /* renamed from: i */
    public J90 f7707i;

    /* renamed from: j */
    public A90 f7708j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K90(J90 j90, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f7706h = j90;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f7704f = obj;
        this.f7705g |= Integer.MIN_VALUE;
        return this.f7706h.collect(null, this);
    }
}
