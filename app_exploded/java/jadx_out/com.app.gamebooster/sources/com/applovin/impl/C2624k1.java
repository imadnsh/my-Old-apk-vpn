package com.applovin.impl;

import android.net.Uri;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Arrays;

/* renamed from: com.applovin.impl.k1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2624k1 {

    /* renamed from: a */
    private final C2782l f24606a;

    public C2624k1(C2782l c2782l) {
        this.f24606a = c2782l;
    }

    /* renamed from: a */
    public void m12776a(Uri uri) {
        C2803p.m15045g("DeepLinkManager", "Processing incoming URL: " + uri);
        if (CollectionUtils.atLeastOneValueMatch(uri.getQueryParameterNames(), Arrays.asList("aleid", "alart"))) {
            String queryParameter = uri.getQueryParameter("alart");
            if (StringUtils.isValidString(queryParameter)) {
                this.f24606a.m14718y0().m14129b(queryParameter);
            }
            String queryParameter2 = uri.getQueryParameter("aleid");
            if (StringUtils.isValidString(queryParameter2)) {
                this.f24606a.m14718y0().m14131c(queryParameter2);
            }
        }
    }
}
