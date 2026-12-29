package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.C5176p;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.Map;

/* renamed from: com.ironsource.ec */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4976ec {
    /* renamed from: a */
    public final void m21601a(Map<String, String> map, boolean z) {
        if (z && TextUtils.isEmpty(C5176p.m22887g().m22931j()) && map != null && !map.isEmpty()) {
            for (String str : map.keySet()) {
                if (IronSourceUtils.m23035a(str)) {
                    String str2 = map.get(str);
                    if (!TextUtils.isEmpty(str2)) {
                        str = str2;
                    }
                    C5176p.m22887g().mo22418f(str);
                    return;
                }
            }
        }
    }
}
