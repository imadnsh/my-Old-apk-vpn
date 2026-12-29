package p000;

/* renamed from: dk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10661dk0 {

    /* renamed from: d */
    public static final C10661dk0 f43571d;

    /* renamed from: a */
    public final boolean f43572a;

    /* renamed from: b */
    public final C10334bk0 f43573b;

    /* renamed from: c */
    public final C10497ck0 f43574c;

    static {
        C10334bk0 c10334bk0 = C10334bk0.f22017a;
        C10497ck0 c10497ck0 = C10497ck0.f22752b;
        f43571d = new C10661dk0(false, c10334bk0, c10497ck0);
        new C10661dk0(true, c10334bk0, c10497ck0);
    }

    public C10661dk0(boolean z, C10334bk0 c10334bk0, C10497ck0 c10497ck0) {
        AbstractC10379bz0.m10865q(c10334bk0, "bytes");
        AbstractC10379bz0.m10865q(c10497ck0, "number");
        this.f43572a = z;
        this.f43573b = c10334bk0;
        this.f43574c = c10497ck0;
    }

    public final String toString() {
        StringBuilder m35205p = AbstractC8323vk.m35205p("HexFormat(\n    upperCase = ");
        m35205p.append(this.f43572a);
        m35205p.append(",\n    bytes = BytesHexFormat(\n");
        this.f43573b.m10716a(m35205p, "        ");
        m35205p.append('\n');
        m35205p.append("    ),");
        m35205p.append('\n');
        m35205p.append("    number = NumberHexFormat(");
        m35205p.append('\n');
        this.f43574c.m11136a(m35205p, "        ");
        m35205p.append('\n');
        m35205p.append("    )");
        m35205p.append('\n');
        m35205p.append(")");
        return m35205p.toString();
    }
}
