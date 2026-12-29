package com.ironsource;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;

/* renamed from: com.ironsource.Pb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3568Pb {

    /* renamed from: a */
    private final C3503M0 f29591a;

    public C3568Pb(C3503M0 c3503m0) {
        this.f29591a = c3503m0;
    }

    /* renamed from: a */
    public void m19349a(boolean z) {
        m19351a(z, false);
    }

    /* renamed from: b */
    public void m19353b(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("errorCode", Integer.valueOf(i));
        this.f29591a.m18985a(EnumC3449J0.SKIP_RELOAD_AD, hashMap);
    }

    /* renamed from: c */
    public void m19355c() {
        this.f29591a.m18985a(EnumC3449J0.PRELOAD_ADUNIT_LOAD_SUCCESS, new HashMap());
    }

    /* renamed from: d */
    public void m19356d() {
        this.f29591a.m18985a(EnumC3449J0.RELOAD_AD, new HashMap());
    }

    /* renamed from: a */
    public void m19351a(boolean z, boolean z2) {
        HashMap hashMap = new HashMap();
        if (z) {
            hashMap.put(IronSourceConstants.EVENTS_PUBLISHER_LOAD, Boolean.TRUE);
        }
        if (z2) {
            hashMap.put(IronSourceConstants.EVENTS_EXT1, "preload");
        }
        this.f29591a.m18985a(EnumC3449J0.LOAD_AD, hashMap);
    }

    /* renamed from: b */
    public void m19354b(long j, int i, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Long.valueOf(j));
        hashMap.put("errorCode", Integer.valueOf(i));
        if (z) {
            hashMap.put(IronSourceConstants.EVENTS_EXT1, "preload");
        }
        this.f29591a.m18985a(EnumC3449J0.LOAD_AD_NO_FILL, hashMap);
    }

    /* renamed from: a */
    public void m19338a(int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("sessionDepth", Integer.valueOf(i));
        this.f29591a.m18985a(EnumC3449J0.DESTROY_AD, hashMap);
    }

    /* renamed from: a */
    public void m19346a(long j, boolean z) {
        m19347a(j, z, false);
    }

    /* renamed from: b */
    public void m19352b() {
        this.f29591a.m18985a(EnumC3449J0.PRELOAD_ADUNIT_INITIATED, new HashMap());
    }

    /* renamed from: a */
    public void m19347a(long j, boolean z, boolean z2) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Long.valueOf(j));
        if (z) {
            hashMap.put(IronSourceConstants.EVENTS_PUBLISHER_LOAD, Boolean.TRUE);
        }
        if (z2) {
            hashMap.put(IronSourceConstants.EVENTS_EXT1, "preload");
        }
        this.f29591a.m18985a(EnumC3449J0.LOAD_AD_SUCCESS, hashMap);
    }

    /* renamed from: a */
    public void m19339a(long j) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Long.valueOf(j));
        this.f29591a.m18985a(EnumC3449J0.RELOAD_AD_SUCCESS, hashMap);
    }

    /* renamed from: a */
    public void m19344a(long j, int i, boolean z) {
        m19345a(j, i, z, false);
    }

    /* renamed from: a */
    public void m19345a(long j, int i, boolean z, boolean z2) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Long.valueOf(j));
        hashMap.put("errorCode", Integer.valueOf(i));
        if (z) {
            hashMap.put(IronSourceConstants.EVENTS_PUBLISHER_LOAD, Boolean.TRUE);
        }
        if (z2) {
            hashMap.put(IronSourceConstants.EVENTS_EXT1, "preload");
        }
        this.f29591a.m18985a(EnumC3449J0.LOAD_AD_FAILED, hashMap);
    }

    /* renamed from: a */
    public void m19342a(long j, int i, String str, boolean z) {
        m19343a(j, i, str, z, false);
    }

    /* renamed from: a */
    public void m19343a(long j, int i, String str, boolean z, boolean z2) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Long.valueOf(j));
        hashMap.put("errorCode", Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("reason", str);
        }
        if (z) {
            hashMap.put(IronSourceConstants.EVENTS_PUBLISHER_LOAD, Boolean.TRUE);
        }
        if (z2) {
            hashMap.put(IronSourceConstants.EVENTS_EXT1, "preload");
        }
        this.f29591a.m18985a(EnumC3449J0.LOAD_AD_FAILED_WITH_REASON, hashMap);
    }

    /* renamed from: a */
    public void m19341a(long j, int i, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Long.valueOf(j));
        hashMap.put("errorCode", Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("reason", str);
        }
        this.f29591a.m18985a(EnumC3449J0.RELOAD_AD_FAILED_WITH_REASON, hashMap);
    }

    /* renamed from: a */
    public void m19350a(boolean z, long j, boolean z2) {
        EnumC3449J0 enumC3449J0;
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Long.valueOf(j));
        if (z2) {
            hashMap.put("errorCode", Integer.valueOf(IronSourceError.ERROR_RV_EXPIRED_ADS));
            hashMap.put("reason", "loaded ads are expired");
        }
        C3503M0 c3503m0 = this.f29591a;
        if (z) {
            enumC3449J0 = EnumC3449J0.AD_AVAILABILITY_CHANGED_TRUE;
        } else {
            enumC3449J0 = EnumC3449J0.AD_AVAILABILITY_CHANGED_FALSE;
        }
        c3503m0.m18985a(enumC3449J0, hashMap);
    }

    /* renamed from: a */
    public void m19340a(long j, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Long.valueOf(j));
        hashMap.put("errorCode", Integer.valueOf(i));
        this.f29591a.m18985a(EnumC3449J0.RELOAD_AD_NO_FILL, hashMap);
    }

    /* renamed from: a */
    public void m19348a(Boolean bool, String str) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("reason", str);
        }
        this.f29591a.m18985a(bool.booleanValue() ? EnumC3449J0.AD_READY_TRUE : EnumC3449J0.AD_READY_FALSE, hashMap);
    }

    /* renamed from: a */
    public void m19337a() {
        this.f29591a.m18985a(EnumC3449J0.PRELOAD_ADUNIT_FAILED, new HashMap());
    }
}
