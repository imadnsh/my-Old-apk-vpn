package p000;

import androidx.media3.common.util.Assertions;
import org.apache.commons.p027io.IOUtils;

/* renamed from: c1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC1989c1 {

    /* renamed from: a */
    public final /* synthetic */ int f22215a = 0;

    /* renamed from: b */
    public int f22216b;

    /* renamed from: c */
    public final Object f22217c;

    /* renamed from: d */
    public Object f22218d;

    /* renamed from: e */
    public Object f22219e;

    public AbstractC1989c1(InterfaceC0988On interfaceC0988On, InterfaceC1124Qn interfaceC1124Qn, long j, long j2, long j3, long j4, long j5, int i) {
        this.f22218d = interfaceC1124Qn;
        this.f22216b = i;
        this.f22217c = new C0856Mn(interfaceC0988On, j, j2, j3, j4, j5);
    }

    /* renamed from: B */
    public static int m10893B(InterfaceC12520p50 interfaceC12520p50, long j, E80 e80) {
        if (j == interfaceC12520p50.getPosition()) {
            return 0;
        }
        e80.f3157a = j;
        return 1;
    }

    /* renamed from: q */
    public static /* synthetic */ void m10894q(AbstractC1989c1 abstractC1989c1, String str, int i, String str2, int i2) {
        if ((i2 & 2) != 0) {
            i = abstractC1989c1.f22216b;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        abstractC1989c1.m10918p(i, str, str2);
        throw null;
    }

    /* renamed from: s */
    public static /* synthetic */ void m10895s(AbstractC1989c1 abstractC1989c1, byte b) {
        abstractC1989c1.m10919r(b, true);
        throw null;
    }

    /* renamed from: w */
    public static boolean m10896w(char c) {
        return (c == ',' || c == ':' || c == ']' || c == '}') ? false : true;
    }

    /* renamed from: A */
    public abstract int mo10897A(int i);

    /* renamed from: C */
    public void m10898C(long j) {
        C0921Nn c0921Nn = (C0921Nn) this.f22219e;
        if (c0921Nn == null || c0921Nn.f10424a != j) {
            C0856Mn c0856Mn = (C0856Mn) this.f22217c;
            this.f22219e = new C0921Nn(j, c0856Mn.f9628a.mo5377b(j), c0856Mn.f9630c, c0856Mn.f9631d, c0856Mn.f9632e, c0856Mn.f9633f);
        }
    }

    /* renamed from: D */
    public abstract int mo10899D();

    /* renamed from: E */
    public String mo10900E(int i, int i2) {
        return mo10921u().subSequence(i, i2).toString();
    }

    /* renamed from: F */
    public boolean m10901F() {
        int mo10899D = mo10899D();
        CharSequence mo10921u = mo10921u();
        if (mo10899D >= mo10921u.length() || mo10899D == -1 || mo10921u.charAt(mo10899D) != ',') {
            return false;
        }
        this.f22216b++;
        return true;
    }

    /* renamed from: G */
    public void m10902G(char c) {
        int i = this.f22216b;
        if (i > 0 && c == '\"') {
            try {
                this.f22216b = i - 1;
                String m10914l = m10914l();
                this.f22216b = i;
                if (AbstractC10379bz0.m10859k(m10914l, "null")) {
                    m10918p(this.f22216b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.f22216b = i;
                throw th;
            }
        }
        m10895s(this, Cg2.m1344r(c));
        throw null;
    }

    /* renamed from: a */
    public int m10903a(int i, CharSequence charSequence) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.f22219e).append((char) (m10920t(i + 3, charSequence) + (m10920t(i, charSequence) << 12) + (m10920t(i + 1, charSequence) << 8) + (m10920t(i + 2, charSequence) << 4)));
            return i2;
        }
        this.f22216b = i;
        mo10916n();
        if (this.f22216b + 4 < charSequence.length()) {
            return m10903a(this.f22216b, charSequence);
        }
        m10894q(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    /* renamed from: b */
    public void mo10904b(int i, int i2) {
        ((StringBuilder) this.f22219e).append(mo10921u(), i, i2);
    }

    /* renamed from: c */
    public abstract boolean mo10905c();

    /* renamed from: d */
    public void m10906d(int i, String str) {
        if (mo10921u().length() - i < str.length()) {
            m10894q(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (mo10921u().charAt(i + i2) | ' ')) {
                m10894q(this, "Expected valid boolean literal prefix, but had '" + m10914l() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.f22216b = str.length() + i;
    }

    /* renamed from: e */
    public abstract String mo10907e();

    /* renamed from: f */
    public abstract byte mo10908f();

    /* renamed from: g */
    public byte m10909g(byte b) {
        byte mo10908f = mo10908f();
        if (mo10908f == b) {
            return mo10908f;
        }
        m10895s(this, b);
        throw null;
    }

    /* renamed from: h */
    public abstract void mo10910h(char c);

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0191, code lost:
    
        m10894q(r21, "Can't convert " + r1 + " to Long", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01aa, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01ab, code lost:
    
        m10894q(r21, "Numeric value overflow", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01b1, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0173, code lost:
    
        if (r8 != 1) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0175, code lost:
    
        r5 = java.lang.Math.pow(10.0d, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01b7, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01b8, code lost:
    
        if (r13 == false) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01ba, code lost:
    
        return r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01bf, code lost:
    
        if (r14 == Long.MIN_VALUE) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01c2, code lost:
    
        return -r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01c3, code lost:
    
        m10894q(r21, "Numeric value overflow", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01c9, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01ca, code lost:
    
        m10894q(r21, "Expected numeric literal", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01cf, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0130, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x010e, code lost:
    
        m10894q(r21, "Unexpected symbol '" + r7 + "' in numeric literal", r6, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0127, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x012c, code lost:
    
        if (r11 == r1) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x012e, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0131, code lost:
    
        if (r1 == r11) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0133, code lost:
    
        if (r13 == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0137, code lost:
    
        if (r1 == (r11 - 1)) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x013f, code lost:
    
        if (r19 == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0141, code lost:
    
        if (r2 == false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x014d, code lost:
    
        if (mo10921u().charAt(r11) != '\"') goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x014f, code lost:
    
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0152, code lost:
    
        m10894q(r21, "Expected closing quotation mark", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x015a, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x015b, code lost:
    
        m10894q(r21, "EOF", 0, null, 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0161, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0162, code lost:
    
        r21.f22216b = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0164, code lost:
    
        if (r20 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0166, code lost:
    
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0169, code lost:
    
        if (r8 != 0) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x016b, code lost:
    
        r5 = java.lang.Math.pow(10.0d, -r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x017a, code lost:
    
        r1 = r1 * r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x017f, code lost:
    
        if (r1 > 9.223372036854776E18d) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0185, code lost:
    
        if (r1 < (-9.223372036854776E18d)) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x018d, code lost:
    
        if (java.lang.Math.floor(r1) != r1) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x018f, code lost:
    
        r14 = (long) r1;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long m10911i() {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.AbstractC1989c1.m10911i():long");
    }

    /* renamed from: j */
    public String m10912j() {
        String str = (String) this.f22218d;
        if (str == null) {
            return mo10907e();
        }
        AbstractC10379bz0.m10862n(str);
        this.f22218d = null;
        return str;
    }

    /* renamed from: k */
    public String m10913k(CharSequence charSequence, int i, int i2) {
        AbstractC10379bz0.m10865q(charSequence, "source");
        char charAt = charSequence.charAt(i2);
        boolean z = false;
        while (charAt != '\"') {
            if (charAt == '\\') {
                mo10904b(i, i2);
                int mo10897A = mo10897A(i2 + 1);
                if (mo10897A == -1) {
                    m10894q(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                    throw null;
                }
                int i3 = mo10897A + 1;
                char charAt2 = mo10921u().charAt(mo10897A);
                if (charAt2 == 'u') {
                    i3 = m10903a(i3, mo10921u());
                } else {
                    char c = charAt2 < 'u' ? C1584Xv.f18109a[charAt2] : (char) 0;
                    if (c == 0) {
                        m10894q(this, "Invalid escaped char '" + charAt2 + '\'', 0, null, 6);
                        throw null;
                    }
                    ((StringBuilder) this.f22219e).append(c);
                }
                i = mo10897A(i3);
                if (i == -1) {
                    m10894q(this, "Unexpected EOF", i, null, 4);
                    throw null;
                }
            } else {
                i2++;
                if (i2 >= charSequence.length()) {
                    mo10904b(i, i2);
                    i = mo10897A(i2);
                    if (i == -1) {
                        m10894q(this, "Unexpected EOF", i, null, 4);
                        throw null;
                    }
                } else {
                    continue;
                    charAt = charSequence.charAt(i2);
                }
            }
            i2 = i;
            z = true;
            charAt = charSequence.charAt(i2);
        }
        String mo10900E = !z ? mo10900E(i, i2) : m10915m(i, i2);
        this.f22216b = i2 + 1;
        return mo10900E;
    }

    /* renamed from: l */
    public String m10914l() {
        String str = (String) this.f22218d;
        if (str != null) {
            AbstractC10379bz0.m10862n(str);
            this.f22218d = null;
            return str;
        }
        int mo10899D = mo10899D();
        if (mo10899D >= mo10921u().length() || mo10899D == -1) {
            m10894q(this, "EOF", mo10899D, null, 4);
            throw null;
        }
        byte m1344r = Cg2.m1344r(mo10921u().charAt(mo10899D));
        if (m1344r == 1) {
            return m10912j();
        }
        if (m1344r != 0) {
            m10894q(this, "Expected beginning of the string, but got " + mo10921u().charAt(mo10899D), 0, null, 6);
            throw null;
        }
        boolean z = false;
        while (Cg2.m1344r(mo10921u().charAt(mo10899D)) == 0) {
            mo10899D++;
            if (mo10899D >= mo10921u().length()) {
                mo10904b(this.f22216b, mo10899D);
                int mo10897A = mo10897A(mo10899D);
                if (mo10897A == -1) {
                    this.f22216b = mo10899D;
                    return m10915m(0, 0);
                }
                mo10899D = mo10897A;
                z = true;
            }
        }
        String mo10900E = !z ? mo10900E(this.f22216b, mo10899D) : m10915m(this.f22216b, mo10899D);
        this.f22216b = mo10899D;
        return mo10900E;
    }

    /* renamed from: m */
    public String m10915m(int i, int i2) {
        mo10904b(i, i2);
        StringBuilder sb = (StringBuilder) this.f22219e;
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        sb.setLength(0);
        return sb2;
    }

    /* renamed from: n */
    public void mo10916n() {
    }

    /* renamed from: o */
    public void m10917o() {
        if (mo10908f() == 10) {
            return;
        }
        m10894q(this, "Expected EOF after parsing, but had " + mo10921u().charAt(this.f22216b - 1) + " instead", 0, null, 6);
        throw null;
    }

    /* renamed from: p */
    public void m10918p(int i, String str, String str2) {
        AbstractC10379bz0.m10865q(str, "message");
        AbstractC10379bz0.m10865q(str2, "hint");
        String concat = str2.length() == 0 ? "" : IOUtils.LINE_SEPARATOR_UNIX.concat(str2);
        StringBuilder m4816w = AbstractC9327Mm1.m4816w(str, " at path: ");
        m4816w.append(((C0473H9) this.f22217c).m2996n());
        m4816w.append(concat);
        throw C10987fk0.m29563f(mo10921u(), m4816w.toString(), i);
    }

    /* renamed from: r */
    public void m10919r(byte b, boolean z) {
        String m1343q0 = Cg2.m1343q0(b);
        int i = z ? this.f22216b - 1 : this.f22216b;
        m10894q(this, AbstractC0804Lz.m4594k("Expected ", m1343q0, ", but had '", (this.f22216b == mo10921u().length() || i < 0) ? "EOF" : String.valueOf(mo10921u().charAt(i)), "' instead"), i, null, 4);
        throw null;
    }

    /* renamed from: t */
    public int m10920t(int i, CharSequence charSequence) {
        char charAt = charSequence.charAt(i);
        if ('0' <= charAt && charAt < ':') {
            return charAt - '0';
        }
        if ('a' <= charAt && charAt < 'g') {
            return charAt - 'W';
        }
        if ('A' <= charAt && charAt < 'G') {
            return charAt - '7';
        }
        m10894q(this, "Invalid toHexChar char '" + charAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public String toString() {
        switch (this.f22215a) {
            case 0:
                StringBuilder sb = new StringBuilder("JsonReader(source='");
                sb.append((Object) mo10921u());
                sb.append("', currentPosition=");
                return AbstractC8323vk.m35204o(sb, this.f22216b, ')');
            default:
                return super.toString();
        }
    }

    /* renamed from: u */
    public abstract CharSequence mo10921u();

    /* renamed from: v */
    public int m10922v(InterfaceC12520p50 interfaceC12520p50, E80 e80) {
        long j;
        InterfaceC1124Qn interfaceC1124Qn = (InterfaceC1124Qn) this.f22218d;
        while (true) {
            C0921Nn c0921Nn = (C0921Nn) Assertions.checkStateNotNull((C0921Nn) this.f22219e);
            long j2 = c0921Nn.f10429f;
            long j3 = c0921Nn.f10430g;
            j = c0921Nn.f10431h;
            if (j3 - j2 <= this.f22216b) {
                this.f22219e = null;
                interfaceC1124Qn.mo3354d();
                return m10893B(interfaceC12520p50, j2, e80);
            }
            long position = j - interfaceC12520p50.getPosition();
            if (position < 0 || position > 262144) {
                break;
            }
            interfaceC12520p50.mo5279i((int) position);
            interfaceC12520p50.mo5272b();
            C1053Pn mo2986b = interfaceC1124Qn.mo2986b(interfaceC12520p50, c0921Nn.f10425b);
            int i = mo2986b.f11886c;
            long j4 = mo2986b.f11884a;
            long j5 = mo2986b.f11885b;
            if (i == -3) {
                this.f22219e = null;
                interfaceC1124Qn.mo3354d();
                return m10893B(interfaceC12520p50, j, e80);
            }
            if (i == -2) {
                c0921Nn.f10427d = j4;
                c0921Nn.f10429f = j5;
                c0921Nn.f10431h = C0921Nn.m5031a(c0921Nn.f10425b, j4, c0921Nn.f10428e, j5, c0921Nn.f10430g, c0921Nn.f10426c);
            } else {
                if (i != -1) {
                    if (i != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    long position2 = j5 - interfaceC12520p50.getPosition();
                    if (position2 >= 0 && position2 <= 262144) {
                        interfaceC12520p50.mo5279i((int) position2);
                    }
                    this.f22219e = null;
                    interfaceC1124Qn.mo3354d();
                    return m10893B(interfaceC12520p50, j5, e80);
                }
                c0921Nn.f10428e = j4;
                c0921Nn.f10430g = j5;
                c0921Nn.f10431h = C0921Nn.m5031a(c0921Nn.f10425b, c0921Nn.f10427d, j4, c0921Nn.f10429f, j5, c0921Nn.f10426c);
            }
        }
        return m10893B(interfaceC12520p50, j, e80);
    }

    /* renamed from: x */
    public abstract String mo10923x(String str);

    /* renamed from: y */
    public byte m10924y() {
        CharSequence mo10921u = mo10921u();
        int i = this.f22216b;
        while (true) {
            int mo10897A = mo10897A(i);
            if (mo10897A == -1) {
                this.f22216b = mo10897A;
                return (byte) 10;
            }
            char charAt = mo10921u.charAt(mo10897A);
            if (charAt != '\t' && charAt != '\n' && charAt != '\r' && charAt != ' ') {
                this.f22216b = mo10897A;
                return Cg2.m1344r(charAt);
            }
            i = mo10897A + 1;
        }
    }

    /* renamed from: z */
    public String m10925z() {
        if (m10924y() != 1) {
            return null;
        }
        String m10912j = m10912j();
        this.f22218d = m10912j;
        return m10912j;
    }

    public AbstractC1989c1() {
        C0473H9 c0473h9 = new C0473H9(7);
        c0473h9.f5504c = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        c0473h9.f5505d = iArr;
        c0473h9.f5503b = -1;
        this.f22217c = c0473h9;
        this.f22219e = new StringBuilder();
    }
}
