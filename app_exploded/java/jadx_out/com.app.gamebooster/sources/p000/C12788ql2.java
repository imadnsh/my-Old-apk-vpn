package p000;

/* renamed from: ql2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12788ql2 implements InterfaceC14014yF0 {

    /* renamed from: a */
    public static final C12788ql2 f55757a = new C12788ql2();

    /* renamed from: b */
    public static final C9823Vr1 f55758b = new C9823Vr1("kotlin.uuid.Uuid", C9553Qr1.f12733n);

    @Override // p000.InterfaceC14014yF0
    public final Object deserialize(InterfaceC0415GM interfaceC0415GM) {
        String concat;
        AbstractC10379bz0.m10865q(interfaceC0415GM, "decoder");
        String mo2177A = interfaceC0415GM.mo2177A();
        AbstractC10379bz0.m10865q(mo2177A, "uuidString");
        int length = mo2177A.length();
        if (length == 32) {
            long m9354b = AbstractC10171ak0.m9354b(0, 16, mo2177A);
            long m9354b2 = AbstractC10171ak0.m9354b(16, 32, mo2177A);
            if (m9354b != 0 || m9354b2 != 0) {
                return new C11970ll2(m9354b, m9354b2);
            }
        } else {
            if (length != 36) {
                StringBuilder sb = new StringBuilder("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"");
                if (mo2177A.length() <= 64) {
                    concat = mo2177A;
                } else {
                    String substring = mo2177A.substring(0, 64);
                    AbstractC10379bz0.m10864p(substring, "substring(...)");
                    concat = substring.concat("...");
                }
                sb.append(concat);
                sb.append("\" of length ");
                sb.append(mo2177A.length());
                throw new IllegalArgumentException(sb.toString());
            }
            long m9354b3 = AbstractC10171ak0.m9354b(0, 8, mo2177A);
            AbstractC10075a61.m9207w(8, mo2177A);
            long m9354b4 = AbstractC10171ak0.m9354b(9, 13, mo2177A);
            AbstractC10075a61.m9207w(13, mo2177A);
            long m9354b5 = AbstractC10171ak0.m9354b(14, 18, mo2177A);
            AbstractC10075a61.m9207w(18, mo2177A);
            long m9354b6 = AbstractC10171ak0.m9354b(19, 23, mo2177A);
            AbstractC10075a61.m9207w(23, mo2177A);
            long j = (m9354b4 << 16) | (m9354b3 << 32) | m9354b5;
            long m9354b7 = AbstractC10171ak0.m9354b(24, 36, mo2177A) | (m9354b6 << 48);
            if (j != 0 || m9354b7 != 0) {
                return new C11970ll2(j, m9354b7);
            }
        }
        return C11970ll2.f51793c;
    }

    @Override // p000.InterfaceC14014yF0
    public final AQ1 getDescriptor() {
        return f55758b;
    }

    @Override // p000.InterfaceC14014yF0
    public final void serialize(I00 i00, Object obj) {
        C11970ll2 c11970ll2 = (C11970ll2) obj;
        AbstractC10379bz0.m10865q(i00, "encoder");
        AbstractC10379bz0.m10865q(c11970ll2, "value");
        i00.mo3395E(c11970ll2.toString());
    }
}
