package p000;

/* renamed from: fP1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10936fP1 {

    /* renamed from: a */
    public final Object f44954a;

    /* renamed from: b */
    public final InterfaceC9040He0 f44955b;

    /* renamed from: c */
    public final InterfaceC9040He0 f44956c;

    /* renamed from: d */
    public final Object f44957d;

    /* renamed from: e */
    public final P32 f44958e;

    /* renamed from: f */
    public final InterfaceC9040He0 f44959f;

    /* renamed from: g */
    public Object f44960g;

    /* renamed from: h */
    public int f44961h = -1;

    /* renamed from: i */
    public final /* synthetic */ C11262hP1 f44962i;

    public C10936fP1(C11262hP1 c11262hP1, Object obj, InterfaceC9040He0 interfaceC9040He0, InterfaceC9040He0 interfaceC9040He02, C7894pV c7894pV, P32 p32, InterfaceC9040He0 interfaceC9040He03) {
        this.f44962i = c11262hP1;
        this.f44954a = obj;
        this.f44955b = interfaceC9040He0;
        this.f44956c = interfaceC9040He02;
        this.f44957d = c7894pV;
        this.f44958e = p32;
        this.f44959f = interfaceC9040He03;
    }

    /* renamed from: a */
    public final void m29426a() {
        Object obj = this.f44960g;
        if (obj instanceof AbstractC10446cP1) {
            ((AbstractC10446cP1) obj).mo5436h(this.f44961h, this.f44962i.f46260a);
            return;
        }
        InterfaceC1167RU interfaceC1167RU = obj instanceof InterfaceC1167RU ? (InterfaceC1167RU) obj : null;
        if (interfaceC1167RU != null) {
            interfaceC1167RU.dispose();
        }
    }
}
