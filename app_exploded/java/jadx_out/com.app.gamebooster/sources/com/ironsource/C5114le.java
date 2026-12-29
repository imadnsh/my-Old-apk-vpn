package com.ironsource;

import com.ironsource.InterfaceC4972e8;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import java.util.LinkedHashMap;
import java.util.Map;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.le */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5114le implements InterfaceC4972e8, InterfaceC4972e8.a {

    /* renamed from: a */
    private final Map<String, LevelPlayReward> f35519a = new LinkedHashMap();

    /* renamed from: b */
    private final Map<String, LevelPlayReward> f35520b = new LinkedHashMap();

    @Override // com.ironsource.InterfaceC4972e8.a
    /* renamed from: a */
    public void mo21589a(String str, String str2, int i) {
        AbstractC10379bz0.m10865q(str, "placement");
        AbstractC10379bz0.m10865q(str2, IronSourceConstants.EVENTS_REWARD_NAME);
        this.f35519a.put(str, new LevelPlayReward(str2, i));
    }

    @Override // com.ironsource.InterfaceC4972e8.a
    /* renamed from: b */
    public void mo21590b(String str, String str2, int i) {
        AbstractC10379bz0.m10865q(str, "adUnitId");
        AbstractC10379bz0.m10865q(str2, IronSourceConstants.EVENTS_REWARD_NAME);
        this.f35520b.put(str, new LevelPlayReward(str2, i));
    }

    @Override // com.ironsource.InterfaceC4972e8
    /* renamed from: a */
    public LevelPlayReward mo21587a(String str, String str2) {
        AbstractC10379bz0.m10865q(str2, "adUnitId");
        LevelPlayReward mo21586a = mo21586a(str);
        if (mo21586a != null) {
            return mo21586a;
        }
        LevelPlayReward mo21588b = mo21588b(str2);
        return mo21588b == null ? m22303a() : mo21588b;
    }

    @Override // com.ironsource.InterfaceC4972e8
    /* renamed from: b */
    public LevelPlayReward mo21588b(String str) {
        AbstractC10379bz0.m10865q(str, "adUnitId");
        return this.f35520b.get(str);
    }

    @Override // com.ironsource.InterfaceC4972e8
    /* renamed from: a */
    public LevelPlayReward mo21586a(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return this.f35519a.get(str);
    }

    /* renamed from: a */
    private final LevelPlayReward m22303a() {
        return new LevelPlayReward("", 0);
    }
}
