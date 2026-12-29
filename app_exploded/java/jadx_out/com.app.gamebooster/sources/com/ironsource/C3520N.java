package com.ironsource;

import android.app.Activity;
import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import p000.AbstractC13186t92;

/* renamed from: com.ironsource.N */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C3520N {

    /* renamed from: a */
    private final C3503M0 f28993a;

    public C3520N(C3503M0 c3503m0) {
        this.f28993a = c3503m0;
    }

    /* renamed from: a */
    public void m19064a(Activity activity, String str) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("placement", str);
        }
        if (activity != null) {
            hashMap.put(IronSourceConstants.EVENTS_EXT1, IronSourceConstants.EVENTS_INIT_CONTEXT_FLOW);
        }
        this.f28993a.m18985a(EnumC3449J0.SHOW_AD, hashMap);
    }

    /* renamed from: b */
    public void m19072b(String str) {
        m19067a(str, (String) null);
    }

    /* renamed from: c */
    public void m19074c(String str) {
        this.f28993a.m18985a(EnumC3449J0.AD_DISMISS_SCREEN, AbstractC13186t92.m34594l("placement", str));
    }

    /* renamed from: d */
    public void m19075d(String str) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("placement", str);
        }
        this.f28993a.m18985a(EnumC3449J0.AD_ENDED, hashMap);
    }

    /* renamed from: e */
    public void m19076e(String str) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("placement", str);
        }
        this.f28993a.m18985a(EnumC3449J0.AD_INFO_CHANGED, hashMap);
    }

    /* renamed from: f */
    public void m19077f(String str) {
        this.f28993a.m18985a(EnumC3449J0.AD_LEFT_APPLICATION, AbstractC13186t92.m34594l("placement", str));
    }

    /* renamed from: g */
    public void m19078g(String str) {
        m19070a(str, false);
    }

    /* renamed from: h */
    public void m19079h(String str) {
        this.f28993a.m18985a(EnumC3449J0.AD_PRESENT_SCREEN, AbstractC13186t92.m34594l("placement", str));
    }

    /* renamed from: i */
    public void m19080i(String str) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("placement", str);
        }
        this.f28993a.m18985a(EnumC3449J0.AD_STARTED, hashMap);
    }

    /* renamed from: j */
    public void m19081j(String str) {
        this.f28993a.m18985a(EnumC3449J0.AD_VIEW_BOUND, AbstractC13186t92.m34594l("placement", str));
    }

    /* renamed from: k */
    public void m19082k(String str) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("placement", str);
        }
        this.f28993a.m18985a(EnumC3449J0.AD_VISIBLE, hashMap);
    }

    /* renamed from: b */
    public void m19073b(String str, String str2) {
        HashMap m34594l = AbstractC13186t92.m34594l("placement", str);
        if (!TextUtils.isEmpty(str2)) {
            m34594l.put("reason", str2);
        }
        this.f28993a.m18985a(EnumC3449J0.PLACEMENT_CAPPED, m34594l);
    }

    /* renamed from: a */
    public void m19071a(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("status", z ? "true" : "false");
        this.f28993a.m18985a(EnumC3449J0.SHOW_AD_CHANCE, hashMap);
    }

    /* renamed from: a */
    public void m19066a(String str, int i, String str2, EnumC5000fe enumC5000fe) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("placement", str);
        }
        hashMap.put("errorCode", Integer.valueOf(i));
        hashMap.put("reason", str2);
        String m19062a = m19062a(enumC5000fe);
        if (m19062a != null) {
            hashMap.put(IronSourceConstants.EVENTS_EXT1, m19062a);
        }
        this.f28993a.m18985a(EnumC3449J0.SHOW_AD_FAILED, hashMap);
    }

    /* renamed from: a */
    public void m19070a(String str, boolean z) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("placement", str);
        }
        if (z) {
            hashMap.put(IronSourceConstants.EVENTS_EXT1, IronSourceConstants.EVENTS_EXT1_RECOVERED);
        }
        this.f28993a.m18985a(EnumC3449J0.AD_OPENED, hashMap);
    }

    /* renamed from: a */
    public void m19065a(String str) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("placement", str);
        }
        this.f28993a.m18985a(EnumC3449J0.AD_CLICKED, hashMap);
    }

    /* renamed from: a */
    public void m19067a(String str, String str2) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("placement", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put(IronSourceConstants.EVENTS_EXT1, str2);
        }
        this.f28993a.m18985a(EnumC3449J0.AD_CLOSED, hashMap);
    }

    /* renamed from: a */
    public void m19068a(String str, String str2, int i, long j, String str3, long j2, Map<String, Object> map, String str4) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("placement", str);
        }
        hashMap.put(IronSourceConstants.EVENTS_REWARD_NAME, str2);
        hashMap.put(IronSourceConstants.EVENTS_REWARD_AMOUNT, Integer.valueOf(i));
        hashMap.put(IronSourceConstants.EVENTS_TRANS_ID, str3);
        if (j2 != 0) {
            hashMap.put("duration", Long.valueOf(j2));
        }
        if (map != null) {
            hashMap.putAll(map);
        }
        if (!TextUtils.isEmpty(str4)) {
            hashMap.put(IronSourceConstants.EVENTS_DYNAMIC_USER_ID, str4);
        }
        this.f28993a.m18986a(EnumC3449J0.AD_REWARDED, hashMap, j);
    }

    /* renamed from: a */
    public void m19069a(String str, String str2, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("isMultipleAdUnits", 1);
        hashMap.put("placement", str);
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put("reason", str2);
        }
        hashMap.put(IronSourceConstants.EVENTS_EXT1, z ? "true" : "false");
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
        this.f28993a.m18985a(EnumC3449J0.CHECK_PLACEMENT_CAPPED, hashMap);
    }

    /* renamed from: a */
    public void m19063a() {
        this.f28993a.m18985a(EnumC3449J0.SESSION_CAPPED, null);
    }

    /* renamed from: a */
    private static String m19062a(EnumC5000fe enumC5000fe) {
        if (enumC5000fe != EnumC5000fe.f35068c && enumC5000fe != EnumC5000fe.f35069d) {
            return null;
        }
        return "recover show failed: " + enumC5000fe.m21747c();
    }
}
