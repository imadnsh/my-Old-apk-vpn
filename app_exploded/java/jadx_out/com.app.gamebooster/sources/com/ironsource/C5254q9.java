package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.brandsafety.C5626m;
import java.util.HashMap;

/* renamed from: com.ironsource.q9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C5254q9 {

    /* renamed from: a */
    private final C3503M0 f37101a;

    public C5254q9(C3503M0 c3503m0) {
        this.f37101a = c3503m0;
    }

    /* renamed from: a */
    public void m23465a(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_EXT1, str + C5626m.f40461ad + str2);
        this.f37101a.m18985a(EnumC3449J0.INIT_STARTED, hashMap);
    }

    /* renamed from: a */
    public void m23464a(long j) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Long.valueOf(j));
        this.f37101a.m18985a(EnumC3449J0.INIT_ENDED, hashMap);
    }

    /* renamed from: a */
    public void m23462a() {
        this.f37101a.m18985a(EnumC3449J0.INIT_SUCCESS, null);
    }

    /* renamed from: a */
    public void m23463a(int i, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("errorCode", Integer.valueOf(i));
        hashMap.put("reason", str);
        this.f37101a.m18985a(EnumC3449J0.INIT_FAILED, hashMap);
    }
}
