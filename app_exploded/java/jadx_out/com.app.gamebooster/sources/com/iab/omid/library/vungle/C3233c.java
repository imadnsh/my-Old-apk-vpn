package com.iab.omid.library.vungle;

import com.iab.omid.library.vungle.utils.C3267g;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;
import p000.MA2;

/* renamed from: com.iab.omid.library.vungle.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
class C3233c {

    /* renamed from: a */
    private static final Pattern f27803a = Pattern.compile("<(head)( [^>]*)?>", 2);

    /* renamed from: b */
    private static final Pattern f27804b = Pattern.compile("<(head)( [^>]*)?/>", 2);

    /* renamed from: c */
    private static final Pattern f27805c = Pattern.compile("<(body)( [^>]*?)?>", 2);

    /* renamed from: d */
    private static final Pattern f27806d = Pattern.compile("<(body)( [^>]*?)?/>", 2);

    /* renamed from: e */
    private static final Pattern f27807e = Pattern.compile("<(html)( [^>]*?)?>", 2);

    /* renamed from: f */
    private static final Pattern f27808f = Pattern.compile("<(html)( [^>]*?)?/>", 2);

    /* renamed from: g */
    private static final Pattern f27809g = Pattern.compile("<!DOCTYPE [^>]*>", 2);

    /* renamed from: a */
    public static String m17204a(String str, String str2) {
        C3267g.m17405a(str, "HTML is null or empty");
        int[][] m17207a = m17207a(str);
        StringBuilder sb = new StringBuilder(MA2.m4656e(str.length(), 16, str2));
        if (!m17209b(str, sb, f27804b, str2, m17207a) && !m17206a(str, sb, f27803a, str2, m17207a) && !m17209b(str, sb, f27806d, str2, m17207a) && !m17206a(str, sb, f27805c, str2, m17207a) && !m17209b(str, sb, f27808f, str2, m17207a) && !m17206a(str, sb, f27807e, str2, m17207a) && !m17206a(str, sb, f27809g, str2, m17207a)) {
            return AbstractC3234d.m17210a(str2, str);
        }
        return sb.toString();
    }

    /* renamed from: b */
    public static String m17208b(String str, String str2) {
        return m17204a(str2, AbstractC8323vk.m35203n("<script type=\"text/javascript\">", str, "</script>"));
    }

    /* renamed from: a */
    private static boolean m17205a(int i, int[][] iArr) {
        if (iArr != null) {
            for (int[] iArr2 : iArr) {
                if (i >= iArr2[0] && i <= iArr2[1]) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m17206a(String str, StringBuilder sb, Pattern pattern, String str2, int[][] iArr) {
        Matcher matcher = pattern.matcher(str);
        int i = 0;
        while (matcher.find(i)) {
            int start = matcher.start();
            int end = matcher.end();
            if (!m17205a(start, iArr)) {
                sb.append(str.substring(0, matcher.end()));
                sb.append(str2);
                sb.append(str.substring(matcher.end()));
                return true;
            }
            i = end;
        }
        return false;
    }

    /* renamed from: a */
    private static int[][] m17207a(String str) {
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i = 0;
        while (i < length) {
            int indexOf = str.indexOf("<!--", i);
            if (indexOf >= 0) {
                int indexOf2 = str.indexOf("-->", indexOf);
                if (indexOf2 >= 0) {
                    arrayList.add(new int[]{indexOf, indexOf2});
                    i = indexOf2 + 3;
                } else {
                    arrayList.add(new int[]{indexOf, length});
                }
            }
            i = length;
        }
        return (int[][]) arrayList.toArray((int[][]) Array.newInstance((Class<?>) Integer.TYPE, 0, 2));
    }

    /* renamed from: b */
    private static boolean m17209b(String str, StringBuilder sb, Pattern pattern, String str2, int[][] iArr) {
        Matcher matcher = pattern.matcher(str);
        int i = 0;
        while (matcher.find(i)) {
            int start = matcher.start();
            int end = matcher.end();
            if (!m17205a(start, iArr)) {
                sb.append(str.substring(0, matcher.end() - 2));
                AbstractC0804Lz.m4606w(">", str2, sb, "</");
                sb.append(matcher.group(1));
                sb.append(">");
                sb.append(str.substring(matcher.end()));
                return true;
            }
            i = end;
        }
        return false;
    }
}
