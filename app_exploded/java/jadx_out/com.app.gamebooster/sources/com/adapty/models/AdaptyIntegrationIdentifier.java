package com.adapty.models;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;

@Metadata(m32049d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0002\u0011\u0012B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/models/AdaptyIntegrationIdentifier;", "", "key", "Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;", "value", "", "(Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;Ljava/lang/String;)V", "getKey", "()Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;", "getValue", "()Ljava/lang/String;", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "Companion", "Key", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdaptyIntegrationIdentifier {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Key key;
    private final String value;

    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0016"}, m32050d2 = {"Lcom/adapty/models/AdaptyIntegrationIdentifier$Companion;", "", "()V", "adjustDeviceId", "Lcom/adapty/models/AdaptyIntegrationIdentifier;", "value", "", "airbridgeDeviceId", "amplitudeDeviceId", "amplitudeUserId", "appmetricaDeviceId", "appmetricaProfileId", "appsflyerId", "branchId", "facebookAnonymousId", "firebaseAppInstanceId", "mixpanelUserId", "oneSignalPlayerId", "oneSignalSubscriptionId", "posthogDistinctUserId", "pushwooshHWID", "tenjinAnalyticsInstallationId", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AdaptyIntegrationIdentifier adjustDeviceId(String value) {
            AbstractC10379bz0.m10865q(value, "value");
            return new AdaptyIntegrationIdentifier(Key.ADJUST_DEVICE_ID, value);
        }

        public final AdaptyIntegrationIdentifier airbridgeDeviceId(String value) {
            AbstractC10379bz0.m10865q(value, "value");
            return new AdaptyIntegrationIdentifier(Key.AIRBRIDGE_DEVICE_ID, value);
        }

        public final AdaptyIntegrationIdentifier amplitudeDeviceId(String value) {
            AbstractC10379bz0.m10865q(value, "value");
            return new AdaptyIntegrationIdentifier(Key.AMPLITUDE_DEVICE_ID, value);
        }

        public final AdaptyIntegrationIdentifier amplitudeUserId(String value) {
            AbstractC10379bz0.m10865q(value, "value");
            return new AdaptyIntegrationIdentifier(Key.AMPLITUDE_USER_ID, value);
        }

        public final AdaptyIntegrationIdentifier appmetricaDeviceId(String value) {
            AbstractC10379bz0.m10865q(value, "value");
            return new AdaptyIntegrationIdentifier(Key.APPMETRICA_DEVICE_ID, value);
        }

        public final AdaptyIntegrationIdentifier appmetricaProfileId(String value) {
            AbstractC10379bz0.m10865q(value, "value");
            return new AdaptyIntegrationIdentifier(Key.APPMETRICA_PROFILE_ID, value);
        }

        public final AdaptyIntegrationIdentifier appsflyerId(String value) {
            AbstractC10379bz0.m10865q(value, "value");
            return new AdaptyIntegrationIdentifier(Key.APPSFLYER_ID, value);
        }

        public final AdaptyIntegrationIdentifier branchId(String value) {
            AbstractC10379bz0.m10865q(value, "value");
            return new AdaptyIntegrationIdentifier(Key.BRANCH_ID, value);
        }

        public final AdaptyIntegrationIdentifier facebookAnonymousId(String value) {
            AbstractC10379bz0.m10865q(value, "value");
            return new AdaptyIntegrationIdentifier(Key.FACEBOOK_ANONYMOUS_ID, value);
        }

        public final AdaptyIntegrationIdentifier firebaseAppInstanceId(String value) {
            AbstractC10379bz0.m10865q(value, "value");
            return new AdaptyIntegrationIdentifier(Key.FIREBASE_APP_INSTANCE_ID, value);
        }

        public final AdaptyIntegrationIdentifier mixpanelUserId(String value) {
            AbstractC10379bz0.m10865q(value, "value");
            return new AdaptyIntegrationIdentifier(Key.MIXPANEL_USER_ID, value);
        }

        public final AdaptyIntegrationIdentifier oneSignalPlayerId(String value) {
            AbstractC10379bz0.m10865q(value, "value");
            return new AdaptyIntegrationIdentifier(Key.ONE_SIGNAL_PLAYER_ID, value);
        }

        public final AdaptyIntegrationIdentifier oneSignalSubscriptionId(String value) {
            AbstractC10379bz0.m10865q(value, "value");
            return new AdaptyIntegrationIdentifier(Key.ONE_SIGNAL_SUBSCRIPTION_ID, value);
        }

        public final AdaptyIntegrationIdentifier posthogDistinctUserId(String value) {
            AbstractC10379bz0.m10865q(value, "value");
            return new AdaptyIntegrationIdentifier(Key.POSTHOG_DISTINCT_USER_ID, value);
        }

        public final AdaptyIntegrationIdentifier pushwooshHWID(String value) {
            AbstractC10379bz0.m10865q(value, "value");
            return new AdaptyIntegrationIdentifier(Key.PUSHWOOSH_HWID, value);
        }

        public final AdaptyIntegrationIdentifier tenjinAnalyticsInstallationId(String value) {
            AbstractC10379bz0.m10865q(value, "value");
            return new AdaptyIntegrationIdentifier(Key.TENJIN_ANALYTICS_INSTALLATION_ID, value);
        }

        private Companion() {
        }
    }

    @Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \r2\u00020\u0001:\u0001\rB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/models/AdaptyIntegrationIdentifier$Key;", "", "value", "", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Key {
        private final String value;
        public static final Key ADJUST_DEVICE_ID = new Key("adjust_device_id");
        public static final Key AIRBRIDGE_DEVICE_ID = new Key("airbridge_device_id");
        public static final Key AMPLITUDE_USER_ID = new Key("amplitude_user_id");
        public static final Key AMPLITUDE_DEVICE_ID = new Key("amplitude_device_id");
        public static final Key APPMETRICA_DEVICE_ID = new Key("appmetrica_device_id");
        public static final Key APPMETRICA_PROFILE_ID = new Key("appmetrica_profile_id");
        public static final Key APPSFLYER_ID = new Key("appsflyer_id");
        public static final Key BRANCH_ID = new Key("branch_id");
        public static final Key FACEBOOK_ANONYMOUS_ID = new Key("facebook_anonymous_id");
        public static final Key FIREBASE_APP_INSTANCE_ID = new Key("firebase_app_instance_id");
        public static final Key MIXPANEL_USER_ID = new Key("mixpanel_user_id");
        public static final Key ONE_SIGNAL_SUBSCRIPTION_ID = new Key("one_signal_subscription_id");
        public static final Key ONE_SIGNAL_PLAYER_ID = new Key("one_signal_player_id");
        public static final Key POSTHOG_DISTINCT_USER_ID = new Key("posthog_distinct_user_id");
        public static final Key PUSHWOOSH_HWID = new Key("pushwoosh_hwid");
        public static final Key TENJIN_ANALYTICS_INSTALLATION_ID = new Key("tenjin_analytics_installation_id");

        public Key(String str) {
            AbstractC10379bz0.m10865q(str, "value");
            this.value = AbstractC13814x12.m35628n1(str).toString();
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Key.class.equals(other != null ? other.getClass() : null)) {
                return false;
            }
            AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.models.AdaptyIntegrationIdentifier.Key");
            return AbstractC10379bz0.m10859k(this.value, ((Key) other).value);
        }

        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        public String toString() {
            return this.value;
        }
    }

    public AdaptyIntegrationIdentifier(Key key, String str) {
        AbstractC10379bz0.m10865q(key, "key");
        AbstractC10379bz0.m10865q(str, "value");
        this.key = key;
        this.value = AbstractC13814x12.m35628n1(str).toString();
    }

    public static final AdaptyIntegrationIdentifier adjustDeviceId(String str) {
        return INSTANCE.adjustDeviceId(str);
    }

    public static final AdaptyIntegrationIdentifier airbridgeDeviceId(String str) {
        return INSTANCE.airbridgeDeviceId(str);
    }

    public static final AdaptyIntegrationIdentifier amplitudeDeviceId(String str) {
        return INSTANCE.amplitudeDeviceId(str);
    }

    public static final AdaptyIntegrationIdentifier amplitudeUserId(String str) {
        return INSTANCE.amplitudeUserId(str);
    }

    public static final AdaptyIntegrationIdentifier appmetricaDeviceId(String str) {
        return INSTANCE.appmetricaDeviceId(str);
    }

    public static final AdaptyIntegrationIdentifier appmetricaProfileId(String str) {
        return INSTANCE.appmetricaProfileId(str);
    }

    public static final AdaptyIntegrationIdentifier appsflyerId(String str) {
        return INSTANCE.appsflyerId(str);
    }

    public static final AdaptyIntegrationIdentifier branchId(String str) {
        return INSTANCE.branchId(str);
    }

    public static final AdaptyIntegrationIdentifier facebookAnonymousId(String str) {
        return INSTANCE.facebookAnonymousId(str);
    }

    public static final AdaptyIntegrationIdentifier firebaseAppInstanceId(String str) {
        return INSTANCE.firebaseAppInstanceId(str);
    }

    public static final AdaptyIntegrationIdentifier mixpanelUserId(String str) {
        return INSTANCE.mixpanelUserId(str);
    }

    public static final AdaptyIntegrationIdentifier oneSignalPlayerId(String str) {
        return INSTANCE.oneSignalPlayerId(str);
    }

    public static final AdaptyIntegrationIdentifier oneSignalSubscriptionId(String str) {
        return INSTANCE.oneSignalSubscriptionId(str);
    }

    public static final AdaptyIntegrationIdentifier posthogDistinctUserId(String str) {
        return INSTANCE.posthogDistinctUserId(str);
    }

    public static final AdaptyIntegrationIdentifier pushwooshHWID(String str) {
        return INSTANCE.pushwooshHWID(str);
    }

    public static final AdaptyIntegrationIdentifier tenjinAnalyticsInstallationId(String str) {
        return INSTANCE.tenjinAnalyticsInstallationId(str);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!AdaptyIntegrationIdentifier.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.models.AdaptyIntegrationIdentifier");
        AdaptyIntegrationIdentifier adaptyIntegrationIdentifier = (AdaptyIntegrationIdentifier) other;
        return AbstractC10379bz0.m10859k(this.key, adaptyIntegrationIdentifier.key) && AbstractC10379bz0.m10859k(this.value, adaptyIntegrationIdentifier.value);
    }

    public final Key getKey() {
        return this.key;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode() + (this.key.hashCode() * 31);
    }

    public String toString() {
        return "AdaptyIntegrationIdentifier(key=" + this.key + ", value=" + this.value + ")";
    }
}
