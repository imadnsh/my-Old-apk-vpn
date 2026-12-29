package p000;

/* renamed from: UL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1350UL implements Pp2 {

    /* renamed from: a */
    public final int f15339a;

    /* renamed from: b */
    public final int f15340b;

    /* renamed from: c */
    public int f15341c;

    /* renamed from: d */
    public final Object f15342d;

    /* renamed from: e */
    public Object f15343e;

    public C1350UL(int i, int i2) {
        this(Integer.MIN_VALUE, i, i2);
    }

    @Override // p000.Pp2
    /* renamed from: a */
    public Md2 mo5711a(C8380wd c8380wd) {
        String str = c8380wd.f59823b;
        int length = str.length();
        int i = this.f15341c;
        int i2 = 0;
        if (length > i) {
            C8754Bx0 m29598w0 = C10987fk0.m29598w0(0, i);
            AbstractC10379bz0.m10865q(str, "<this>");
            AbstractC10379bz0.m10865q(m29598w0, "range");
            str = str.substring(m29598w0.f62137a, m29598w0.f62138b + 1);
            AbstractC10379bz0.m10864p(str, "substring(...)");
        }
        String str2 = "";
        int i3 = 0;
        while (i2 < str.length()) {
            int i4 = i3 + 1;
            str2 = str2 + str.charAt(i2);
            if (i4 == this.f15339a || i3 + 2 == this.f15340b) {
                StringBuilder m35205p = AbstractC8323vk.m35205p(str2);
                m35205p.append(((C0827MK) this.f15342d).f9286b);
                str2 = m35205p.toString();
            }
            i2++;
            i3 = i4;
        }
        return new Md2(new C8380wd(6, str2, null), (C13132sr2) this.f15343e);
    }

    /* renamed from: b */
    public void m7301b() {
        int i = this.f15341c;
        this.f15341c = i == Integer.MIN_VALUE ? this.f15339a : i + this.f15340b;
        this.f15343e = ((String) this.f15342d) + this.f15341c;
    }

    /* renamed from: c */
    public void m7302c() {
        if (this.f15341c == Integer.MIN_VALUE) {
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }
    }

    public C1350UL(int i, int i2, int i3) {
        this.f15342d = i != Integer.MIN_VALUE ? AbstractC8323vk.m35198i(i, "/") : "";
        this.f15339a = i2;
        this.f15340b = i3;
        this.f15341c = Integer.MIN_VALUE;
        this.f15343e = "";
    }

    public C1350UL(C0827MK c0827mk) {
        this.f15342d = c0827mk;
        String str = c0827mk.f9285a;
        char c = c0827mk.f9286b;
        this.f15339a = AbstractC13814x12.m35596H0(str, c, 0, 6);
        this.f15340b = AbstractC13814x12.m35601M0(str, c, 0, 6);
        this.f15341c = c0827mk.f9287c.length();
        this.f15343e = new C13132sr2(this, 12);
    }
}
