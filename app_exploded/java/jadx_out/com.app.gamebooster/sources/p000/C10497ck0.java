package p000;

/* renamed from: ck0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10497ck0 {

    /* renamed from: b */
    public static final C10497ck0 f22752b = new C10497ck0();

    /* renamed from: a */
    public final boolean f22753a = true;

    public C10497ck0() {
        if (QF0.m5974f("")) {
            return;
        }
        QF0.m5974f("");
    }

    /* renamed from: a */
    public final void m11136a(StringBuilder sb, String str) {
        AbstractC8323vk.m35210u(sb, str, "prefix = \"", "", "\",");
        sb.append('\n');
        sb.append(str);
        sb.append("suffix = \"");
        sb.append("");
        sb.append("\",");
        sb.append('\n');
        sb.append(str);
        sb.append("removeLeadingZeros = ");
        sb.append(false);
        sb.append(',');
        sb.append('\n');
        sb.append(str);
        sb.append("minLength = ");
        sb.append(1);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("NumberHexFormat(\n");
        m11136a(sb, "    ");
        sb.append('\n');
        sb.append(")");
        return sb.toString();
    }
}
