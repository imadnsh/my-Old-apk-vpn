package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Ah2 extends AbstractC9294Lx0 {

    /* renamed from: b */
    public final /* synthetic */ int f468b = 0;

    public Ah2(byte b) {
        super(Byte.valueOf(b));
    }

    @Override // p000.AbstractC0682KD
    /* renamed from: a */
    public final AbstractC13206tI0 mo269a(InterfaceC12998s11 interfaceC12998s11) {
        KU1 mo2810h;
        KU1 mo2810h2;
        KU1 mo2810h3;
        KU1 mo2810h4;
        switch (this.f468b) {
            case 0:
                AbstractC10379bz0.m10865q(interfaceC12998s11, "module");
                InterfaceC6464dx m33614H = AbstractC12776qh2.m33614H(interfaceC12998s11, FZ1.f4331S);
                return (m33614H == null || (mo2810h = m33614H.mo2810h()) == null) ? X10.m8101c(W10.f16674z, "UByte") : mo2810h;
            case 1:
                AbstractC10379bz0.m10865q(interfaceC12998s11, "module");
                InterfaceC6464dx m33614H2 = AbstractC12776qh2.m33614H(interfaceC12998s11, FZ1.f4333U);
                return (m33614H2 == null || (mo2810h2 = m33614H2.mo2810h()) == null) ? X10.m8101c(W10.f16674z, "UInt") : mo2810h2;
            case 2:
                AbstractC10379bz0.m10865q(interfaceC12998s11, "module");
                InterfaceC6464dx m33614H3 = AbstractC12776qh2.m33614H(interfaceC12998s11, FZ1.f4334V);
                return (m33614H3 == null || (mo2810h3 = m33614H3.mo2810h()) == null) ? X10.m8101c(W10.f16674z, "ULong") : mo2810h3;
            default:
                AbstractC10379bz0.m10865q(interfaceC12998s11, "module");
                InterfaceC6464dx m33614H4 = AbstractC12776qh2.m33614H(interfaceC12998s11, FZ1.f4332T);
                return (m33614H4 == null || (mo2810h4 = m33614H4.mo2810h()) == null) ? X10.m8101c(W10.f16674z, "UShort") : mo2810h4;
        }
    }

    @Override // p000.AbstractC0682KD
    public final String toString() {
        switch (this.f468b) {
            case 0:
                return ((Number) this.f7786a).intValue() + ".toUByte()";
            case 1:
                return ((Number) this.f7786a).intValue() + ".toUInt()";
            case 2:
                return ((Number) this.f7786a).longValue() + ".toULong()";
            default:
                return ((Number) this.f7786a).intValue() + ".toUShort()";
        }
    }

    public Ah2(short s) {
        super(Short.valueOf(s));
    }

    public Ah2(int i) {
        super(Integer.valueOf(i));
    }

    public Ah2(long j) {
        super(Long.valueOf(j));
    }
}
