package com.google.android.gms.common.util;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.HashMap;
import p000.AbstractC0804Lz;

@KeepForSdk
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class MapUtils {
    @KeepForSdk
    public static void writeStringMapToJson(StringBuilder sb, HashMap<String, String> hashMap) {
        sb.append("{");
        boolean z = true;
        for (String str : hashMap.keySet()) {
            if (!z) {
                sb.append(",");
            }
            String str2 = hashMap.get(str);
            AbstractC0804Lz.m4606w("\"", str, sb, "\":");
            if (str2 == null) {
                sb.append("null");
            } else {
                AbstractC0804Lz.m4606w("\"", str2, sb, "\"");
            }
            z = false;
        }
        sb.append("}");
    }
}
