package com.applovin.impl;

import android.text.TextUtils;
import com.unity3d.ads.core.domain.CommonGetHeaderBiddingToken;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: com.applovin.impl.i7 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC2610i7 {
    /* renamed from: a */
    public static boolean m12659a(String str, int i) {
        return str != null && i >= 0 && str.length() > i && str.charAt(i) == '1';
    }

    /* renamed from: b */
    public static boolean m12660b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (String str2 : str.split("\\.")) {
            if (!m12661c(str2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    private static boolean m12661c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.matches("^[a-zA-Z\\d_-]*$");
    }

    /* renamed from: a */
    public static boolean m12658a(String str) {
        if (str != null && str.length() >= 2) {
            String[] split = str.split("~", -1);
            if (split.length == 2 && "1".equals(split[0])) {
                return Pattern.matches("(\\d+(\\.\\d+)*)?", split[1]);
            }
            if (split.length == 3 && CommonGetHeaderBiddingToken.HB_TOKEN_VERSION.equals(split[0]) && Pattern.matches("(\\d+(\\.\\d+)*)?", split[1]) && split[2].length() >= 3 && split[2].startsWith("dv.") && Pattern.matches("(\\d+(\\.\\d+)*)?", split[2].substring(3))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static Boolean m12657a(int i, String str) {
        if (!m12658a(str)) {
            return null;
        }
        String[] split = str.split("~", -1);
        List asList = Arrays.asList(split[1].split("\\."));
        String valueOf = String.valueOf(i);
        boolean contains = asList.contains(valueOf);
        if (split[0].equals("1")) {
            return Boolean.valueOf(contains);
        }
        if (contains) {
            return Boolean.TRUE;
        }
        if (Arrays.asList(split[2].split("\\.")).contains(valueOf)) {
            return Boolean.FALSE;
        }
        return null;
    }
}
