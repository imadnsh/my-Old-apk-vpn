package p000;

/* renamed from: bk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10334bk0 {

    /* renamed from: a */
    public static final C10334bk0 f22017a;

    static {
        C10334bk0 c10334bk0 = new C10334bk0();
        if (!QF0.m5974f("  ") && !QF0.m5974f("") && !QF0.m5974f("")) {
            QF0.m5974f("");
        }
        f22017a = c10334bk0;
    }

    /* renamed from: a */
    public final void m10716a(StringBuilder sb, String str) {
        AbstractC8323vk.m35208s(Integer.MAX_VALUE, str, "bytesPerLine = ", ",", sb);
        sb.append('\n');
        sb.append(str);
        sb.append("bytesPerGroup = ");
        sb.append(Integer.MAX_VALUE);
        sb.append(",");
        sb.append('\n');
        sb.append(str);
        sb.append("groupSeparator = \"");
        sb.append("  ");
        sb.append("\",");
        sb.append('\n');
        sb.append(str);
        sb.append("byteSeparator = \"");
        sb.append("");
        sb.append("\",");
        sb.append('\n');
        AbstractC8323vk.m35210u(sb, str, "bytePrefix = \"", "", "\",");
        sb.append('\n');
        sb.append(str);
        sb.append("byteSuffix = \"");
        sb.append("");
        sb.append("\"");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("BytesHexFormat(\n");
        m10716a(sb, "    ");
        sb.append('\n');
        sb.append(")");
        return sb.toString();
    }
}
