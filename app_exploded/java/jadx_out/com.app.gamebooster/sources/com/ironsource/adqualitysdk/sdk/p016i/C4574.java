package com.ironsource.adqualitysdk.sdk.p016i;

import android.text.TextUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* renamed from: com.ironsource.adqualitysdk.sdk.i.ᵧ */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C4574 {

    /* renamed from: ﻛ */
    public boolean f33458;

    /* renamed from: ｋ */
    public boolean f33459;

    /* renamed from: ﾇ */
    public boolean f33460;

    /* renamed from: ﾒ */
    public final Object f33461;

    public C4574(Object obj) {
        this.f33461 = obj;
    }

    public final String toString() {
        if (this.f33461 instanceof String) {
            StringBuilder sb = new StringBuilder();
            sb.append(StringFog.decrypt("Ow==\n", "GeGvP1A69n8=\n"));
            sb.append(this.f33461);
            return AbstractC4697.m20998("NQ==\n", "F3NONGUEM0Q=\n", sb);
        }
        return this.f33461 + "";
    }

    /* renamed from: ﾇ */
    public final Number m20884() {
        Object obj = this.f33461;
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof Double) {
            return (Double) obj;
        }
        return null;
    }

    /* renamed from: ﾒ */
    public final boolean m20885() {
        Object obj = this.f33461;
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue() != 0;
        }
        if (obj instanceof Long) {
            return ((Long) obj).longValue() != 0;
        }
        if (obj instanceof Double) {
            return ((Double) obj).doubleValue() != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        if (obj instanceof String) {
            return !TextUtils.isEmpty((String) obj);
        }
        return true;
    }
}
