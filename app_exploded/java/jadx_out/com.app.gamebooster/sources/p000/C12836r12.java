package p000;

/* renamed from: r12, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C12836r12 extends AbstractC1989c1 {

    /* renamed from: f */
    public final String f55908f;

    public C12836r12(String str) {
        AbstractC10379bz0.m10865q(str, "source");
        this.f55908f = str;
    }

    @Override // p000.AbstractC1989c1
    /* renamed from: A */
    public final int mo10897A(int i) {
        if (i < this.f55908f.length()) {
            return i;
        }
        return -1;
    }

    @Override // p000.AbstractC1989c1
    /* renamed from: D */
    public int mo10899D() {
        char charAt;
        int i = this.f22216b;
        if (i == -1) {
            return i;
        }
        while (true) {
            String str = this.f55908f;
            if (i >= str.length() || !((charAt = str.charAt(i)) == ' ' || charAt == '\n' || charAt == '\r' || charAt == '\t')) {
                break;
            }
            i++;
        }
        this.f22216b = i;
        return i;
    }

    @Override // p000.AbstractC1989c1
    /* renamed from: c */
    public boolean mo10905c() {
        int i = this.f22216b;
        if (i == -1) {
            return false;
        }
        while (true) {
            String str = this.f55908f;
            if (i >= str.length()) {
                this.f22216b = i;
                return false;
            }
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.f22216b = i;
                return AbstractC1989c1.m10896w(charAt);
            }
            i++;
        }
    }

    @Override // p000.AbstractC1989c1
    /* renamed from: e */
    public final String mo10907e() {
        mo10910h('\"');
        int i = this.f22216b;
        String str = this.f55908f;
        int m35596H0 = AbstractC13814x12.m35596H0(str, '\"', i, 4);
        if (m35596H0 == -1) {
            m10914l();
            m10919r((byte) 1, false);
            throw null;
        }
        for (int i2 = i; i2 < m35596H0; i2++) {
            if (str.charAt(i2) == '\\') {
                return m10913k(str, this.f22216b, i2);
            }
        }
        this.f22216b = m35596H0 + 1;
        String substring = str.substring(i, m35596H0);
        AbstractC10379bz0.m10864p(substring, "substring(...)");
        return substring;
    }

    @Override // p000.AbstractC1989c1
    /* renamed from: f */
    public byte mo10908f() {
        String str;
        int i = this.f22216b;
        while (true) {
            str = this.f55908f;
            if (i == -1 || i >= str.length()) {
                break;
            }
            int i2 = i + 1;
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.f22216b = i2;
                return Cg2.m1344r(charAt);
            }
            i = i2;
        }
        this.f22216b = str.length();
        return (byte) 10;
    }

    @Override // p000.AbstractC1989c1
    /* renamed from: h */
    public void mo10910h(char c) {
        int i = this.f22216b;
        if (i == -1) {
            m10902G(c);
            throw null;
        }
        while (true) {
            String str = this.f55908f;
            if (i >= str.length()) {
                this.f22216b = -1;
                m10902G(c);
                throw null;
            }
            int i2 = i + 1;
            char charAt = str.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                this.f22216b = i2;
                if (charAt == c) {
                    return;
                }
                m10902G(c);
                throw null;
            }
            i = i2;
        }
    }

    @Override // p000.AbstractC1989c1
    /* renamed from: u */
    public final CharSequence mo10921u() {
        return this.f55908f;
    }

    @Override // p000.AbstractC1989c1
    /* renamed from: x */
    public final String mo10923x(String str) {
        AbstractC10379bz0.m10865q(str, "keyToMatch");
        int i = this.f22216b;
        try {
            if (mo10908f() == 6 && AbstractC10379bz0.m10859k(m10925z(), str)) {
                this.f22218d = null;
                if (mo10908f() == 5) {
                    return m10925z();
                }
            }
            return null;
        } finally {
            this.f22216b = i;
            this.f22218d = null;
        }
    }
}
