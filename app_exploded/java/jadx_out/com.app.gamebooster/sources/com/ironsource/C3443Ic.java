package com.ironsource;

import com.ironsource.mediationsdk.config.ConfigFile;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.ironsource.Ic */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3443Ic {

    /* renamed from: com.ironsource.Ic$a */
    public static final class a {

        /* renamed from: a */
        public static final a f28617a = new a();

        /* renamed from: b */
        public static final String f28618b = "SDKPluginType";

        /* renamed from: c */
        public static final String f28619c = "sessionid";

        private a() {
        }
    }

    /* renamed from: a */
    public final Map<String, String> m18647a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String pluginType = ConfigFile.getConfigFile().getPluginType();
        if (pluginType != null) {
            linkedHashMap.put(a.f28618b, pluginType);
        }
        String m23056d = IronSourceUtils.m23056d();
        if (m23056d != null) {
            linkedHashMap.put("sessionid", m23056d);
        }
        return linkedHashMap;
    }
}
