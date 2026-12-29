package com.adapty.models;

import com.adapty.internal.data.models.OnboardingBuilder;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

@Metadata(m32049d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001BI\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\u0013\u0010 \u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u0003H\u0016R\u0011\u0010\u0010\u001a\u00020\u00118G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012R\u0014\u0010\t\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\f\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0014\u0010\r\u001a\u00020\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0014\u0010\n\u001a\u00020\u000bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006%"}, m32050d2 = {"Lcom/adapty/models/AdaptyOnboarding;", "", "name", "", "variationId", "remoteConfig", "Lcom/adapty/models/AdaptyRemoteConfig;", "placement", "Lcom/adapty/models/AdaptyPlacement;", "id", "viewConfig", "Lcom/adapty/internal/data/models/OnboardingBuilder;", "requestedLocale", "snapshotAt", "", "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyRemoteConfig;Lcom/adapty/models/AdaptyPlacement;Ljava/lang/String;Lcom/adapty/internal/data/models/OnboardingBuilder;Ljava/lang/String;J)V", "hasViewConfiguration", "", "()Z", "getId$adapty_release", "()Ljava/lang/String;", "getName", "getPlacement", "()Lcom/adapty/models/AdaptyPlacement;", "getRemoteConfig", "()Lcom/adapty/models/AdaptyRemoteConfig;", "getRequestedLocale$adapty_release", "getSnapshotAt$adapty_release", "()J", "getVariationId", "getViewConfig$adapty_release", "()Lcom/adapty/internal/data/models/OnboardingBuilder;", "equals", C5266r2.f37146d, "hashCode", "", "toString", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AdaptyOnboarding {
    private final String id;
    private final String name;
    private final AdaptyPlacement placement;
    private final AdaptyRemoteConfig remoteConfig;
    private final String requestedLocale;
    private final long snapshotAt;
    private final String variationId;
    private final OnboardingBuilder viewConfig;

    public AdaptyOnboarding(String str, String str2, AdaptyRemoteConfig adaptyRemoteConfig, AdaptyPlacement adaptyPlacement, String str3, OnboardingBuilder onboardingBuilder, String str4, long j) {
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(str2, "variationId");
        AbstractC10379bz0.m10865q(adaptyPlacement, "placement");
        AbstractC10379bz0.m10865q(str3, "id");
        AbstractC10379bz0.m10865q(onboardingBuilder, "viewConfig");
        AbstractC10379bz0.m10865q(str4, "requestedLocale");
        this.name = str;
        this.variationId = str2;
        this.remoteConfig = adaptyRemoteConfig;
        this.placement = adaptyPlacement;
        this.id = str3;
        this.viewConfig = onboardingBuilder;
        this.requestedLocale = str4;
        this.snapshotAt = j;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!AdaptyOnboarding.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.models.AdaptyOnboarding");
        AdaptyOnboarding adaptyOnboarding = (AdaptyOnboarding) other;
        return AbstractC10379bz0.m10859k(this.name, adaptyOnboarding.name) && AbstractC10379bz0.m10859k(this.variationId, adaptyOnboarding.variationId) && AbstractC10379bz0.m10859k(this.remoteConfig, adaptyOnboarding.remoteConfig) && AbstractC10379bz0.m10859k(this.placement, adaptyOnboarding.placement);
    }

    /* renamed from: getId$adapty_release, reason: from getter */
    public final /* synthetic */ String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final AdaptyPlacement getPlacement() {
        return this.placement;
    }

    public final AdaptyRemoteConfig getRemoteConfig() {
        return this.remoteConfig;
    }

    /* renamed from: getRequestedLocale$adapty_release, reason: from getter */
    public final /* synthetic */ String getRequestedLocale() {
        return this.requestedLocale;
    }

    /* renamed from: getSnapshotAt$adapty_release, reason: from getter */
    public final /* synthetic */ long getSnapshotAt() {
        return this.snapshotAt;
    }

    public final String getVariationId() {
        return this.variationId;
    }

    /* renamed from: getViewConfig$adapty_release, reason: from getter */
    public final /* synthetic */ OnboardingBuilder getViewConfig() {
        return this.viewConfig;
    }

    public final boolean hasViewConfiguration() {
        return this.viewConfig != null;
    }

    public int hashCode() {
        int m34585c = AbstractC13186t92.m34585c(this.name.hashCode() * 31, 31, this.variationId);
        AdaptyRemoteConfig adaptyRemoteConfig = this.remoteConfig;
        return this.placement.hashCode() + ((m34585c + (adaptyRemoteConfig != null ? adaptyRemoteConfig.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.name;
        String str2 = this.variationId;
        AdaptyRemoteConfig adaptyRemoteConfig = this.remoteConfig;
        AdaptyPlacement adaptyPlacement = this.placement;
        StringBuilder m34593k = AbstractC13186t92.m34593k("AdaptyOnboarding(name=", str, ", variationId=", str2, ", remoteConfig=");
        m34593k.append(adaptyRemoteConfig);
        m34593k.append(", placement=");
        m34593k.append(adaptyPlacement);
        m34593k.append(")");
        return m34593k.toString();
    }
}
