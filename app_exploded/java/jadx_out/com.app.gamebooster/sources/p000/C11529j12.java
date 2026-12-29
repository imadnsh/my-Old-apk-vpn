package p000;

import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: j12, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C11529j12 extends FB1 implements JB0 {

    /* renamed from: f */
    public final AbstractC13190tB0 f49712f;

    /* renamed from: g */
    public final Qv2 f49713g;

    /* renamed from: h */
    public final AbstractC1989c1 f49714h;

    /* renamed from: i */
    public final C14084yj1 f49715i;

    /* renamed from: j */
    public int f49716j;

    /* renamed from: k */
    public final EB0 f49717k;

    /* renamed from: l */
    public final RB0 f49718l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11529j12(AbstractC13190tB0 abstractC13190tB0, Qv2 qv2, AbstractC1989c1 abstractC1989c1, AQ1 aq1) {
        super(5);
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        this.f49712f = abstractC13190tB0;
        this.f49713g = qv2;
        this.f49714h = abstractC1989c1;
        this.f49715i = abstractC13190tB0.f57602b;
        this.f49716j = -1;
        EB0 eb0 = abstractC13190tB0.f57601a;
        this.f49717k = eb0;
        this.f49718l = eb0.f3195e ? null : new RB0(aq1);
    }

    @Override // p000.FB1, p000.InterfaceC0415GM
    /* renamed from: A */
    public final String mo2177A() {
        return this.f49714h.m10912j();
    }

    @Override // p000.FB1, p000.InterfaceC0415GM
    /* renamed from: B */
    public final int mo2178B(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "enumDescriptor");
        AbstractC1989c1 abstractC1989c1 = this.f49714h;
        return LV1.m4346B(aq1, this.f49712f, abstractC1989c1.m10912j(), " at path ".concat(((C0473H9) abstractC1989c1.f22217c).m2996n()));
    }

    @Override // p000.FB1, p000.InterfaceC0415GM
    /* renamed from: C */
    public final boolean mo2179C() {
        RB0 rb0 = this.f49718l;
        if (!(rb0 != null ? rb0.f12939b : false)) {
            AbstractC1989c1 abstractC1989c1 = this.f49714h;
            int mo10897A = abstractC1989c1.mo10897A(abstractC1989c1.mo10899D());
            int length = abstractC1989c1.mo10921u().length() - mo10897A;
            boolean z = false;
            if (length >= 4 && mo10897A != -1) {
                int i = 0;
                while (true) {
                    if (i < 4) {
                        if ("null".charAt(i) != abstractC1989c1.mo10921u().charAt(mo10897A + i)) {
                            break;
                        }
                        i++;
                    } else if (length <= 4 || Cg2.m1344r(abstractC1989c1.mo10921u().charAt(mo10897A + 4)) != 0) {
                        z = true;
                        abstractC1989c1.f22216b = mo10897A + 4;
                    }
                }
            }
            if (!z) {
                return true;
            }
        }
        return false;
    }

    @Override // p000.FB1, p000.InterfaceC0415GM
    /* renamed from: E */
    public final byte mo2181E() {
        AbstractC1989c1 abstractC1989c1 = this.f49714h;
        long m10911i = abstractC1989c1.m10911i();
        byte b = (byte) m10911i;
        if (m10911i == b) {
            return b;
        }
        AbstractC1989c1.m10894q(abstractC1989c1, "Failed to parse byte for input '" + m10911i + '\'', 0, null, 6);
        throw null;
    }

    @Override // p000.InterfaceC0415GM, p000.InterfaceC7519kC
    /* renamed from: a */
    public final C14084yj1 mo2562a() {
        return this.f49715i;
    }

    @Override // p000.FB1, p000.InterfaceC7519kC
    /* renamed from: b */
    public final void mo2186b(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        if (this.f49712f.f57601a.f3192b && aq1.mo109e() == 0) {
            while (mo4084x(aq1) != -1) {
            }
        }
        AbstractC1989c1 abstractC1989c1 = this.f49714h;
        if (abstractC1989c1.m10901F()) {
            C10987fk0.m29545S(abstractC1989c1, "");
            throw null;
        }
        abstractC1989c1.mo10910h(this.f49713g.f12791b);
        C0473H9 c0473h9 = (C0473H9) abstractC1989c1.f22217c;
        int i = c0473h9.f5503b;
        int[] iArr = (int[]) c0473h9.f5505d;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            c0473h9.f5503b = i - 1;
        }
        int i2 = c0473h9.f5503b;
        if (i2 != -1) {
            c0473h9.f5503b = i2 - 1;
        }
    }

    @Override // p000.FB1, p000.InterfaceC0415GM
    /* renamed from: c */
    public final InterfaceC7519kC mo2187c(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        AbstractC13190tB0 abstractC13190tB0 = this.f49712f;
        Qv2 m9069d = Zo2.m9069d(abstractC13190tB0, aq1);
        AbstractC1989c1 abstractC1989c1 = this.f49714h;
        C0473H9 c0473h9 = (C0473H9) abstractC1989c1.f22217c;
        int i = c0473h9.f5503b + 1;
        c0473h9.f5503b = i;
        Object[] objArr = (Object[]) c0473h9.f5504c;
        if (i == objArr.length) {
            int i2 = i * 2;
            Object[] copyOf = Arrays.copyOf(objArr, i2);
            AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
            c0473h9.f5504c = copyOf;
            int[] copyOf2 = Arrays.copyOf((int[]) c0473h9.f5505d, i2);
            AbstractC10379bz0.m10864p(copyOf2, "copyOf(...)");
            c0473h9.f5505d = copyOf2;
        }
        ((Object[]) c0473h9.f5504c)[i] = aq1;
        abstractC1989c1.mo10910h(m9069d.f12790a);
        if (abstractC1989c1.m10924y() != 4) {
            int ordinal = m9069d.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new C11529j12(abstractC13190tB0, m9069d, abstractC1989c1, aq1) : (this.f49713g == m9069d && abstractC13190tB0.f57601a.f3195e) ? this : new C11529j12(abstractC13190tB0, m9069d, abstractC1989c1, aq1);
        }
        AbstractC1989c1.m10894q(abstractC1989c1, "Unexpected leading comma", 0, null, 6);
        throw null;
    }

    @Override // p000.JB0
    /* renamed from: d */
    public final AbstractC13190tB0 mo3751d() {
        return this.f49712f;
    }

    @Override // p000.JB0
    /* renamed from: g */
    public final OB0 mo3752g() {
        return new C6454dm(this.f49712f.f57601a, this.f49714h).m28907y();
    }

    @Override // p000.FB1, p000.InterfaceC0415GM
    /* renamed from: j */
    public final int mo2195j() {
        AbstractC1989c1 abstractC1989c1 = this.f49714h;
        long m10911i = abstractC1989c1.m10911i();
        int i = (int) m10911i;
        if (m10911i == i) {
            return i;
        }
        AbstractC1989c1.m10894q(abstractC1989c1, "Failed to parse int for input '" + m10911i + '\'', 0, null, 6);
        throw null;
    }

    @Override // p000.FB1, p000.InterfaceC0415GM
    /* renamed from: k */
    public final InterfaceC0415GM mo2196k(AQ1 aq1) {
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        return AbstractC11855l12.m32123a(aq1) ? new KB0(this.f49714h, this.f49712f) : this;
    }

    @Override // p000.FB1, p000.InterfaceC0415GM
    /* renamed from: m */
    public final long mo2198m() {
        return this.f49714h.m10911i();
    }

    @Override // p000.FB1, p000.InterfaceC0415GM
    /* renamed from: p */
    public final short mo2200p() {
        AbstractC1989c1 abstractC1989c1 = this.f49714h;
        long m10911i = abstractC1989c1.m10911i();
        short s = (short) m10911i;
        if (m10911i == s) {
            return s;
        }
        AbstractC1989c1.m10894q(abstractC1989c1, "Failed to parse short for input '" + m10911i + '\'', 0, null, 6);
        throw null;
    }

    @Override // p000.FB1, p000.InterfaceC0415GM
    /* renamed from: q */
    public final float mo2201q() {
        AbstractC1989c1 abstractC1989c1 = this.f49714h;
        String m10914l = abstractC1989c1.m10914l();
        try {
            float parseFloat = Float.parseFloat(m10914l);
            if (!Float.isInfinite(parseFloat) && !Float.isNaN(parseFloat)) {
                return parseFloat;
            }
            C10987fk0.m29590s0(abstractC1989c1, Float.valueOf(parseFloat));
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC1989c1.m10894q(abstractC1989c1, AbstractC9327Mm1.m4803j('\'', "Failed to parse type 'float' for input '", m10914l), 0, null, 6);
            throw null;
        }
    }

    @Override // p000.FB1, p000.InterfaceC0415GM
    /* renamed from: s */
    public final double mo2203s() {
        AbstractC1989c1 abstractC1989c1 = this.f49714h;
        String m10914l = abstractC1989c1.m10914l();
        try {
            double parseDouble = Double.parseDouble(m10914l);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return parseDouble;
            }
            C10987fk0.m29590s0(abstractC1989c1, Double.valueOf(parseDouble));
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC1989c1.m10894q(abstractC1989c1, AbstractC9327Mm1.m4803j('\'', "Failed to parse type 'double' for input '", m10914l), 0, null, 6);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010b  */
    @Override // p000.FB1, p000.InterfaceC0415GM
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo2204t(p000.InterfaceC14014yF0 r10) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C11529j12.mo2204t(yF0):java.lang.Object");
    }

    @Override // p000.FB1, p000.InterfaceC0415GM
    /* renamed from: u */
    public final boolean mo2205u() {
        boolean z;
        boolean z2;
        AbstractC1989c1 abstractC1989c1 = this.f49714h;
        int mo10899D = abstractC1989c1.mo10899D();
        if (mo10899D == abstractC1989c1.mo10921u().length()) {
            AbstractC1989c1.m10894q(abstractC1989c1, "EOF", 0, null, 6);
            throw null;
        }
        if (abstractC1989c1.mo10921u().charAt(mo10899D) == '\"') {
            mo10899D++;
            z = true;
        } else {
            z = false;
        }
        int mo10897A = abstractC1989c1.mo10897A(mo10899D);
        if (mo10897A >= abstractC1989c1.mo10921u().length() || mo10897A == -1) {
            AbstractC1989c1.m10894q(abstractC1989c1, "EOF", 0, null, 6);
            throw null;
        }
        int i = mo10897A + 1;
        int charAt = abstractC1989c1.mo10921u().charAt(mo10897A) | ' ';
        if (charAt == 102) {
            abstractC1989c1.m10906d(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                AbstractC1989c1.m10894q(abstractC1989c1, "Expected valid boolean literal prefix, but had '" + abstractC1989c1.m10914l() + '\'', 0, null, 6);
                throw null;
            }
            abstractC1989c1.m10906d(i, "rue");
            z2 = true;
        }
        if (!z) {
            return z2;
        }
        if (abstractC1989c1.f22216b == abstractC1989c1.mo10921u().length()) {
            AbstractC1989c1.m10894q(abstractC1989c1, "EOF", 0, null, 6);
            throw null;
        }
        if (abstractC1989c1.mo10921u().charAt(abstractC1989c1.f22216b) == '\"') {
            abstractC1989c1.f22216b++;
            return z2;
        }
        AbstractC1989c1.m10894q(abstractC1989c1, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // p000.FB1, p000.InterfaceC0415GM
    /* renamed from: v */
    public final char mo2206v() {
        AbstractC1989c1 abstractC1989c1 = this.f49714h;
        String m10914l = abstractC1989c1.m10914l();
        if (m10914l.length() == 1) {
            return m10914l.charAt(0);
        }
        AbstractC1989c1.m10894q(abstractC1989c1, AbstractC9327Mm1.m4803j('\'', "Expected single char, but got '", m10914l), 0, null, 6);
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000.InterfaceC7519kC
    /* renamed from: x */
    public final int mo4084x(AQ1 aq1) {
        AbstractC1989c1 abstractC1989c1 = this.f49714h;
        C0473H9 c0473h9 = (C0473H9) abstractC1989c1.f22217c;
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        Qv2 qv2 = this.f49713g;
        int ordinal = qv2.ordinal();
        char c = ':';
        int i = 0;
        r10 = false;
        boolean z = false;
        int i2 = -1;
        if (ordinal == 0) {
            boolean m10901F = abstractC1989c1.m10901F();
            while (true) {
                boolean mo10905c = abstractC1989c1.mo10905c();
                RB0 rb0 = this.f49718l;
                if (mo10905c) {
                    String mo10907e = abstractC1989c1.mo10907e();
                    abstractC1989c1.mo10910h(c);
                    int m4345A = LV1.m4345A(aq1, this.f49712f, mo10907e);
                    if (m4345A != -3) {
                        if (rb0 != null) {
                            C7683mZ c7683mZ = rb0.f12938a;
                            if (m4345A < 64) {
                                c7683mZ.f52562c |= 1 << m4345A;
                            } else {
                                int i3 = (m4345A >>> 6) - 1;
                                long[] jArr = c7683mZ.f52563d;
                                jArr[i3] = jArr[i3] | (1 << (m4345A & 63));
                            }
                        }
                        i2 = m4345A;
                    } else {
                        if (!this.f49717k.f3192b) {
                            abstractC1989c1.m10918p(AbstractC13814x12.m35602N0(abstractC1989c1.mo10900E(0, abstractC1989c1.f22216b), mo10907e, 0, 6), AbstractC9327Mm1.m4803j('\'', "Encountered an unknown key '", mo10907e), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
                            throw null;
                        }
                        ArrayList arrayList = new ArrayList();
                        byte m10924y = abstractC1989c1.m10924y();
                        if (m10924y == 8 || m10924y == 6) {
                            while (true) {
                                byte m10924y2 = abstractC1989c1.m10924y();
                                if (m10924y2 == 1) {
                                    abstractC1989c1.mo10907e();
                                } else {
                                    if (m10924y2 == 8 || m10924y2 == 6) {
                                        arrayList.add(Byte.valueOf(m10924y2));
                                    } else if (m10924y2 == 9) {
                                        if (((Number) AbstractC8207tz.m34804Z0(arrayList)).byteValue() != 8) {
                                            throw C10987fk0.m29563f(abstractC1989c1.mo10921u(), "found ] instead of } at path: " + c0473h9, abstractC1989c1.f22216b);
                                        }
                                        AbstractC8539yz.m36250C0(arrayList);
                                    } else if (m10924y2 == 7) {
                                        if (((Number) AbstractC8207tz.m34804Z0(arrayList)).byteValue() != 6) {
                                            throw C10987fk0.m29563f(abstractC1989c1.mo10921u(), "found } instead of ] at path: " + c0473h9, abstractC1989c1.f22216b);
                                        }
                                        AbstractC8539yz.m36250C0(arrayList);
                                    } else if (m10924y2 == 10) {
                                        AbstractC1989c1.m10894q(abstractC1989c1, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6);
                                        throw null;
                                    }
                                    abstractC1989c1.mo10908f();
                                    if (arrayList.size() == 0) {
                                        break;
                                    }
                                }
                            }
                        } else {
                            abstractC1989c1.m10914l();
                        }
                        m10901F = abstractC1989c1.m10901F();
                        c = ':';
                    }
                } else {
                    if (m10901F) {
                        C10987fk0.m29545S(abstractC1989c1, "object");
                        throw null;
                    }
                    if (rb0 != null) {
                        C7683mZ c7683mZ2 = rb0.f12938a;
                        C0443Gg c0443Gg = c7683mZ2.f52561b;
                        AQ1 aq12 = c7683mZ2.f52560a;
                        int mo109e = aq12.mo109e();
                        while (true) {
                            long j = c7683mZ2.f52562c;
                            long j2 = -1;
                            if (j != -1) {
                                int numberOfTrailingZeros = Long.numberOfTrailingZeros(~j);
                                c7683mZ2.f52562c |= 1 << numberOfTrailingZeros;
                                if (((Boolean) c0443Gg.invoke(aq12, Integer.valueOf(numberOfTrailingZeros))).booleanValue()) {
                                    i2 = numberOfTrailingZeros;
                                    break;
                                }
                            } else if (mo109e > 64) {
                                long[] jArr2 = c7683mZ2.f52563d;
                                int length = jArr2.length;
                                loop3: while (i < length) {
                                    int i4 = i + 1;
                                    int i5 = i4 * 64;
                                    long j3 = jArr2[i];
                                    while (j3 != j2) {
                                        int numberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j3);
                                        j3 |= 1 << numberOfTrailingZeros2;
                                        int i6 = numberOfTrailingZeros2 + i5;
                                        if (((Boolean) c0443Gg.invoke(aq12, Integer.valueOf(i6))).booleanValue()) {
                                            jArr2[i] = j3;
                                            i2 = i6;
                                            break loop3;
                                        }
                                        j2 = -1;
                                    }
                                    jArr2[i] = j3;
                                    i = i4;
                                    j2 = -1;
                                }
                            }
                        }
                    }
                    i2 = -1;
                }
            }
        } else if (ordinal != 2) {
            boolean m10901F2 = abstractC1989c1.m10901F();
            if (abstractC1989c1.mo10905c()) {
                int i7 = this.f49716j;
                if (i7 != -1 && !m10901F2) {
                    AbstractC1989c1.m10894q(abstractC1989c1, "Expected end of the array or comma", 0, null, 6);
                    throw null;
                }
                i2 = i7 + 1;
                this.f49716j = i2;
            } else if (m10901F2) {
                C10987fk0.m29545S(abstractC1989c1, "array");
                throw null;
            }
        } else {
            int i8 = this.f49716j;
            Object[] objArr = i8 % 2 != 0;
            if (objArr != true) {
                abstractC1989c1.mo10910h(':');
            } else if (i8 != -1) {
                z = abstractC1989c1.m10901F();
            }
            if (abstractC1989c1.mo10905c()) {
                if (objArr != false) {
                    if (this.f49716j == -1) {
                        int i9 = abstractC1989c1.f22216b;
                        if (z) {
                            AbstractC1989c1.m10894q(abstractC1989c1, "Unexpected leading comma", i9, null, 4);
                            throw null;
                        }
                    } else {
                        int i10 = abstractC1989c1.f22216b;
                        if (!z) {
                            AbstractC1989c1.m10894q(abstractC1989c1, "Expected comma after the key-value pair", i10, null, 4);
                            throw null;
                        }
                    }
                }
                i2 = this.f49716j + 1;
                this.f49716j = i2;
            } else if (z) {
                C10987fk0.m29545S(abstractC1989c1, "object");
                throw null;
            }
        }
        if (qv2 != Qv2.f12786e) {
            ((int[]) c0473h9.f5505d)[c0473h9.f5503b] = i2;
        }
        return i2;
    }

    @Override // p000.FB1, p000.InterfaceC7519kC
    /* renamed from: z */
    public final Object mo2209z(AQ1 aq1, int i, InterfaceC14014yF0 interfaceC14014yF0, Object obj) {
        C0473H9 c0473h9 = (C0473H9) this.f49714h.f22217c;
        AbstractC10379bz0.m10865q(aq1, "descriptor");
        AbstractC10379bz0.m10865q(interfaceC14014yF0, "deserializer");
        boolean z = this.f49713g == Qv2.f12786e && (i & 1) == 0;
        if (z) {
            int[] iArr = (int[]) c0473h9.f5505d;
            int i2 = c0473h9.f5503b;
            if (iArr[i2] == -2) {
                ((Object[]) c0473h9.f5504c)[i2] = W81.f16754f;
            }
        }
        Object mo2209z = super.mo2209z(aq1, i, interfaceC14014yF0, obj);
        if (z) {
            int[] iArr2 = (int[]) c0473h9.f5505d;
            int i3 = c0473h9.f5503b;
            if (iArr2[i3] != -2) {
                int i4 = i3 + 1;
                c0473h9.f5503b = i4;
                Object[] objArr = (Object[]) c0473h9.f5504c;
                if (i4 == objArr.length) {
                    int i5 = i4 * 2;
                    Object[] copyOf = Arrays.copyOf(objArr, i5);
                    AbstractC10379bz0.m10864p(copyOf, "copyOf(...)");
                    c0473h9.f5504c = copyOf;
                    int[] copyOf2 = Arrays.copyOf((int[]) c0473h9.f5505d, i5);
                    AbstractC10379bz0.m10864p(copyOf2, "copyOf(...)");
                    c0473h9.f5505d = copyOf2;
                }
            }
            Object[] objArr2 = (Object[]) c0473h9.f5504c;
            int i6 = c0473h9.f5503b;
            objArr2[i6] = mo2209z;
            ((int[]) c0473h9.f5505d)[i6] = -2;
        }
        return mo2209z;
    }
}
