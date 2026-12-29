package com.ironsource.adqualitysdk.sdk.p016i;

import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᒧ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC4364 {

    /* renamed from: ﱡ */
    public static volatile boolean f32631;

    /* renamed from: ﺙ */
    public static final C4367 f32632;

    /* renamed from: ﻏ */
    public static final Pattern f32633;

    /* renamed from: ﻐ */
    public static final Pattern f32634;

    /* renamed from: ﻛ */
    public static final Pattern f32635;

    /* renamed from: ｋ */
    public static final Pattern f32636;

    /* renamed from: ﾇ */
    public static final Pattern f32637;

    /* renamed from: ﾒ */
    public static final Pattern f32638;

    static {
        StringFog.decrypt("oa5X5QY=\n", "7csvgHTSJ/s=\n");
        f32638 = Pattern.compile(StringFog.decrypt("bZS/8WrGyJ0XkIOHcaqfhh6V7vEpo7qaGQ==\n", "M8/e3BCH5cc=\n"));
        f32637 = Pattern.compile(StringFog.decrypt("MUXpAdmT3zQTPJ8cvuapNA==\n", "b2fBPuPPgxY=\n"));
        f32636 = Pattern.compile(StringFog.decrypt("b/teXd7Z5BFNhyhFuaySEQ==\n", "Mdx2YuSFuDY=\n"));
        f32635 = Pattern.compile(StringFog.decrypt("ADUCViEmU2JwNQJWISZT\n", "Xm4yexh7eD4=\n"));
        f32634 = Pattern.compile(StringFog.decrypt("cFJexlRMBg==\n", "Lglu620RLTw=\n"));
        f32633 = Pattern.compile(StringFog.decrypt("LQpdGLiEJdlXDmFuo+hywl4LDBj74VetLntgG6GpafAAeQMUnu0h\n", "c1E8NcLFCIM=\n"));
        f32632 = new C4367();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:75:0x0051. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x0054. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0114  */
    /* renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.ArrayList m20755(java.lang.String r11, java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.p016i.AbstractC4364.m20755(java.lang.String, java.lang.String, java.lang.String):java.util.ArrayList");
    }

    /* renamed from: ﾒ */
    public static String m20754(Pattern pattern, String str, int i) {
        Matcher matcher;
        if (f32631) {
            Map map = (Map) f32632.get();
            matcher = (Matcher) map.get(pattern);
            if (matcher == null) {
                matcher = pattern.matcher("");
                map.put(pattern, matcher);
            }
            matcher.reset(str);
        } else {
            matcher = pattern.matcher(str);
        }
        matcher.region(i, str.length());
        if (matcher.find()) {
            return str.substring(matcher.start(), matcher.end());
        }
        return null;
    }
}
