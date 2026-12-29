package p000;

import androidx.media3.common.util.ParsableByteArray;

/* renamed from: bj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1970bj implements InterfaceC1703Zi {

    /* renamed from: a */
    public final /* synthetic */ int f21962a = 2;

    /* renamed from: b */
    public int f21963b;

    /* renamed from: c */
    public int f21964c;

    /* renamed from: d */
    public int f21965d;

    /* renamed from: e */
    public int f21966e;

    /* renamed from: f */
    public final Object f21967f;

    public C1970bj(C8380wd c8380wd, long j) {
        String str = c8380wd.f59823b;
        C1774aj c1774aj = new C1774aj();
        c1774aj.f20285d = str;
        c1774aj.f20283b = -1;
        c1774aj.f20284c = -1;
        this.f21967f = c1774aj;
        this.f21963b = C13512v92.m35091f(j);
        this.f21964c = C13512v92.m35090e(j);
        this.f21965d = -1;
        this.f21966e = -1;
        int m35091f = C13512v92.m35091f(j);
        int m35090e = C13512v92.m35090e(j);
        if (m35091f < 0 || m35091f > str.length()) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(m35091f, "start (", ") offset is outside of text region ");
            m4814u.append(str.length());
            throw new IndexOutOfBoundsException(m4814u.toString());
        }
        if (m35090e < 0 || m35090e > str.length()) {
            StringBuilder m4814u2 = AbstractC9327Mm1.m4814u(m35090e, "end (", ") offset is outside of text region ");
            m4814u2.append(str.length());
            throw new IndexOutOfBoundsException(m4814u2.toString());
        }
        if (m35091f > m35090e) {
            throw new IllegalArgumentException(GD0.m2524f(m35091f, "Do not set reversed range: ", m35090e, " > "));
        }
    }

    /* renamed from: a */
    public void m10702a(int i, int i2) {
        long m10785g = AbstractC10369bv2.m10785g(i, i2);
        ((C1774aj) this.f21967f).m9347y(i, i2, "");
        long m2715r0 = AbstractC8978Ga2.m2715r0(AbstractC10369bv2.m10785g(this.f21963b, this.f21964c), m10785g);
        m10709h(C13512v92.m35091f(m2715r0));
        m10708g(C13512v92.m35090e(m2715r0));
        int i3 = this.f21965d;
        if (i3 != -1) {
            long m2715r02 = AbstractC8978Ga2.m2715r0(AbstractC10369bv2.m10785g(i3, this.f21966e), m10785g);
            if (C13512v92.m35088c(m2715r02)) {
                this.f21965d = -1;
                this.f21966e = -1;
            } else {
                this.f21965d = C13512v92.m35091f(m2715r02);
                this.f21966e = C13512v92.m35090e(m2715r02);
            }
        }
    }

    /* renamed from: b */
    public char m10703b(int i) {
        C1774aj c1774aj = (C1774aj) this.f21967f;
        C0997Ow c0997Ow = (C0997Ow) c1774aj.f20286e;
        if (c0997Ow != null && i >= c1774aj.f20283b) {
            int m5447d = c0997Ow.f11260b - c0997Ow.m5447d();
            int i2 = c1774aj.f20283b;
            if (i >= m5447d + i2) {
                return ((String) c1774aj.f20285d).charAt(i - ((m5447d - c1774aj.f20284c) + i2));
            }
            int i3 = i - i2;
            int i4 = c0997Ow.f11261c;
            return i3 < i4 ? ((char[]) c0997Ow.f11263e)[i3] : ((char[]) c0997Ow.f11263e)[(i3 - i4) + c0997Ow.f11262d];
        }
        return ((String) c1774aj.f20285d).charAt(i);
    }

    /* renamed from: c */
    public C13512v92 m10704c() {
        int i = this.f21965d;
        if (i != -1) {
            return new C13512v92(AbstractC10369bv2.m10785g(i, this.f21966e));
        }
        return null;
    }

    /* renamed from: d */
    public void m10705d(int i, int i2, String str) {
        C1774aj c1774aj = (C1774aj) this.f21967f;
        if (i < 0 || i > c1774aj.m9337n()) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "start (", ") offset is outside of text region ");
            m4814u.append(c1774aj.m9337n());
            throw new IndexOutOfBoundsException(m4814u.toString());
        }
        if (i2 < 0 || i2 > c1774aj.m9337n()) {
            StringBuilder m4814u2 = AbstractC9327Mm1.m4814u(i2, "end (", ") offset is outside of text region ");
            m4814u2.append(c1774aj.m9337n());
            throw new IndexOutOfBoundsException(m4814u2.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(GD0.m2524f(i, "Do not set reversed range: ", i2, " > "));
        }
        c1774aj.m9347y(i, i2, str);
        m10709h(str.length() + i);
        m10708g(str.length() + i);
        this.f21965d = -1;
        this.f21966e = -1;
    }

    /* renamed from: e */
    public void m10706e(int i, int i2) {
        C1774aj c1774aj = (C1774aj) this.f21967f;
        if (i < 0 || i > c1774aj.m9337n()) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "start (", ") offset is outside of text region ");
            m4814u.append(c1774aj.m9337n());
            throw new IndexOutOfBoundsException(m4814u.toString());
        }
        if (i2 < 0 || i2 > c1774aj.m9337n()) {
            StringBuilder m4814u2 = AbstractC9327Mm1.m4814u(i2, "end (", ") offset is outside of text region ");
            m4814u2.append(c1774aj.m9337n());
            throw new IndexOutOfBoundsException(m4814u2.toString());
        }
        if (i >= i2) {
            throw new IllegalArgumentException(GD0.m2524f(i, "Do not set reversed or empty range: ", i2, " > "));
        }
        this.f21965d = i;
        this.f21966e = i2;
    }

    /* renamed from: f */
    public void m10707f(int i, int i2) {
        C1774aj c1774aj = (C1774aj) this.f21967f;
        if (i < 0 || i > c1774aj.m9337n()) {
            StringBuilder m4814u = AbstractC9327Mm1.m4814u(i, "start (", ") offset is outside of text region ");
            m4814u.append(c1774aj.m9337n());
            throw new IndexOutOfBoundsException(m4814u.toString());
        }
        if (i2 < 0 || i2 > c1774aj.m9337n()) {
            StringBuilder m4814u2 = AbstractC9327Mm1.m4814u(i2, "end (", ") offset is outside of text region ");
            m4814u2.append(c1774aj.m9337n());
            throw new IndexOutOfBoundsException(m4814u2.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(GD0.m2524f(i, "Do not set reversed range: ", i2, " > "));
        }
        m10709h(i);
        m10708g(i2);
    }

    /* renamed from: g */
    public void m10708g(int i) {
        if (!(i >= 0)) {
            AbstractC13308tw0.m34767a("Cannot set selectionEnd to a negative value: " + i);
        }
        this.f21964c = i;
    }

    /* renamed from: h */
    public void m10709h(int i) {
        if (!(i >= 0)) {
            AbstractC13308tw0.m34767a("Cannot set selectionStart to a negative value: " + i);
        }
        this.f21963b = i;
    }

    @Override // p000.InterfaceC1703Zi
    /* renamed from: j */
    public int mo245j() {
        ParsableByteArray parsableByteArray = (ParsableByteArray) this.f21967f;
        int i = this.f21964c;
        if (i == 8) {
            return parsableByteArray.readUnsignedByte();
        }
        if (i == 16) {
            return parsableByteArray.readUnsignedShort();
        }
        int i2 = this.f21965d;
        this.f21965d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.f21966e & 15;
        }
        int readUnsignedByte = parsableByteArray.readUnsignedByte();
        this.f21966e = readUnsignedByte;
        return (readUnsignedByte & 240) >> 4;
    }

    @Override // p000.InterfaceC1703Zi
    /* renamed from: p */
    public int mo250p() {
        return -1;
    }

    @Override // p000.InterfaceC1703Zi
    /* renamed from: s */
    public int mo253s() {
        return this.f21963b;
    }

    public String toString() {
        switch (this.f21962a) {
            case 1:
                return ((C1774aj) this.f21967f).toString();
            default:
                return super.toString();
        }
    }

    public C1970bj(int i, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.f21963b = i2;
        this.f21964c = i3;
        this.f21965d = i4;
        this.f21966e = i5;
        this.f21967f = bArr;
    }

    public C1970bj(C1439Vi c1439Vi) {
        ParsableByteArray parsableByteArray = c1439Vi.f16449c;
        this.f21967f = parsableByteArray;
        parsableByteArray.setPosition(12);
        this.f21964c = parsableByteArray.readUnsignedIntToInt() & 255;
        this.f21963b = parsableByteArray.readUnsignedIntToInt();
    }
}
