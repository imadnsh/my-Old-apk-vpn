package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import java.util.HashMap;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;

/* renamed from: com.ironsource.pd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5239pd {

    /* renamed from: a */
    private final C3503M0 f37021a;

    public C5239pd(C3503M0 c3503m0) {
        AbstractC10379bz0.m10865q(c3503m0, "eventsWrapper");
        this.f37021a = c3503m0;
    }

    /* renamed from: a */
    public final void m23411a() {
        this.f37021a.m18985a(EnumC3449J0.OPERATIONAL_LOAD_AD, new HashMap());
    }

    /* renamed from: b */
    public final void m23416b() {
        this.f37021a.m18985a(EnumC3449J0.PAUSE_AD, null);
    }

    /* renamed from: c */
    public final void m23417c() {
        this.f37021a.m18985a(EnumC3449J0.RESUME_AD, null);
    }

    /* renamed from: a */
    public final void m23413a(long j) {
        HashMap hashMap = new HashMap();
        hashMap.put("duration", Long.valueOf(j));
        this.f37021a.m18985a(EnumC3449J0.OPERATIONAL_LOAD_SUCCESS, hashMap);
    }

    /* renamed from: a */
    public final void m23414a(long j, int i, String str) {
        AbstractC10379bz0.m10865q(str, "reason");
        HashMap hashMap = new HashMap();
        hashMap.put("errorCode", Integer.valueOf(i));
        hashMap.put("reason", str);
        hashMap.put("duration", Long.valueOf(j));
        this.f37021a.m18985a(EnumC3449J0.OPERATIONAL_LOAD_FAILED, hashMap);
    }

    /* renamed from: a */
    public final void m23412a(double d) {
        this.f37021a.m18985a(EnumC3449J0.OPERATIONAL_SET_CONFIGURATIONS, AbstractC11112gW0.m29787f0(new Pair(IronSourceConstants.EVENTS_EXT1, "flooring=" + d)));
    }

    /* renamed from: a */
    public static /* synthetic */ void m23410a(C5239pd c5239pd, LevelPlayReward levelPlayReward, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        c5239pd.m23415a(levelPlayReward, str, str2);
    }

    /* renamed from: a */
    public final void m23415a(LevelPlayReward levelPlayReward, String str, String str2) {
        AbstractC10379bz0.m10865q(levelPlayReward, C5336t.f37825j);
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_REWARD_NAME, levelPlayReward.getName());
        hashMap.put(IronSourceConstants.EVENTS_REWARD_AMOUNT, Integer.valueOf(levelPlayReward.getAmount()));
        if (str != null) {
            hashMap.put("placement", str);
        }
        if (str2 != null) {
            hashMap.put("reason", str2);
        }
        this.f37021a.m18985a(EnumC3449J0.OPERATIONAL_GET_REWARD, hashMap);
    }
}
