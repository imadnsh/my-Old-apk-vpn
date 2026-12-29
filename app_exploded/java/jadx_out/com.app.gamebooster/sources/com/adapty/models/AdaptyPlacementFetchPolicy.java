package com.adapty.models;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC9327Mm1;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00032\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m32050d2 = {"Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "", "()V", "Companion", "ReloadRevalidatingCacheData", "ReturnCacheDataElseLoad", "ReturnCacheDataIfNotExpiredElseLoad", "Lcom/adapty/models/AdaptyPlacementFetchPolicy$ReloadRevalidatingCacheData;", "Lcom/adapty/models/AdaptyPlacementFetchPolicy$ReturnCacheDataElseLoad;", "Lcom/adapty/models/AdaptyPlacementFetchPolicy$ReturnCacheDataIfNotExpiredElseLoad;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AdaptyPlacementFetchPolicy {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final AdaptyPlacementFetchPolicy Default;
    public static final AdaptyPlacementFetchPolicy ReloadRevalidatingCacheData;
    public static final AdaptyPlacementFetchPolicy ReturnCacheDataElseLoad;

    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0007R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m32050d2 = {"Lcom/adapty/models/AdaptyPlacementFetchPolicy$Companion;", "", "()V", "Default", "Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "ReloadRevalidatingCacheData", "ReturnCacheDataElseLoad", "ReturnCacheDataIfNotExpiredElseLoad", "maxAgeMillis", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AdaptyPlacementFetchPolicy ReturnCacheDataIfNotExpiredElseLoad(long maxAgeMillis) {
            return ReturnCacheDataIfNotExpiredElseLoad.INSTANCE.create(maxAgeMillis);
        }

        private Companion() {
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/models/AdaptyPlacementFetchPolicy$ReloadRevalidatingCacheData;", "Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "()V", "toString", "", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class ReloadRevalidatingCacheData extends AdaptyPlacementFetchPolicy {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/models/AdaptyPlacementFetchPolicy$ReloadRevalidatingCacheData$Companion;", "", "()V", "create", "Lcom/adapty/models/AdaptyPlacementFetchPolicy$ReloadRevalidatingCacheData;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final ReloadRevalidatingCacheData create() {
                return new ReloadRevalidatingCacheData(null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ ReloadRevalidatingCacheData(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public String toString() {
            return "ReloadRevalidatingCacheData";
        }

        private ReloadRevalidatingCacheData() {
            super(null);
        }
    }

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, m32050d2 = {"Lcom/adapty/models/AdaptyPlacementFetchPolicy$ReturnCacheDataElseLoad;", "Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "()V", "toString", "", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class ReturnCacheDataElseLoad extends AdaptyPlacementFetchPolicy {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m32050d2 = {"Lcom/adapty/models/AdaptyPlacementFetchPolicy$ReturnCacheDataElseLoad$Companion;", "", "()V", "create", "Lcom/adapty/models/AdaptyPlacementFetchPolicy$ReturnCacheDataElseLoad;", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final ReturnCacheDataElseLoad create() {
                return new ReturnCacheDataElseLoad(null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ ReturnCacheDataElseLoad(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public String toString() {
            return "ReturnCacheDataElseLoad";
        }

        private ReturnCacheDataElseLoad() {
            super(null);
        }
    }

    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"}, m32050d2 = {"Lcom/adapty/models/AdaptyPlacementFetchPolicy$ReturnCacheDataIfNotExpiredElseLoad;", "Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "maxAgeMillis", "", "(J)V", "getMaxAgeMillis", "()J", "toString", "", "Companion", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class ReturnCacheDataIfNotExpiredElseLoad extends AdaptyPlacementFetchPolicy {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long maxAgeMillis;

        @Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m32050d2 = {"Lcom/adapty/models/AdaptyPlacementFetchPolicy$ReturnCacheDataIfNotExpiredElseLoad$Companion;", "", "()V", "create", "Lcom/adapty/models/AdaptyPlacementFetchPolicy$ReturnCacheDataIfNotExpiredElseLoad;", "maxAgeMillis", "", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final ReturnCacheDataIfNotExpiredElseLoad create(long maxAgeMillis) {
                return new ReturnCacheDataIfNotExpiredElseLoad(maxAgeMillis, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ ReturnCacheDataIfNotExpiredElseLoad(long j, DefaultConstructorMarker defaultConstructorMarker) {
            this(j);
        }

        public final long getMaxAgeMillis() {
            return this.maxAgeMillis;
        }

        public String toString() {
            return AbstractC9327Mm1.m4806m(this.maxAgeMillis, "ReturnCacheDataIfNotExpiredElseLoad(maxAgeMillis=", ")");
        }

        private ReturnCacheDataIfNotExpiredElseLoad(long j) {
            super(null);
            this.maxAgeMillis = j;
        }
    }

    static {
        ReloadRevalidatingCacheData create = ReloadRevalidatingCacheData.INSTANCE.create();
        ReloadRevalidatingCacheData = create;
        ReturnCacheDataElseLoad = ReturnCacheDataElseLoad.INSTANCE.create();
        Default = create;
    }

    public /* synthetic */ AdaptyPlacementFetchPolicy(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final AdaptyPlacementFetchPolicy ReturnCacheDataIfNotExpiredElseLoad(long j) {
        return INSTANCE.ReturnCacheDataIfNotExpiredElseLoad(j);
    }

    private AdaptyPlacementFetchPolicy() {
    }
}
