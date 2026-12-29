package androidx.glance.appwidget.protobuf;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC12170my0;
import p000.C7985qs;
import p000.R81;

/* renamed from: androidx.glance.appwidget.protobuf.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1839f {

    /* renamed from: a */
    public static final char[] f21115a;

    static {
        char[] cArr = new char[80];
        f21115a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* renamed from: a */
    public static void m9961a(int i, StringBuilder sb) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(f21115a, 0, i2);
            i -= i2;
        }
    }

    /* renamed from: b */
    public static void m9962b(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m9962b(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m9962b(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m9961a(i, sb);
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
            C7985qs c7985qs = C7985qs.f55823c;
            sb.append(R81.m6247x(new C7985qs(((String) obj).getBytes(AbstractC12170my0.f52843a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof C7985qs) {
            sb.append(": \"");
            sb.append(R81.m6247x((C7985qs) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof AbstractC1838e) {
            sb.append(" {");
            m9963c((AbstractC1838e) obj, sb, i + 2);
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            m9961a(i, sb);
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
        m9962b(sb, i3, "key", entry.getKey());
        m9962b(sb, i3, "value", entry.getValue());
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        m9961a(i, sb);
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
    public static void m9963c(androidx.glance.appwidget.protobuf.AbstractC1838e r21, java.lang.StringBuilder r22, int r23) {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.glance.appwidget.protobuf.AbstractC1839f.m9963c(androidx.glance.appwidget.protobuf.e, java.lang.StringBuilder, int):void");
    }
}
