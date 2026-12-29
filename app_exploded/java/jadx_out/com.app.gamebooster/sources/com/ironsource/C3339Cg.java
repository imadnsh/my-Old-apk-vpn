package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.ironsource.Cg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C3339Cg {

    /* renamed from: a */
    private final C3503M0 f28227a;

    public C3339Cg(C3503M0 c3503m0) {
        this.f28227a = c3503m0;
    }

    /* renamed from: a */
    public void m17949a(String str) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("reason", str);
        }
        this.f28227a.m18985a(EnumC3449J0.COLLECT_TOKENS_FAILED, hashMap);
    }

    /* renamed from: b */
    public void m17953b(long j) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Long.valueOf(j));
        this.f28227a.m18985a(EnumC3449J0.COLLECT_TOKENS_COMPLETED, hashMap);
    }

    /* renamed from: b */
    public void m17954b(Map<String, Object> map) {
        HashMap hashMap = new HashMap();
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        this.f28227a.m18985a(EnumC3449J0.INSTANCE_COLLECT_TOKEN, hashMap);
    }

    /* renamed from: a */
    public void m17947a() {
        m17950a(new HashMap());
    }

    /* renamed from: a */
    public void m17948a(long j) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_EXT1, "timeout=" + j);
        m17950a(hashMap);
    }

    /* renamed from: b */
    public void m17955b(Map<String, Object> map, long j) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Long.valueOf(j));
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        this.f28227a.m18985a(EnumC3449J0.INSTANCE_COLLECT_TOKEN_TIMED_OUT, hashMap);
    }

    /* renamed from: a */
    public void m17950a(Map<String, Object> map) {
        this.f28227a.m18985a(EnumC3449J0.COLLECT_TOKEN, map);
    }

    /* renamed from: a */
    public void m17951a(Map<String, Object> map, long j) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Long.valueOf(j));
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        this.f28227a.m18985a(EnumC3449J0.INSTANCE_COLLECT_TOKEN_SUCCESS, hashMap);
    }

    /* renamed from: a */
    public void m17952a(Map<String, Object> map, long j, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Long.valueOf(j));
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("reason", str);
        }
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        this.f28227a.m18985a(EnumC3449J0.INSTANCE_COLLECT_TOKEN_FAILED, hashMap);
    }
}
