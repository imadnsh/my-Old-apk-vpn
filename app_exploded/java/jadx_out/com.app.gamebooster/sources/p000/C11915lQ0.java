package p000;

/* renamed from: lQ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11915lQ0 extends C13330u31 implements InterfaceC11100gQ0 {

    /* renamed from: l */
    public final AbstractC11426iQ0 f51556l;

    /* renamed from: m */
    public Object f51557m;

    /* renamed from: n */
    public C12078mQ0 f51558n;

    public C11915lQ0(AbstractC11426iQ0 abstractC11426iQ0) {
        this.f51556l = abstractC11426iQ0;
        abstractC11426iQ0.registerListener(0, this);
    }

    @Override // p000.SP0
    /* renamed from: f */
    public final void mo6705f() {
        this.f51556l.startLoading();
    }

    @Override // p000.SP0
    /* renamed from: g */
    public final void mo6706g() {
        this.f51556l.stopLoading();
    }

    @Override // p000.SP0
    /* renamed from: h */
    public final void mo6707h(InterfaceC11945ld1 interfaceC11945ld1) {
        super.mo6707h(interfaceC11945ld1);
        this.f51557m = null;
        this.f51558n = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [XN0, java.lang.Object] */
    /* renamed from: k */
    public final void m32213k() {
        ?? r0 = this.f51557m;
        C12078mQ0 c12078mQ0 = this.f51558n;
        if (r0 == 0 || c12078mQ0 == null) {
            return;
        }
        super.mo6707h(c12078mQ0);
        m6703d(r0, c12078mQ0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #0 : ");
        Class<?> cls = this.f51556l.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
