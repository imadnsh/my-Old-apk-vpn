package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class I90 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f6209f;

    /* renamed from: g */
    public int f6210g;

    /* renamed from: h */
    public final /* synthetic */ J90 f6211h;

    /* renamed from: i */
    public J90 f6212i;

    /* renamed from: j */
    public A90 f6213j;

    /* renamed from: k */
    public XK1 f6214k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I90(J90 j90, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f6211h = j90;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f6209f = obj;
        this.f6210g |= Integer.MIN_VALUE;
        return this.f6211h.collect(null, this);
    }
}
