package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class T90 extends AbstractC0017AF {

    /* renamed from: f */
    public /* synthetic */ Object f14506f;

    /* renamed from: g */
    public int f14507g;

    /* renamed from: h */
    public final /* synthetic */ O90 f14508h;

    /* renamed from: i */
    public Object f14509i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T90(O90 o90, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f14508h = o90;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f14506f = obj;
        this.f14507g |= Integer.MIN_VALUE;
        return this.f14508h.collect(null, this);
    }
}
