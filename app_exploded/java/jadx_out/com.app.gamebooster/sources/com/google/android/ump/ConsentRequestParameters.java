package com.google.android.ump;

import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import io.sentry.android.core.AbstractC6925S;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class ConsentRequestParameters {

    /* renamed from: a */
    public final boolean f27305a;

    /* renamed from: b */
    public final String f27306b;

    /* renamed from: c */
    public final ConsentDebugSettings f27307c;

    /* renamed from: d */
    public final String f27308d;

    public static final class Builder {

        /* renamed from: a */
        public boolean f27309a;

        /* renamed from: b */
        public String f27310b;

        /* renamed from: c */
        public ConsentDebugSettings f27311c;

        /* renamed from: d */
        public String f27312d;

        @RecentlyNonNull
        public ConsentRequestParameters build() {
            return new ConsentRequestParameters(this);
        }

        @RecentlyNonNull
        @KeepForSdk
        public Builder setAdMobAppId(String str) {
            this.f27310b = str;
            return this;
        }

        @RecentlyNonNull
        public Builder setConsentDebugSettings(ConsentDebugSettings consentDebugSettings) {
            this.f27311c = consentDebugSettings;
            return this;
        }

        @RecentlyNonNull
        public Builder setConsentSyncId(@RecentlyNonNull String str) {
            if (str == null) {
                str = null;
            } else if (!str.matches("^[0-9a-zA-Z+.=\\/_,$\\-{}]{22,150}$")) {
                AbstractC6925S.m30751h("UserMessagingPlatform", "The UMP SDK requires a valid consent sync ID matching the following regex: ^[0-9a-zA-Z+.=\\/_,$\\-{}]{22,150}$. See the setConsentSyncId() API documentation for more details.");
                return this;
            }
            this.f27312d = str;
            return this;
        }

        @RecentlyNonNull
        public Builder setTagForUnderAgeOfConsent(boolean z) {
            this.f27309a = z;
            return this;
        }
    }

    public /* synthetic */ ConsentRequestParameters(Builder builder) {
        this.f27305a = builder.f27309a;
        this.f27306b = builder.f27310b;
        this.f27307c = builder.f27311c;
        this.f27308d = builder.f27312d;
    }

    @RecentlyNullable
    public ConsentDebugSettings getConsentDebugSettings() {
        return this.f27307c;
    }

    @RecentlyNullable
    public String getConsentSyncId() {
        return this.f27308d;
    }

    public boolean isTagForUnderAgeOfConsent() {
        return this.f27305a;
    }

    @RecentlyNullable
    public final String zza() {
        return this.f27306b;
    }
}
