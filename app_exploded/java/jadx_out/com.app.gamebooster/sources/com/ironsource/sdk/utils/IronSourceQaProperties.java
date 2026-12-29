package com.ironsource.sdk.utils;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class IronSourceQaProperties {

    /* renamed from: a */
    private static IronSourceQaProperties f37776a;

    /* renamed from: b */
    private static Map<String, String> f37777b = new HashMap();

    private IronSourceQaProperties() {
    }

    public static IronSourceQaProperties getInstance() {
        if (f37776a == null) {
            f37776a = new IronSourceQaProperties();
        }
        return f37776a;
    }

    public static boolean isInitialized() {
        return f37776a != null;
    }

    public Map<String, String> getParameters() {
        return f37777b;
    }

    public void setQaParameter(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        f37777b.put(str, str2);
    }
}
