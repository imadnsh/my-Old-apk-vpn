package com.unity3d.mediation.rewarded;

import p000.AbstractC10379bz0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class LevelPlayReward {

    /* renamed from: a */
    private final String f41402a;

    /* renamed from: b */
    private final int f41403b;

    public LevelPlayReward(String str, int i) {
        AbstractC10379bz0.m10865q(str, "name");
        this.f41402a = str;
        this.f41403b = i;
    }

    public static /* synthetic */ LevelPlayReward copy$default(LevelPlayReward levelPlayReward, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = levelPlayReward.f41402a;
        }
        if ((i2 & 2) != 0) {
            i = levelPlayReward.f41403b;
        }
        return levelPlayReward.copy(str, i);
    }

    public final String component1() {
        return this.f41402a;
    }

    public final int component2() {
        return this.f41403b;
    }

    public final LevelPlayReward copy(String str, int i) {
        AbstractC10379bz0.m10865q(str, "name");
        return new LevelPlayReward(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LevelPlayReward)) {
            return false;
        }
        LevelPlayReward levelPlayReward = (LevelPlayReward) obj;
        return AbstractC10379bz0.m10859k(this.f41402a, levelPlayReward.f41402a) && this.f41403b == levelPlayReward.f41403b;
    }

    public final int getAmount() {
        return this.f41403b;
    }

    public final String getName() {
        return this.f41402a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f41403b) + (this.f41402a.hashCode() * 31);
    }

    public String toString() {
        return "LevelPlayReward(name=" + this.f41402a + ", amount=" + this.f41403b + ")";
    }
}
