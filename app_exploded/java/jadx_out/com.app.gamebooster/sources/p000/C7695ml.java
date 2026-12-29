package p000;

/* renamed from: ml */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7695ml implements InterfaceC6526eu {

    /* renamed from: a */
    public final C7629ll[] f52686a;

    public C7695ml(C7629ll[] c7629llArr) {
        this.f52686a = c7629llArr;
    }

    @Override // p000.InterfaceC6526eu
    /* renamed from: a */
    public final void mo28933a(Throwable th) {
        m32526b();
    }

    /* renamed from: b */
    public final void m32526b() {
        for (C7629ll c7629ll : this.f52686a) {
            InterfaceC1167RU interfaceC1167RU = c7629ll.f51778f;
            if (interfaceC1167RU == null) {
                AbstractC10379bz0.m10851d0("handle");
                throw null;
            }
            interfaceC1167RU.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.f52686a + ']';
    }
}
