package p000;

/* renamed from: cY */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2023cY implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final C2023cY f22582a = new C2023cY();

    /* renamed from: b */
    public static final C9823Vr1 f22583b = new C9823Vr1("kotlin.time.Duration", C9553Qr1.f12733n);

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        C1624YX c1624yx = C1691ZX.f19391b;
        String mo2177A = interfaceC0415GM.mo2177A();
        AbstractC10379bz0.m10865q(mo2177A, "value");
        try {
            return new C1691ZX(Y51.m8422e(mo2177A));
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(AbstractC8323vk.m35203n("Invalid ISO duration string format: '", mo2177A, "'."), e);
        }
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f22583b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        long j;
        int m9005k;
        long j2 = ((C1691ZX) obj).f19394a;
        AbstractC10379bz0.m10865q(i00, "encoder");
        C1624YX c1624yx = C1691ZX.f19391b;
        StringBuilder sb = new StringBuilder();
        if (j2 < 0) {
            sb.append('-');
        }
        sb.append("PT");
        long m9007m = j2 < 0 ? C1691ZX.m9007m(j2) : j2;
        long m9005k2 = C1691ZX.m9005k(m9007m, EnumC6439dY.f43424g);
        boolean z = false;
        if (C1691ZX.m9002h(m9007m)) {
            j = 0;
            m9005k = 0;
        } else {
            j = 0;
            m9005k = (int) (C1691ZX.m9005k(m9007m, EnumC6439dY.f43423f) % 60);
        }
        int m9005k3 = C1691ZX.m9002h(m9007m) ? 0 : (int) (C1691ZX.m9005k(m9007m, EnumC6439dY.f43422e) % 60);
        int m9001g = C1691ZX.m9001g(m9007m);
        if (C1691ZX.m9002h(j2)) {
            m9005k2 = 9999999999999L;
        }
        boolean z2 = m9005k2 != j;
        boolean z3 = (m9005k3 == 0 && m9001g == 0) ? false : true;
        if (m9005k != 0 || (z3 && z2)) {
            z = true;
        }
        if (z2) {
            sb.append(m9005k2);
            sb.append('H');
        }
        if (z) {
            sb.append(m9005k);
            sb.append('M');
        }
        if (z3 || (!z2 && !z)) {
            C1691ZX.m8996b(sb, m9005k3, m9001g, 9, "S", true);
        }
        i00.mo3395E(sb.toString());
    }
}
