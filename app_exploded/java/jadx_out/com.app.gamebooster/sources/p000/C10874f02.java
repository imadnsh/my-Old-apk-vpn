package p000;

/* renamed from: f02, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10874f02 extends AbstractC0017AF {

    /* renamed from: f */
    public C11037g02 f44560f;

    /* renamed from: g */
    public A90 f44561g;

    /* renamed from: h */
    public C11200h02 f44562h;

    /* renamed from: i */
    public ZA0 f44563i;

    /* renamed from: j */
    public Object f44564j;

    /* renamed from: k */
    public /* synthetic */ Object f44565k;

    /* renamed from: l */
    public final /* synthetic */ C11037g02 f44566l;

    /* renamed from: m */
    public int f44567m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10874f02(C11037g02 c11037g02, InterfaceC8489yF interfaceC8489yF) {
        super(interfaceC8489yF);
        this.f44566l = c11037g02;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        this.f44565k = obj;
        this.f44567m |= Integer.MIN_VALUE;
        this.f44566l.collect(null, this);
        return EnumC1281TG.f14601a;
    }
}
