package com.applovin.impl;

import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.l2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2635l2 implements InterfaceC2625k2 {

    /* renamed from: a */
    private final C2782l f24686a;

    /* renamed from: b */
    private final C2803p f24687b;

    public C2635l2(C2782l c2782l) {
        this.f24686a = c2782l;
        this.f24687b = c2782l.m14635Q();
    }

    @Override // com.applovin.impl.InterfaceC2625k2
    /* renamed from: a */
    public InputStream mo12618a(String str, String str2, Map map) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setConnectTimeout(((Integer) this.f24686a.m14652a(C2548c5.f23641b3)).intValue());
        httpURLConnection.setReadTimeout(((Integer) this.f24686a.m14652a(C2548c5.f23650c3)).intValue());
        httpURLConnection.setDefaultUseCaches(true);
        httpURLConnection.setUseCaches(true);
        httpURLConnection.setAllowUserInteraction(false);
        httpURLConnection.setInstanceFollowRedirects(true);
        if (StringUtils.isValidString(str2)) {
            httpURLConnection.setRequestProperty("Range", "bytes=" + str2);
        }
        int httpUrlConnectionGetResponseCode = AppLovinNetworkBridge.httpUrlConnectionGetResponseCode(httpURLConnection);
        this.f24686a.m14617E().m14051a("loadResource", str, httpUrlConnectionGetResponseCode, httpURLConnection.getResponseMessage());
        if (AbstractC2747s0.m14034a(httpUrlConnectionGetResponseCode)) {
            return null;
        }
        if (C2803p.m15039a()) {
            AbstractC13186t92.m34600r("Opened stream to resource ", str, this.f24687b, "HttpUrlConnectionLoader");
        }
        InputStream urlConnectionGetInputStream = AppLovinNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
        HashMap<String, String> hashMap = CollectionUtils.hashMap("url", str);
        hashMap.putAll(map);
        CollectionUtils.putStringIfValid("source", "HttpUrlConnectionLoader", hashMap);
        this.f24686a.m14683g().m12568d(C2595h2.f24272T, hashMap);
        return urlConnectionGetInputStream;
    }
}
