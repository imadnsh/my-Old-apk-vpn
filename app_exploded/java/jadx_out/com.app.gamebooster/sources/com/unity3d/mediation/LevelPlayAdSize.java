package com.unity3d.mediation;

import android.content.Context;
import com.ironsource.C5208o1;
import com.ironsource.C5356u0;
import com.ironsource.mediationsdk.C5166j;
import com.safedk.android.internal.C5651d;
import com.vungle.ads.internal.protos.Sdk;
import p000.AbstractC10379bz0;
import p000.AbstractC6490eM;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class LevelPlayAdSize {
    public static final LevelPlayAdSize BANNER;
    public static final LevelPlayAdSize LARGE;
    public static final LevelPlayAdSize LEADERBOARD;
    public static final LevelPlayAdSize MEDIUM_RECTANGLE;

    /* renamed from: a */
    public final int f41396a;

    /* renamed from: b */
    public final int f41397b;

    /* renamed from: c */
    public final String f41398c;

    /* renamed from: d */
    public final boolean f41399d;

    /* renamed from: e */
    public final LevelPlayAdSize f41400e;

    static {
        int i = Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE;
        BANNER = new LevelPlayAdSize(i, 50, "BANNER");
        MEDIUM_RECTANGLE = new LevelPlayAdSize(C5651d.f40912a, 250, "MEDIUM_RECTANGLE");
        int i2 = 90;
        LEADERBOARD = new LevelPlayAdSize(728, i2, C5166j.f36415d);
        LARGE = new LevelPlayAdSize(i, i2, C5166j.f36413b);
    }

    public LevelPlayAdSize(int i, int i2, String str, boolean z, LevelPlayAdSize levelPlayAdSize) {
        this.f41396a = i;
        this.f41397b = i2;
        this.f41398c = str;
        this.f41399d = z;
        this.f41400e = levelPlayAdSize;
    }

    public static final LevelPlayAdSize createAdaptiveAdSize(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        return new C5208o1(new C5356u0()).m23196a(context, (Integer) null);
    }

    public static final LevelPlayAdSize createCustomSize(int i, int i2) {
        return AbstractC6490eM.m29094w(i, i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!LevelPlayAdSize.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type com.unity3d.mediation.LevelPlayAdSize");
        LevelPlayAdSize levelPlayAdSize = (LevelPlayAdSize) obj;
        return this.f41396a == levelPlayAdSize.f41396a && this.f41397b == levelPlayAdSize.f41397b && AbstractC10379bz0.m10859k(this.f41398c, levelPlayAdSize.f41398c);
    }

    public final int getHeight() {
        return this.f41397b;
    }

    public final int getWidth() {
        return this.f41396a;
    }

    public final int hashCode() {
        int i = ((this.f41396a * 31) + this.f41397b) * 31;
        String str = this.f41398c;
        return i + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return this.f41398c + " " + this.f41396a + "x" + this.f41397b;
    }

    public /* synthetic */ LevelPlayAdSize(int i, int i2, String str) {
        this(i, i2, str, false, null);
    }
}
