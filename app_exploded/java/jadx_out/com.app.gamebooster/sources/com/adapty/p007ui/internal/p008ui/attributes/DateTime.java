package com.adapty.p007ui.internal.p008ui.attributes;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC9327Mm1;

@Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u0082\u0001\u0002\b\t¨\u0006\n"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/DateTime;", "", "()V", "resolveTimestampMs", "", "startAtMs", "Absolute", "FromStart", "Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;", "Lcom/adapty/ui/internal/ui/attributes/DateTime$FromStart;", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class DateTime {

    @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/DateTime$Absolute;", "Lcom/adapty/ui/internal/ui/attributes/DateTime;", "timestampMs", "", "(J)V", "getTimestampMs", "()J", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class Absolute extends DateTime {
        public static final int $stable = 0;
        private final long timestampMs;

        public Absolute(long j) {
            super(null);
            this.timestampMs = j;
        }

        public static /* synthetic */ Absolute copy$default(Absolute absolute, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = absolute.timestampMs;
            }
            return absolute.copy(j);
        }

        /* renamed from: component1, reason: from getter */
        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public final Absolute copy(long timestampMs) {
            return new Absolute(timestampMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Absolute) && this.timestampMs == ((Absolute) other).timestampMs;
        }

        public final long getTimestampMs() {
            return this.timestampMs;
        }

        public int hashCode() {
            return Long.hashCode(this.timestampMs);
        }

        public String toString() {
            return AbstractC9327Mm1.m4806m(this.timestampMs, "Absolute(timestampMs=", ")");
        }
    }

    @Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/DateTime$FromStart;", "Lcom/adapty/ui/internal/ui/attributes/DateTime;", "offsetMs", "", "(J)V", "getOffsetMs", "()J", "component1", "copy", "equals", "", C5266r2.f37146d, "", "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final /* data */ class FromStart extends DateTime {
        public static final int $stable = 0;
        private final long offsetMs;

        public FromStart(long j) {
            super(null);
            this.offsetMs = j;
        }

        public static /* synthetic */ FromStart copy$default(FromStart fromStart, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                j = fromStart.offsetMs;
            }
            return fromStart.copy(j);
        }

        /* renamed from: component1, reason: from getter */
        public final long getOffsetMs() {
            return this.offsetMs;
        }

        public final FromStart copy(long offsetMs) {
            return new FromStart(offsetMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FromStart) && this.offsetMs == ((FromStart) other).offsetMs;
        }

        public final long getOffsetMs() {
            return this.offsetMs;
        }

        public int hashCode() {
            return Long.hashCode(this.offsetMs);
        }

        public String toString() {
            return AbstractC9327Mm1.m4806m(this.offsetMs, "FromStart(offsetMs=", ")");
        }
    }

    public /* synthetic */ DateTime(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final long resolveTimestampMs(long startAtMs) {
        if (this instanceof Absolute) {
            return ((Absolute) this).getTimestampMs();
        }
        if (this instanceof FromStart) {
            return ((FromStart) this).getOffsetMs() + startAtMs;
        }
        throw new NoWhenBranchMatchedException();
    }

    private DateTime() {
    }
}
