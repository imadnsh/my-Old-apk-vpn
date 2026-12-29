package p000;

/* renamed from: y0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8473y0 implements InterfaceC12024m32 {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC1623YW f60863a;

    /* renamed from: b */
    public final /* synthetic */ String f60864b;

    /* renamed from: c */
    public final /* synthetic */ Object f60865c;

    /* renamed from: d */
    public final /* synthetic */ Object f60866d;

    /* renamed from: e */
    public final /* synthetic */ int f60867e;

    /* renamed from: f */
    public final /* synthetic */ AbstractC8541z0 f60868f;

    public C8473y0(AbstractC8541z0 abstractC8541z0, InterfaceC1623YW interfaceC1623YW, String str, Object obj, Object obj2, int i) {
        this.f60868f = abstractC8541z0;
        this.f60863a = interfaceC1623YW;
        this.f60864b = str;
        this.f60865c = obj;
        this.f60866d = obj2;
        this.f60867e = i;
    }

    @Override // p000.InterfaceC12024m32
    public final Object get() {
        EnumC9066Hr0 enumC9066Hr0;
        AbstractC8541z0 abstractC8541z0 = this.f60868f;
        InterfaceC1623YW interfaceC1623YW = this.f60863a;
        String str = this.f60864b;
        Object obj = this.f60865c;
        Object obj2 = this.f60866d;
        int i = this.f60867e;
        C9120Ir0 c9120Ir0 = (C9120Ir0) obj;
        C13945xr0 c13945xr0 = ((C10347bo1) abstractC8541z0).f22039j;
        int m4582A = AbstractC0804Lz.m4582A(i);
        if (m4582A == 0) {
            enumC9066Hr0 = EnumC9066Hr0.FULL_FETCH;
        } else if (m4582A == 1) {
            enumC9066Hr0 = EnumC9066Hr0.DISK_CACHE;
        } else {
            if (m4582A != 2) {
                StringBuilder sb = new StringBuilder("Cache level");
                sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "BITMAP_MEMORY_CACHE" : "DISK_CACHE" : "FULL_FETCH");
                sb.append("is not supported. ");
                throw new RuntimeException(sb.toString());
            }
            enumC9066Hr0 = EnumC9066Hr0.BITMAP_MEMORY_CACHE;
        }
        EnumC9066Hr0 enumC9066Hr02 = enumC9066Hr0;
        if (interfaceC1623YW instanceof C10184ao1) {
            synchronized (((C10184ao1) interfaceC1623YW)) {
            }
        }
        return c13945xr0.m35882a(c9120Ir0, obj2, enumC9066Hr02, null, str);
    }

    public final String toString() {
        C7473jU m1094j0 = C90.m1094j0(this);
        m1094j0.m31524f(this.f60865c.toString(), "request");
        return m1094j0.toString();
    }
}
