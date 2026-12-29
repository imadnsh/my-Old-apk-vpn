package com.applovin.impl.mediation;

import com.applovin.mediation.MaxReward;
import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class MaxRewardImpl implements MaxReward {

    /* renamed from: a */
    private final String f24827a;

    /* renamed from: b */
    private final int f24828b;

    private MaxRewardImpl(int i, String str) {
        if (i < 0) {
            throw new IllegalArgumentException("Reward amount must be greater than or equal to 0");
        }
        this.f24827a = str;
        this.f24828b = i;
    }

    public static MaxReward create(int i, String str) {
        return new MaxRewardImpl(i, str);
    }

    public static MaxReward createDefault() {
        return create(0, "");
    }

    @Override // com.applovin.mediation.MaxReward
    public final int getAmount() {
        return this.f24828b;
    }

    @Override // com.applovin.mediation.MaxReward
    public final String getLabel() {
        return this.f24827a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MaxReward{amount=");
        sb.append(this.f24828b);
        sb.append(", label=");
        return AbstractC0804Lz.m4595l(this.f24827a, "}", sb);
    }
}
