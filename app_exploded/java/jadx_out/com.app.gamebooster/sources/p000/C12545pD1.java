package p000;

/* renamed from: pD1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C12545pD1 extends AbstractC1989c1 {

    /* renamed from: f */
    public final K71 f54642f;

    /* renamed from: g */
    public final char[] f54643g;

    /* renamed from: h */
    public int f54644h = 128;

    /* renamed from: i */
    public final C0915Nh f54645i;

    public C12545pD1(K71 k71, char[] cArr) {
        this.f54642f = k71;
        this.f54643g = cArr;
        this.f54645i = new C0915Nh(cArr);
        m33187H(0);
    }

    @Override // p000.AbstractC1989c1
    /* renamed from: A */
    public final int mo10897A(int i) {
        C0915Nh c0915Nh = this.f54645i;
        if (i < c0915Nh.f10380b) {
            return i;
        }
        this.f22216b = i;
        mo10916n();
        return (this.f22216b != 0 || c0915Nh.length() == 0) ? -1 : 0;
    }

    @Override // p000.AbstractC1989c1
    /* renamed from: D */
    public int mo10899D() {
        int mo10897A;
        char c;
        int i = this.f22216b;
        while (true) {
            mo10897A = mo10897A(i);
            if (mo10897A == -1 || !((c = this.f54645i.f10379a[mo10897A]) == ' ' || c == '\n' || c == '\r' || c == '\t')) {
                break;
            }
            i = mo10897A + 1;
        }
        this.f22216b = mo10897A;
        return mo10897A;
    }

    @Override // p000.AbstractC1989c1
    /* renamed from: E */
    public final String mo10900E(int i, int i2) {
        C0915Nh c0915Nh = this.f54645i;
        return E12.m1722i0(c0915Nh.f10379a, i, Math.min(i2, c0915Nh.f10380b));
    }

    /* renamed from: H */
    public final void m33187H(int i) {
        C0915Nh c0915Nh = this.f54645i;
        char[] cArr = c0915Nh.f10379a;
        if (i != 0) {
            int i2 = this.f22216b;
            AbstractC7626li.m32289h0(cArr, cArr, 0, i2, i2 + i);
        }
        int i3 = c0915Nh.f10380b;
        while (true) {
            if (i == i3) {
                break;
            }
            K71 k71 = this.f54642f;
            k71.getClass();
            int m29219a = ((C6528ew) k71.f7670b).m29219a(cArr, i, i3 - i);
            if (m29219a == -1) {
                c0915Nh.f10380b = Math.min(c0915Nh.f10379a.length, i);
                this.f54644h = -1;
                break;
            }
            i += m29219a;
        }
        this.f22216b = 0;
    }

    /* renamed from: I */
    public final void m33188I() {
        C1455Vv c1455Vv = C1455Vv.f16578c;
        c1455Vv.getClass();
        char[] cArr = this.f54643g;
        AbstractC10379bz0.m10865q(cArr, "array");
        if (cArr.length == 16384) {
            c1455Vv.m8278a(cArr);
        } else {
            throw new IllegalArgumentException(("Inconsistent internal invariant: unexpected array size " + cArr.length).toString());
        }
    }

    @Override // p000.AbstractC1989c1
    /* renamed from: b */
    public final void mo10904b(int i, int i2) {
        ((StringBuilder) this.f22219e).append(this.f54645i.f10379a, i, i2 - i);
    }

    @Override // p000.AbstractC1989c1
    /* renamed from: c */
    public boolean mo10905c() {
        mo10916n();
        int i = this.f22216b;
        while (true) {
            int mo10897A = mo10897A(i);
            if (mo10897A == -1) {
                this.f22216b = mo10897A;
                return false;
            }
            char c = this.f54645i.f10379a[mo10897A];
            if (c != ' ' && c != '\n' && c != '\r' && c != '\t') {
                this.f22216b = mo10897A;
                return AbstractC1989c1.m10896w(c);
            }
            i = mo10897A + 1;
        }
    }

    @Override // p000.AbstractC1989c1
    /* renamed from: e */
    public final String mo10907e() {
        mo10910h('\"');
        int i = this.f22216b;
        C0915Nh c0915Nh = this.f54645i;
        int i2 = c0915Nh.f10380b;
        char[] cArr = c0915Nh.f10379a;
        int i3 = i;
        while (true) {
            if (i3 >= i2) {
                i3 = -1;
                break;
            }
            if (cArr[i3] == '\"') {
                break;
            }
            i3++;
        }
        if (i3 == -1) {
            int mo10897A = mo10897A(i);
            if (mo10897A != -1) {
                return m10913k(c0915Nh, this.f22216b, mo10897A);
            }
            AbstractC1989c1.m10895s(this, (byte) 1);
            throw null;
        }
        for (int i4 = i; i4 < i3; i4++) {
            if (cArr[i4] == '\\') {
                return m10913k(c0915Nh, this.f22216b, i4);
            }
        }
        this.f22216b = i3 + 1;
        return E12.m1722i0(cArr, i, Math.min(i3, c0915Nh.f10380b));
    }

    @Override // p000.AbstractC1989c1
    /* renamed from: f */
    public byte mo10908f() {
        mo10916n();
        int i = this.f22216b;
        while (true) {
            int mo10897A = mo10897A(i);
            if (mo10897A == -1) {
                this.f22216b = mo10897A;
                return (byte) 10;
            }
            int i2 = mo10897A + 1;
            byte m1344r = Cg2.m1344r(this.f54645i.f10379a[mo10897A]);
            if (m1344r != 3) {
                this.f22216b = i2;
                return m1344r;
            }
            i = i2;
        }
    }

    @Override // p000.AbstractC1989c1
    /* renamed from: h */
    public void mo10910h(char c) {
        mo10916n();
        int i = this.f22216b;
        while (true) {
            int mo10897A = mo10897A(i);
            if (mo10897A == -1) {
                this.f22216b = mo10897A;
                m10902G(c);
                throw null;
            }
            int i2 = mo10897A + 1;
            char c2 = this.f54645i.f10379a[mo10897A];
            if (c2 != ' ' && c2 != '\n' && c2 != '\r' && c2 != '\t') {
                this.f22216b = i2;
                if (c2 == c) {
                    return;
                }
                m10902G(c);
                throw null;
            }
            i = i2;
        }
    }

    @Override // p000.AbstractC1989c1
    /* renamed from: n */
    public final void mo10916n() {
        int i = this.f54645i.f10380b - this.f22216b;
        if (i > this.f54644h) {
            return;
        }
        m33187H(i);
    }

    @Override // p000.AbstractC1989c1
    /* renamed from: u */
    public final CharSequence mo10921u() {
        return this.f54645i;
    }

    @Override // p000.AbstractC1989c1
    /* renamed from: x */
    public final String mo10923x(String str) {
        AbstractC10379bz0.m10865q(str, "keyToMatch");
        return null;
    }
}
