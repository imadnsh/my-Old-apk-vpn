package com.ironsource.adqualitysdk.sdk;

import android.text.TextUtils;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.ironsource.adqualitysdk.sdk.p016i.AbstractC4050;
import com.ironsource.adqualitysdk.sdk.p016i.AbstractC4334;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

@Deprecated
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class ISAdQualitySegment {

    /* renamed from: ﱡ */
    public final HashMap f30502;

    /* renamed from: ﺙ */
    public final double f30503;

    /* renamed from: ﻏ */
    public final long f30504;

    /* renamed from: ﻐ */
    public final AtomicBoolean f30505;

    /* renamed from: ﻛ */
    public final int f30506;

    /* renamed from: ｋ */
    public final String f30507;

    /* renamed from: ﾇ */
    public final int f30508;

    /* renamed from: ﾒ */
    public final String f30509;

    @Deprecated
    public static class Builder {

        /* renamed from: ｋ */
        public String f30515;

        /* renamed from: ﾒ */
        public String f30517;

        /* renamed from: ﾇ */
        public int f30516 = -1;

        /* renamed from: ﻛ */
        public int f30514 = -1;

        /* renamed from: ﻐ */
        public AtomicBoolean f30513 = null;

        /* renamed from: ﻏ */
        public long f30512 = 0;

        /* renamed from: ﺙ */
        public double f30511 = -1.0d;

        /* renamed from: ﱡ */
        public final HashMap f30510 = new HashMap();

        @Deprecated
        public Builder() {
        }

        @Deprecated
        public ISAdQualitySegment build() {
            return new ISAdQualitySegment(this.f30517, this.f30516, this.f30515, this.f30514, this.f30513, this.f30511, this.f30512, new HashMap(this.f30510));
        }

        @Deprecated
        public Builder setAge(int i) {
            if (i == 0) {
                return this;
            }
            if (i >= 1 && i <= 199) {
                this.f30516 = i;
                return this;
            }
            AbstractC4050.m20620("ISAdQualitySegment Builder", "setAge( " + i + " ) age must be between 1-199");
            return this;
        }

        @Deprecated
        public Builder setCustomData(String str, String str2) {
            if (TextUtils.isEmpty(str2)) {
                return this;
            }
            try {
                if (this.f30510.size() >= 5) {
                    AbstractC4050.m20620("ISAdQualitySegment Builder", "setCustomData( " + str + " , " + str2 + " ) limited to 5 custom values. Ignoring custom value.");
                    return this;
                }
                boolean z = false;
                if (TextUtils.isEmpty(str) ? false : str.matches(StringFog.decrypt("jmnaHPfgfTjgH4Jsp4U=\n", "0DK7MY2hUGI=\n"))) {
                    if (!TextUtils.isEmpty(str2)) {
                        z = str2.matches(StringFog.decrypt("jmnaHPfgfTjgH4Jsp4U=\n", "0DK7MY2hUGI=\n"));
                    }
                    if (z && AbstractC4334.m20742(str, 32) && AbstractC4334.m20742(str2, 32)) {
                        this.f30510.put("sgct_" + str, str2);
                        return this;
                    }
                }
                AbstractC4050.m20620("ISAdQualitySegment Builder", "setCustomData( " + str + " , " + str2 + " ) key and value must be alphanumeric and 1-32 in length");
                return this;
            } catch (Exception e) {
                e.printStackTrace();
                return this;
            }
        }

        @Deprecated
        public Builder setGender(String str) {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            Locale locale = Locale.ENGLISH;
            if (str.toLowerCase(locale).equals(IronSourceConstants.C5182a.f36623b) || str.toLowerCase(locale).equals(IronSourceConstants.C5182a.f36624c)) {
                this.f30515 = str.toLowerCase(locale);
                return this;
            }
            AbstractC4050.m20620("ISAdQualitySegment Builder", "setGender( " + str + " ) is invalid");
            return this;
        }

        @Deprecated
        public Builder setInAppPurchasesTotal(double d) {
            if (d >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && d < 999999.99d) {
                this.f30511 = Math.floor(d * 100.0d) / 100.0d;
                return this;
            }
            AbstractC4050.m20620("ISAdQualitySegment Builder", "setIAPTotal( " + d + " ) iapt must be between 0-999999.99");
            return this;
        }

        @Deprecated
        public Builder setIsPaying(boolean z) {
            if (this.f30513 == null) {
                this.f30513 = new AtomicBoolean();
            }
            this.f30513.set(z);
            return this;
        }

        @Deprecated
        public Builder setLevel(int i) {
            if (i == 0) {
                return this;
            }
            if (i > 0 && i < 999999) {
                this.f30514 = i;
                return this;
            }
            AbstractC4050.m20620("ISAdQualitySegment Builder", "setLevel( " + i + " ) level must be between 1-999999");
            return this;
        }

        @Deprecated
        public Builder setSegmentName(String str) {
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            if ((TextUtils.isEmpty(str) ? false : str.matches(StringFog.decrypt("jmnaHPfgfTjgH4Jsp4U=\n", "0DK7MY2hUGI=\n"))) && AbstractC4334.m20742(str, 32)) {
                this.f30517 = str;
                return this;
            }
            AbstractC4050.m20620("ISAdQualitySegment Builder", "setSegmentName( " + str + " ) segment name must be alphanumeric and 1-32 in length");
            return this;
        }

        @Deprecated
        public Builder setUserCreationDate(long j) {
            if (j == 0) {
                return this;
            }
            if (j > 0) {
                this.f30512 = j;
                return this;
            }
            AbstractC4050.m20620("ISAdQualitySegment Builder", "setUserCreationDate( " + j + " ) is an invalid timestamp");
            return this;
        }
    }

    public ISAdQualitySegment(String str, int i, String str2, int i2, AtomicBoolean atomicBoolean, double d, long j, HashMap hashMap) {
        this.f30509 = str;
        this.f30508 = i;
        this.f30507 = str2;
        this.f30506 = i2;
        this.f30505 = atomicBoolean;
        this.f30503 = d;
        this.f30504 = j;
        this.f30502 = hashMap;
    }

    @Deprecated
    public int getAge() {
        return this.f30508;
    }

    @Deprecated
    public Map<String, String> getCustomData() {
        return this.f30502;
    }

    @Deprecated
    public String getGender() {
        return this.f30507;
    }

    @Deprecated
    public double getInAppPurchasesTotal() {
        return this.f30503;
    }

    @Deprecated
    public AtomicBoolean getIsPaying() {
        return this.f30505;
    }

    @Deprecated
    public int getLevel() {
        return this.f30506;
    }

    @Deprecated
    public String getName() {
        return this.f30509;
    }

    @Deprecated
    public long getUserCreationDate() {
        return this.f30504;
    }
}
