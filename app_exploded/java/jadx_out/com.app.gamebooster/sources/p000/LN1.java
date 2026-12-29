package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class LN1 extends AbstractC0766LQ implements InterfaceC0882NC, InterfaceC12271nd1 {

    /* renamed from: c */
    public InterfaceC10608dO1 f8657c;

    /* renamed from: d */
    public EnumC8937Fg1 f8658d;

    /* renamed from: e */
    public boolean f8659e;

    /* renamed from: f */
    public boolean f8660f;

    /* renamed from: g */
    public InterfaceC10083a90 f8661g;

    /* renamed from: h */
    public InterfaceC13004s31 f8662h;

    /* renamed from: i */
    public InterfaceC0657Jq f8663i;

    /* renamed from: j */
    public boolean f8664j;

    /* renamed from: k */
    public C8083s9 f8665k;

    /* renamed from: l */
    public C10444cO1 f8666l;

    /* renamed from: m */
    public AbstractC0766LQ f8667m;

    /* renamed from: n */
    public C8153t9 f8668n;

    /* renamed from: o */
    public C8083s9 f8669o;

    /* renamed from: p */
    public boolean f8670p;

    @Override // p000.InterfaceC12271nd1
    /* renamed from: E */
    public final void mo3317E() {
        C8153t9 c8153t9 = (C8153t9) AbstractC10379bz0.m10819B(this, AbstractC8889Ej1.f3612a);
        if (AbstractC10379bz0.m10859k(c8153t9, this.f8668n)) {
            return;
        }
        this.f8668n = c8153t9;
        this.f8669o = null;
        AbstractC0766LQ abstractC0766LQ = this.f8667m;
        if (abstractC0766LQ != null) {
            m4338s0(abstractC0766LQ);
        }
        this.f8667m = null;
        m4332u0();
        C10444cO1 c10444cO1 = this.f8666l;
        if (c10444cO1 != null) {
            InterfaceC10608dO1 interfaceC10608dO1 = this.f8657c;
            EnumC8937Fg1 enumC8937Fg1 = this.f8658d;
            C8083s9 c8083s9 = this.f8664j ? this.f8669o : this.f8665k;
            c10444cO1.m11033M0(c8083s9, this.f8663i, this.f8661g, this.f8662h, enumC8937Fg1, interfaceC10608dO1, this.f8659e, this.f8670p);
        }
    }

    @Override // p000.AbstractC11039g11
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    @Override // p000.AbstractC11039g11
    public final void onAttach() {
        this.f8670p = m4333v0();
        m4332u0();
        if (this.f8666l == null) {
            InterfaceC10608dO1 interfaceC10608dO1 = this.f8657c;
            C8083s9 c8083s9 = this.f8664j ? this.f8669o : this.f8665k;
            C10444cO1 c10444cO1 = new C10444cO1(c8083s9, this.f8663i, this.f8661g, this.f8662h, this.f8658d, interfaceC10608dO1, this.f8659e, this.f8670p);
            m4337r0(c10444cO1);
            this.f8666l = c10444cO1;
        }
    }

    @Override // p000.AbstractC11039g11
    public final void onDetach() {
        AbstractC0766LQ abstractC0766LQ = this.f8667m;
        if (abstractC0766LQ != null) {
            m4338s0(abstractC0766LQ);
        }
    }

    @Override // p000.InterfaceC0620JQ
    public final void onLayoutDirectionChange() {
        boolean m4333v0 = m4333v0();
        if (this.f8670p != m4333v0) {
            this.f8670p = m4333v0;
            InterfaceC10608dO1 interfaceC10608dO1 = this.f8657c;
            EnumC8937Fg1 enumC8937Fg1 = this.f8658d;
            boolean z = this.f8664j;
            C8083s9 c8083s9 = z ? this.f8669o : this.f8665k;
            m4334w0(c8083s9, this.f8663i, this.f8661g, this.f8662h, enumC8937Fg1, interfaceC10608dO1, z, this.f8659e, this.f8660f);
        }
    }

    /* renamed from: u0 */
    public final void m4332u0() {
        InterfaceC0620JQ interfaceC0620JQ = this.f8667m;
        if (interfaceC0620JQ != null) {
            if (interfaceC0620JQ.getNode().isAttached()) {
                return;
            }
            m4337r0(interfaceC0620JQ);
            return;
        }
        if (this.f8664j) {
            AbstractC12602pe0.m33334I(this, new KN1(this, 0));
        }
        C8083s9 c8083s9 = this.f8664j ? this.f8669o : this.f8665k;
        if (c8083s9 != null) {
            AbstractC0766LQ abstractC0766LQ = c8083s9.f56736i;
            if (abstractC0766LQ.getNode().isAttached()) {
                return;
            }
            m4337r0(abstractC0766LQ);
            this.f8667m = abstractC0766LQ;
        }
    }

    /* renamed from: v0 */
    public final boolean m4333v0() {
        EnumC10270bJ0 enumC10270bJ0 = EnumC10270bJ0.f21742a;
        if (isAttached()) {
            enumC10270bJ0 = IK1.m3494s0(this).f20645A;
        }
        EnumC8937Fg1 enumC8937Fg1 = this.f8658d;
        boolean z = this.f8660f;
        return (enumC10270bJ0 != EnumC10270bJ0.f21743b || enumC8937Fg1 == EnumC8937Fg1.f4454a) ? !z : z;
    }

    /* renamed from: w0 */
    public final void m4334w0(C8083s9 c8083s9, InterfaceC0657Jq interfaceC0657Jq, InterfaceC10083a90 interfaceC10083a90, InterfaceC13004s31 interfaceC13004s31, EnumC8937Fg1 enumC8937Fg1, InterfaceC10608dO1 interfaceC10608dO1, boolean z, boolean z2, boolean z3) {
        boolean z4;
        this.f8657c = interfaceC10608dO1;
        this.f8658d = enumC8937Fg1;
        boolean z5 = true;
        if (this.f8664j != z) {
            this.f8664j = z;
            z4 = true;
        } else {
            z4 = false;
        }
        if (AbstractC10379bz0.m10859k(this.f8665k, c8083s9)) {
            z5 = false;
        } else {
            this.f8665k = c8083s9;
        }
        if (z4 || (z5 && !z)) {
            AbstractC0766LQ abstractC0766LQ = this.f8667m;
            if (abstractC0766LQ != null) {
                m4338s0(abstractC0766LQ);
            }
            this.f8667m = null;
            m4332u0();
        }
        this.f8659e = z2;
        this.f8660f = z3;
        this.f8661g = interfaceC10083a90;
        this.f8662h = interfaceC13004s31;
        this.f8663i = interfaceC0657Jq;
        boolean m4333v0 = m4333v0();
        this.f8670p = m4333v0;
        C10444cO1 c10444cO1 = this.f8666l;
        if (c10444cO1 != null) {
            c10444cO1.m11033M0(this.f8664j ? this.f8669o : this.f8665k, interfaceC0657Jq, interfaceC10083a90, interfaceC13004s31, enumC8937Fg1, interfaceC10608dO1, z2, m4333v0);
        }
    }
}
