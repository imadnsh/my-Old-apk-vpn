package com.safedk.android.utils;

import android.os.SystemClock;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

/* renamed from: com.safedk.android.utils.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5665g {

    /* renamed from: a */
    private static final String f41154a = "RegexFactory";

    /* renamed from: b */
    private static final Map<String, Pattern> f41155b = new HashMap();

    /* renamed from: a */
    public static Pattern m26874a(String str, int i) {
        Pattern pattern = f41155b.get(str);
        if (pattern == null) {
            try {
                synchronized (f41155b) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    pattern = i == 0 ? Pattern.compile(str) : Pattern.compile(str, i);
                    f41155b.put(str, pattern);
                    Logger.m26788d(f41154a, "pattern initialization completed in ", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime), "ms, regex: ", str);
                }
            } catch (Throwable th) {
                Logger.m26788d(f41154a, "pattern initialization failed", th);
            }
        }
        return pattern;
    }

    /* renamed from: a */
    public static Pattern m26873a(String str) {
        return m26874a(str, 0);
    }
}
