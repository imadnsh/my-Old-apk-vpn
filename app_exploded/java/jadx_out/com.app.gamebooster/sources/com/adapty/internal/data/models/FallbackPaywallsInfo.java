package com.adapty.internal.data.models;

import com.adapty.utils.FileLocation;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C3447Ig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.JQ1;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0001\u0018\u00002\u00020\u0001:\u0001\rB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, m32050d2 = {"Lcom/adapty/internal/data/models/FallbackPaywallsInfo;", "", "meta", "Lcom/adapty/internal/data/models/FallbackPaywallsInfo$Meta;", "source", "Lcom/adapty/utils/FileLocation;", "(Lcom/adapty/internal/data/models/FallbackPaywallsInfo$Meta;Lcom/adapty/utils/FileLocation;)V", "getMeta", "()Lcom/adapty/internal/data/models/FallbackPaywallsInfo$Meta;", "getSource", "()Lcom/adapty/utils/FileLocation;", "copy", FirebaseAnalytics.Param.LOCATION, "Meta", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class FallbackPaywallsInfo {
    private final Meta meta;
    private final FileLocation source;

    @Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tR\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/internal/data/models/FallbackPaywallsInfo$Meta;", "", "developerIds", "", "", "snapshotAt", "", "version", "", "(Ljava/util/List;JI)V", "getDeveloperIds", "()Ljava/util/List;", "getSnapshotAt", "()J", C3447Ig.f28626b, "()I", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Meta {

        @JQ1("developer_ids")
        private final List<String> developerIds;

        @JQ1("response_created_at")
        private final long snapshotAt;
        private final int version;

        public Meta(List<String> list, long j, int i) {
            AbstractC10379bz0.m10865q(list, "developerIds");
            this.developerIds = list;
            this.snapshotAt = j;
            this.version = i;
        }

        public final List<String> getDeveloperIds() {
            return this.developerIds;
        }

        public final long getSnapshotAt() {
            return this.snapshotAt;
        }

        public final int getVersion() {
            return this.version;
        }
    }

    public FallbackPaywallsInfo(Meta meta, FileLocation fileLocation) {
        AbstractC10379bz0.m10865q(meta, "meta");
        AbstractC10379bz0.m10865q(fileLocation, "source");
        this.meta = meta;
        this.source = fileLocation;
    }

    public final FallbackPaywallsInfo copy(FileLocation location) {
        AbstractC10379bz0.m10865q(location, FirebaseAnalytics.Param.LOCATION);
        return new FallbackPaywallsInfo(this.meta, location);
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public final FileLocation getSource() {
        return this.source;
    }
}
