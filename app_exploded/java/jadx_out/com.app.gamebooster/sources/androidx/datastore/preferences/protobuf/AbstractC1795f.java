package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC12662py0;
import p000.C8129ss;
import p000.IK1;

/* renamed from: androidx.datastore.preferences.protobuf.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC1795f {

    /* renamed from: a */
    public static final char[] f20903a;

    static {
        char[] cArr = new char[80];
        f20903a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* renamed from: a */
    public static void m9693a(int i, StringBuilder sb) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(f20903a, 0, i2);
            i -= i2;
        }
    }

    /* renamed from: b */
    public static void m9694b(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m9694b(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m9694b(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m9693a(i, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i2 = 1; i2 < str.length(); i2++) {
                char charAt = str.charAt(i2);
                if (Character.isUpperCase(charAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(charAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            C8129ss c8129ss = C8129ss.f57280c;
            sb.append(IK1.m3476a0(new C8129ss(((String) obj).getBytes(AbstractC12662py0.f55237a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof C8129ss) {
            sb.append(": \"");
            sb.append(IK1.m3476a0((C8129ss) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC1794e) {
            sb.append(" {");
            m9695c((AbstractC1794e) obj, sb, i + 2);
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            m9693a(i, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i3 = i + 2;
        m9694b(sb, i3, "key", entry.getKey());
        m9694b(sb, i3, "value", entry.getValue());
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        m9693a(i, sb);
        sb.append("}");
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x019a, code lost:
    
        if (((java.lang.Integer) r7).intValue() == 0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x019c, code lost:
    
        r13 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01af, code lost:
    
        if (java.lang.Float.floatToRawIntBits(((java.lang.Float) r7).floatValue()) == 0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01c5, code lost:
    
        if (java.lang.Double.doubleToRawLongBits(((java.lang.Double) r7).doubleValue()) == 0) goto L75;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m9695c(androidx.datastore.preferences.protobuf.AbstractC1794e r21, java.lang.StringBuilder r22, int r23) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.AbstractC1795f.m9695c(androidx.datastore.preferences.protobuf.e, java.lang.StringBuilder, int):void");
    }
}
