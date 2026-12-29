package com.adapty.models;

import com.adapty.utils.ImmutableMap;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\u0012B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\b\u0010\u0011\u001a\u00020\u0003H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m32050d2 = {"Lcom/adapty/models/AdaptyInstallationDetails;", "", "id", "", "installedAt", "appLaunchCount", "", HandleInvocationsFromAdViewer.KEY_PAYLOAD, "Lcom/adapty/models/AdaptyInstallationDetails$Payload;", "(Ljava/lang/String;Ljava/lang/String;JLcom/adapty/models/AdaptyInstallationDetails$Payload;)V", "getAppLaunchCount", "()J", "getId", "()Ljava/lang/String;", "getInstalledAt", "getPayload", "()Lcom/adapty/models/AdaptyInstallationDetails$Payload;", "toString", "Payload", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AdaptyInstallationDetails {
    private final long appLaunchCount;
    private final String id;
    private final String installedAt;
    private final Payload payload;

    @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\u0003H\u0016R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m32050d2 = {"Lcom/adapty/models/AdaptyInstallationDetails$Payload;", "", "jsonString", "", "dataMap", "Lcom/adapty/utils/ImmutableMap;", "(Ljava/lang/String;Lcom/adapty/utils/ImmutableMap;)V", "getDataMap", "()Lcom/adapty/utils/ImmutableMap;", "getJsonString", "()Ljava/lang/String;", "toString", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Payload {
        private final ImmutableMap<String, Object> dataMap;
        private final String jsonString;

        public Payload(String str, ImmutableMap<String, Object> immutableMap) {
            AbstractC10379bz0.m10865q(str, "jsonString");
            AbstractC10379bz0.m10865q(immutableMap, "dataMap");
            this.jsonString = str;
            this.dataMap = immutableMap;
        }

        public final ImmutableMap<String, Object> getDataMap() {
            return this.dataMap;
        }

        public final String getJsonString() {
            return this.jsonString;
        }

        public String toString() {
            return "Payload(jsonString='" + this.jsonString + "', dataMap=" + this.dataMap + ")";
        }
    }

    public AdaptyInstallationDetails(String str, String str2, long j, Payload payload) {
        AbstractC10379bz0.m10865q(str, "id");
        AbstractC10379bz0.m10865q(str2, "installedAt");
        this.id = str;
        this.installedAt = str2;
        this.appLaunchCount = j;
        this.payload = payload;
    }

    public final long getAppLaunchCount() {
        return this.appLaunchCount;
    }

    public final String getId() {
        return this.id;
    }

    public final String getInstalledAt() {
        return this.installedAt;
    }

    public final Payload getPayload() {
        return this.payload;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.installedAt;
        long j = this.appLaunchCount;
        Payload payload = this.payload;
        StringBuilder m34593k = AbstractC13186t92.m34593k("AdaptyInstallationDetails(id='", str, "', installedAt='", str2, "', appLaunchCount=");
        m34593k.append(j);
        m34593k.append(", payload=");
        m34593k.append(payload);
        m34593k.append(")");
        return m34593k.toString();
    }
}
