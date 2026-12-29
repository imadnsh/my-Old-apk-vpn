package com.adapty.models;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B7\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\u0013\u0010\u0015\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0007H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0014\u0010\n\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0014\u0010\b\u001a\u00020\tX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, m32050d2 = {"Lcom/adapty/models/AdaptyPlacement;", "", "id", "", "abTestName", "audienceName", "revision", "", "isTrackingPurchases", "", "audienceVersionId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;)V", "getAbTestName", "()Ljava/lang/String;", "getAudienceName", "getAudienceVersionId$adapty_release", "getId", "isTrackingPurchases$adapty_release", "()Z", "getRevision", "()I", "equals", C5266r2.f37146d, "hashCode", "toString", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AdaptyPlacement {
    private final String abTestName;
    private final String audienceName;
    private final String audienceVersionId;
    private final String id;
    private final boolean isTrackingPurchases;
    private final int revision;

    public AdaptyPlacement(String str, String str2, String str3, int i, boolean z, String str4) {
        AbstractC10379bz0.m10865q(str, "id");
        AbstractC10379bz0.m10865q(str2, "abTestName");
        AbstractC10379bz0.m10865q(str3, "audienceName");
        AbstractC10379bz0.m10865q(str4, "audienceVersionId");
        this.id = str;
        this.abTestName = str2;
        this.audienceName = str3;
        this.revision = i;
        this.isTrackingPurchases = z;
        this.audienceVersionId = str4;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!AdaptyPlacement.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(other, "null cannot be cast to non-null type com.adapty.models.AdaptyPlacement");
        AdaptyPlacement adaptyPlacement = (AdaptyPlacement) other;
        return AbstractC10379bz0.m10859k(this.id, adaptyPlacement.id) && AbstractC10379bz0.m10859k(this.abTestName, adaptyPlacement.abTestName) && AbstractC10379bz0.m10859k(this.audienceName, adaptyPlacement.audienceName) && this.revision == adaptyPlacement.revision;
    }

    public final String getAbTestName() {
        return this.abTestName;
    }

    public final String getAudienceName() {
        return this.audienceName;
    }

    /* renamed from: getAudienceVersionId$adapty_release, reason: from getter */
    public final /* synthetic */ String getAudienceVersionId() {
        return this.audienceVersionId;
    }

    public final String getId() {
        return this.id;
    }

    public final int getRevision() {
        return this.revision;
    }

    public int hashCode() {
        return AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.id.hashCode() * 31, 31, this.abTestName), 31, this.audienceName) + this.revision;
    }

    /* renamed from: isTrackingPurchases$adapty_release, reason: from getter */
    public final /* synthetic */ boolean getIsTrackingPurchases() {
        return this.isTrackingPurchases;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.abTestName;
        String str3 = this.audienceName;
        int i = this.revision;
        StringBuilder m34593k = AbstractC13186t92.m34593k("AdaptyPlacement(id=", str, ", abTestName=", str2, ", audienceName=");
        m34593k.append(str3);
        m34593k.append(", revision=");
        m34593k.append(i);
        m34593k.append(")");
        return m34593k.toString();
    }
}
