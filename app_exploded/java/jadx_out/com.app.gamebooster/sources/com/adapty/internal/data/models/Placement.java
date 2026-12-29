package com.adapty.internal.data.models;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;
import p000.GD0;
import p000.JQ1;

@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0010JL\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\t\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006!"}, m32050d2 = {"Lcom/adapty/internal/data/models/Placement;", "", "id", "", "abTestName", "audienceName", "revision", "", "placementAudienceVersionId", "isTrackingPurchases", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Boolean;)V", "getAbTestName", "()Ljava/lang/String;", "getAudienceName", "getId", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPlacementAudienceVersionId", "getRevision", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Boolean;)Lcom/adapty/internal/data/models/Placement;", "equals", C5266r2.f37146d, "hashCode", "toString", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* data */ class Placement {

    @JQ1("ab_test_name")
    private final String abTestName;

    @JQ1("audience_name")
    private final String audienceName;

    @JQ1("developer_id")
    private final String id;

    @JQ1("is_tracking_purchases")
    private final Boolean isTrackingPurchases;

    @JQ1("placement_audience_version_id")
    private final String placementAudienceVersionId;

    @JQ1("revision")
    private final int revision;

    public Placement(String str, String str2, String str3, int i, String str4, Boolean bool) {
        AbstractC10379bz0.m10865q(str, "id");
        AbstractC10379bz0.m10865q(str2, "abTestName");
        AbstractC10379bz0.m10865q(str3, "audienceName");
        AbstractC10379bz0.m10865q(str4, "placementAudienceVersionId");
        this.id = str;
        this.abTestName = str2;
        this.audienceName = str3;
        this.revision = i;
        this.placementAudienceVersionId = str4;
        this.isTrackingPurchases = bool;
    }

    public static /* synthetic */ Placement copy$default(Placement placement, String str, String str2, String str3, int i, String str4, Boolean bool, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = placement.id;
        }
        if ((i2 & 2) != 0) {
            str2 = placement.abTestName;
        }
        if ((i2 & 4) != 0) {
            str3 = placement.audienceName;
        }
        if ((i2 & 8) != 0) {
            i = placement.revision;
        }
        if ((i2 & 16) != 0) {
            str4 = placement.placementAudienceVersionId;
        }
        if ((i2 & 32) != 0) {
            bool = placement.isTrackingPurchases;
        }
        String str5 = str4;
        Boolean bool2 = bool;
        return placement.copy(str, str2, str3, i, str5, bool2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAbTestName() {
        return this.abTestName;
    }

    /* renamed from: component3, reason: from getter */
    public final String getAudienceName() {
        return this.audienceName;
    }

    /* renamed from: component4, reason: from getter */
    public final int getRevision() {
        return this.revision;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPlacementAudienceVersionId() {
        return this.placementAudienceVersionId;
    }

    /* renamed from: component6, reason: from getter */
    public final Boolean getIsTrackingPurchases() {
        return this.isTrackingPurchases;
    }

    public final Placement copy(String id, String abTestName, String audienceName, int revision, String placementAudienceVersionId, Boolean isTrackingPurchases) {
        AbstractC10379bz0.m10865q(id, "id");
        AbstractC10379bz0.m10865q(abTestName, "abTestName");
        AbstractC10379bz0.m10865q(audienceName, "audienceName");
        AbstractC10379bz0.m10865q(placementAudienceVersionId, "placementAudienceVersionId");
        return new Placement(id, abTestName, audienceName, revision, placementAudienceVersionId, isTrackingPurchases);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Placement)) {
            return false;
        }
        Placement placement = (Placement) other;
        return AbstractC10379bz0.m10859k(this.id, placement.id) && AbstractC10379bz0.m10859k(this.abTestName, placement.abTestName) && AbstractC10379bz0.m10859k(this.audienceName, placement.audienceName) && this.revision == placement.revision && AbstractC10379bz0.m10859k(this.placementAudienceVersionId, placement.placementAudienceVersionId) && AbstractC10379bz0.m10859k(this.isTrackingPurchases, placement.isTrackingPurchases);
    }

    public final String getAbTestName() {
        return this.abTestName;
    }

    public final String getAudienceName() {
        return this.audienceName;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPlacementAudienceVersionId() {
        return this.placementAudienceVersionId;
    }

    public final int getRevision() {
        return this.revision;
    }

    public int hashCode() {
        int m34585c = AbstractC13186t92.m34585c(GD0.m2519a(this.revision, AbstractC13186t92.m34585c(AbstractC13186t92.m34585c(this.id.hashCode() * 31, 31, this.abTestName), 31, this.audienceName), 31), 31, this.placementAudienceVersionId);
        Boolean bool = this.isTrackingPurchases;
        return m34585c + (bool == null ? 0 : bool.hashCode());
    }

    public final Boolean isTrackingPurchases() {
        return this.isTrackingPurchases;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.abTestName;
        String str3 = this.audienceName;
        int i = this.revision;
        String str4 = this.placementAudienceVersionId;
        Boolean bool = this.isTrackingPurchases;
        StringBuilder m34593k = AbstractC13186t92.m34593k("Placement(id=", str, ", abTestName=", str2, ", audienceName=");
        AbstractC8323vk.m35208s(i, str3, ", revision=", ", placementAudienceVersionId=", m34593k);
        m34593k.append(str4);
        m34593k.append(", isTrackingPurchases=");
        m34593k.append(bool);
        m34593k.append(")");
        return m34593k.toString();
    }
}
