package com.ironsource;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import p000.AbstractC10379bz0;
import p000.C12890rN0;

/* renamed from: com.ironsource.qb */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5256qb implements ImpressionDataListener {

    /* renamed from: a */
    private final LevelPlayImpressionDataListener f37102a;

    public C5256qb(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        AbstractC10379bz0.m10865q(levelPlayImpressionDataListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f37102a = levelPlayImpressionDataListener;
    }

    /* renamed from: a */
    public final LevelPlayImpressionDataListener m23466a() {
        return this.f37102a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5256qb) {
            return AbstractC10379bz0.m10859k(this.f37102a, ((C5256qb) obj).f37102a);
        }
        return false;
    }

    public int hashCode() {
        return this.f37102a.hashCode();
    }

    @Override // com.ironsource.mediationsdk.impressionData.ImpressionDataListener
    public void onImpressionSuccess(C5216o9 c5216o9) {
        AbstractC10379bz0.m10865q(c5216o9, "impressionData");
        this.f37102a.onImpressionSuccess(new C12890rN0(c5216o9.m23232d()));
    }
}
