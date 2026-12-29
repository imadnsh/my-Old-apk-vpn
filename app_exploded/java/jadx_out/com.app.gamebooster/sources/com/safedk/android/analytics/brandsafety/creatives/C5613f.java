package com.safedk.android.analytics.brandsafety.creatives;

import android.text.TextUtils;
import com.safedk.android.utils.Logger;
import java.util.Arrays;

/* renamed from: com.safedk.android.analytics.brandsafety.creatives.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5613f extends C5616i {

    /* renamed from: b */
    private static final String f40085b = "PrefetchVastAdTagUri";

    /* renamed from: c */
    private static final String f40086c = "\\[[\\s\\S].*?\\]";

    /* renamed from: d */
    private final String[] f40087d;

    public C5613f(String str) {
        super(str);
        this.f40087d = m26220a(str);
        Logger.m26788d(f40085b, "Prefetch URI, unique parts: ", Arrays.toString(this.f40087d));
    }

    /* renamed from: a */
    private String[] m26220a(String str) {
        if (str != null) {
            return str.split(f40086c);
        }
        return new String[0];
    }

    /* renamed from: b */
    private boolean m26221b(String str) {
        String str2 = str;
        for (String str3 : this.f40087d) {
            if (TextUtils.isEmpty(str2)) {
                return false;
            }
            int indexOf = str2.indexOf(str3);
            if (indexOf < 0) {
                return m26219a(str3, str2);
            }
            str2 = str2.substring(indexOf + str3.length());
        }
        return true;
    }

    /* renamed from: a */
    private static boolean m26219a(String str, String str2) {
        int indexOf = str2.indexOf(38);
        if (indexOf > 0) {
            str2 = str2.substring(indexOf);
        }
        if (!str.contains(str2)) {
            return false;
        }
        Logger.m26788d(f40085b, "Prefetch URI, VastAdTagUri in the prefetch has a tail that is not included in the loaded URL");
        return true;
    }

    @Override // com.safedk.android.analytics.brandsafety.creatives.C5616i
    public boolean equals(Object obj) {
        return m26221b(obj.toString());
    }
}
