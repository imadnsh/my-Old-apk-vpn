package p000;

/* renamed from: u72, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C13343u72 extends AbstractC0766LQ implements InterfaceC0882NC, InterfaceC10405c72 {

    /* renamed from: c */
    public C11254hL1 f58206c;

    /* renamed from: d */
    public C11061g82 f58207d;

    /* renamed from: e */
    public C11224h82 f58208e;

    /* renamed from: f */
    public C1941bG f58209f;

    /* renamed from: g */
    public C14217zZ1 f58210g;

    /* renamed from: h */
    public final C8024rR f58211h = AbstractC11621je0.m31691t(new KN1(this, 9));

    /* renamed from: i */
    public C11403iE1 f58212i = C11403iE1.f47004e;

    public C13343u72(C11254hL1 c11254hL1, C11061g82 c11061g82, C11224h82 c11224h82, C1941bG c1941bG) {
        this.f58206c = c11254hL1;
        this.f58207d = c11061g82;
        this.f58208e = c11224h82;
        this.f58209f = c1941bG;
    }

    @Override // p000.InterfaceC10405c72
    /* renamed from: K */
    public final long mo10992K(YI0 yi0) {
        return mo10993M(yi0).m30269d();
    }

    @Override // p000.InterfaceC10405c72
    /* renamed from: M */
    public final C11403iE1 mo10993M(YI0 yi0) {
        C11403iE1 c11403iE1;
        if (isAttached() && (c11403iE1 = (C11403iE1) this.f58209f.invoke(yi0)) != null) {
            this.f58212i = c11403iE1;
            return c11403iE1;
        }
        return this.f58212i;
    }

    @Override // p000.AbstractC11039g11
    public final void onAttach() {
        super.onAttach();
        C11254hL1 c11254hL1 = this.f58206c;
        c11254hL1.f46235b = EnumC13250tc2.f57857c;
        c11254hL1.f46234a = this;
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        C11254hL1 c11254hL1 = this.f58206c;
        c11254hL1.f46235b = EnumC13250tc2.f57856b;
        c11254hL1.f46234a = null;
        super.onDetach();
    }

    @Override // p000.InterfaceC10405c72
    /* renamed from: x */
    public final C10242b72 mo10994x() {
        return (C10242b72) this.f58211h.getValue();
    }
}
