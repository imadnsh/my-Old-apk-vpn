package com.safedk.android.analytics.brandsafety.creatives;

import com.safedk.android.utils.C5665g;
import com.safedk.android.utils.C5669k;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.safedk.android.analytics.brandsafety.creatives.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5612e {

    /* renamed from: a */
    public static final String f40069a = "(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)";

    /* renamed from: b */
    public static final String f40070b = "(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)";

    /* renamed from: c */
    public static final String f40071c = "(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)(?:\\\\*/)";

    /* renamed from: d */
    public static final String f40072d = "(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)";

    /* renamed from: e */
    public static final String f40073e = "(?:\\\\+x22|%22|\\\\*\"|&amp;quot;|\\\\*&quot;|\\\\*u0026|quot;|\\\\+x27|%27|\\\\*'|'|&amp;#39;|\\\\*&#39;)?";

    /* renamed from: f */
    public static final String f40074f = "(?:\\\\+x3D|%3d|=)";

    /* renamed from: g */
    public static final String f40075g = "(?:\\\\+x2B|%2b|\\+)";

    /* renamed from: h */
    public static final String f40076h = "[\\s\\S]*?";

    /* renamed from: i */
    public static final String f40077i = "(?:%26|\\\\+x26|&)";

    /* renamed from: j */
    public static final String f40078j = "(?:%24|\\\\+x24|$)";

    /* renamed from: k */
    public static final String f40079k = "(?:%21|\\\\+x21|!)";

    /* renamed from: l */
    public static final String f40080l = "(?:%5B|\\\\+x5B|\\[|\\\\n)";

    /* renamed from: m */
    public static final String f40081m = "(?:%5D|\\\\+x5D|\\])";

    /* renamed from: n */
    public static final String f40082n = "\\)";

    /* renamed from: o */
    protected static final String f40083o = "(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)<TAG_NAME>[\\s\\S]*?(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)([\\s\\S]*?)(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)(?:\\\\*/)<TAG_NAME>(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)";

    /* renamed from: p */
    private static final String f40084p = "ParserBase";

    /* renamed from: a */
    public static String m26206a(String str) {
        return f40083o.replace("<TAG_NAME>", str);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0028  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m26207a(java.lang.String r4, boolean r5) {
        /*
            r0 = 1
            r1 = 0
            if (r5 == 0) goto L19
            java.lang.String r5 = com.safedk.android.utils.C5669k.m26926g(r4)     // Catch: java.lang.Throwable -> La
            goto L1a
        La:
            r5 = move-exception
            java.lang.String r5 = "ParserBase"
            r2 = 2
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r3 = "CDATA info decode failed: "
            r2[r1] = r3
            r2[r0] = r4
            com.safedk.android.utils.Logger.m26788d(r5, r2)
        L19:
            r5 = r4
        L1a:
            java.util.regex.Pattern r2 = m26210a()
            java.util.List r5 = m26209a(r2, r5, r0, r1)
            int r0 = r5.size()
            if (r0 <= 0) goto L2e
            java.lang.Object r4 = r5.get(r1)
            java.lang.String r4 = (java.lang.String) r4
        L2e:
            java.lang.String r4 = r4.trim()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safedk.android.analytics.brandsafety.creatives.C5612e.m26207a(java.lang.String, boolean):java.lang.String");
    }

    /* renamed from: a */
    public static List<String> m26209a(Pattern pattern, String str, int i, boolean z) {
        String group;
        ArrayList arrayList = new ArrayList();
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            if (i >= 0) {
                group = matcher.group(i);
            } else {
                group = matcher.group();
            }
            if (group != null) {
                if (z) {
                    arrayList.add(C5669k.m26926g(group.trim()));
                } else {
                    arrayList.add(group.trim());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static List<String> m26208a(Pattern pattern, String str, int i, int i2, boolean z) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            String group = matcher.group(i);
            String group2 = matcher.group(i2);
            if (group != null) {
                if (z) {
                    arrayList.add(C5669k.m26926g(group.trim()));
                } else {
                    arrayList.add(group.trim());
                }
            }
            if (group2 != null) {
                if (z) {
                    arrayList.add(C5669k.m26926g(group2.trim()));
                } else {
                    arrayList.add(group2.trim());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static Pattern m26210a() {
        return C5665g.m26873a("(?:%3C|\\\\+x3c|<|&lt;|&amp;lt;)(?:%21|\\\\+x21|!)(?:%5B|\\\\+x5B|\\[|\\\\n)CDATA(?:%5B|\\\\+x5B|\\[|\\\\n)([\\s\\S]*)(?:%5D|\\\\+x5D|\\])(?:%5D|\\\\+x5D|\\])(?:%3E|\\\\+x3e|>|&gt;|&amp;gt;|\\*&quot;|&apos)");
    }

    /* renamed from: b */
    public static Pattern m26211b() {
        return C5665g.m26873a("(?s)(<html>.+?</html>)|(%3Chtml%3E.+?%3C/html%3E)");
    }

    /* renamed from: c */
    public static Pattern m26212c() {
        return C5665g.m26874a("(<body>.*?</body>)", 32);
    }

    /* renamed from: d */
    public static Pattern m26213d() {
        return C5665g.m26873a("(<body.+?</body>)");
    }

    /* renamed from: e */
    public static Pattern m26214e() {
        return C5665g.m26873a("<img[^>]*src=[\\\"']([^\\\"^']*)(.*)\\/>|image:url((.*))");
    }

    /* renamed from: f */
    public static Pattern m26215f() {
        return C5665g.m26874a("href=\"(.*?)\"", 2);
    }

    /* renamed from: g */
    public static Pattern m26216g() {
        return C5665g.m26873a("<video .*src=\"(\\S*?)\".*</video>");
    }

    /* renamed from: h */
    public static Pattern m26217h() {
        return C5665g.m26873a("!--(.*?)--");
    }

    /* renamed from: i */
    public static Pattern m26218i() {
        return C5665g.m26873a("[0-9]{2,3}\\.[0-9]{2,3}\\.[0-9]{2,3}\\.[0-9]{2,3}");
    }
}
