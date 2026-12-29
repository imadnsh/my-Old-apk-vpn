package com.adapty.p007ui.internal.p008ui;

import com.adapty.internal.data.serialization.AnalyticsEventTypeAdapter;
import com.adapty.internal.utils.InternalAdaptyApi;
import com.ironsource.C5266r2;
import com.unity3d.ads.BuildConfig;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001 B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003JI\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006!"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/NavigationEntry;", "", "screenInstanceId", "", "screenType", "contextPath", "navigatorId", "transitionId", "epoch", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getContextPath", "()Ljava/lang/String;", "getEpoch", "()J", "getNavigatorId", "getScreenInstanceId", "getScreenType", "getTransitionId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "Companion", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
@InternalAdaptyApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* data */ class NavigationEntry {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AtomicLong counter = new AtomicLong(0);
    private final String contextPath;
    private final long epoch;
    private final String navigatorId;
    private final String screenInstanceId;
    private final String screenType;
    private final String transitionId;

    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/NavigationEntry$Companion;", "", "()V", AnalyticsEventTypeAdapter.COUNTER, "Ljava/util/concurrent/atomic/AtomicLong;", "nextEpoch", "", "nextEpoch$adapty_ui_release", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long nextEpoch$adapty_ui_release() {
            return NavigationEntry.counter.incrementAndGet();
        }

        private Companion() {
        }
    }

    public NavigationEntry(String str, String str2, String str3, String str4, String str5, long j) {
        AbstractC10379bz0.m10865q(str, "screenInstanceId");
        AbstractC10379bz0.m10865q(str2, "screenType");
        AbstractC10379bz0.m10865q(str4, "navigatorId");
        this.screenInstanceId = str;
        this.screenType = str2;
        this.contextPath = str3;
        this.navigatorId = str4;
        this.transitionId = str5;
        this.epoch = j;
    }

    public static /* synthetic */ NavigationEntry copy$default(NavigationEntry navigationEntry, String str, String str2, String str3, String str4, String str5, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = navigationEntry.screenInstanceId;
        }
        if ((i & 2) != 0) {
            str2 = navigationEntry.screenType;
        }
        if ((i & 4) != 0) {
            str3 = navigationEntry.contextPath;
        }
        if ((i & 8) != 0) {
            str4 = navigationEntry.navigatorId;
        }
        if ((i & 16) != 0) {
            str5 = navigationEntry.transitionId;
        }
        if ((i & 32) != 0) {
            j = navigationEntry.epoch;
        }
        long j2 = j;
        String str6 = str5;
        String str7 = str3;
        return navigationEntry.copy(str, str2, str7, str4, str6, j2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getScreenInstanceId() {
        return this.screenInstanceId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getScreenType() {
        return this.screenType;
    }

    /* renamed from: component3, reason: from getter */
    public final String getContextPath() {
        return this.contextPath;
    }

    /* renamed from: component4, reason: from getter */
    public final String getNavigatorId() {
        return this.navigatorId;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTransitionId() {
        return this.transitionId;
    }

    /* renamed from: component6, reason: from getter */
    public final long getEpoch() {
        return this.epoch;
    }

    public final NavigationEntry copy(String screenInstanceId, String screenType, String contextPath, String navigatorId, String transitionId, long epoch) {
        AbstractC10379bz0.m10865q(screenInstanceId, "screenInstanceId");
        AbstractC10379bz0.m10865q(screenType, "screenType");
        AbstractC10379bz0.m10865q(navigatorId, "navigatorId");
        return new NavigationEntry(screenInstanceId, screenType, contextPath, navigatorId, transitionId, epoch);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationEntry)) {
            return false;
        }
        NavigationEntry navigationEntry = (NavigationEntry) other;
        return AbstractC10379bz0.m10859k(this.screenInstanceId, navigationEntry.screenInstanceId) && AbstractC10379bz0.m10859k(this.screenType, navigationEntry.screenType) && AbstractC10379bz0.m10859k(this.contextPath, navigationEntry.contextPath) && AbstractC10379bz0.m10859k(this.navigatorId, navigationEntry.navigatorId) && AbstractC10379bz0.m10859k(this.transitionId, navigationEntry.transitionId) && this.epoch == navigationEntry.epoch;
    }

    public final String getContextPath() {
        return this.contextPath;
    }

    public final long getEpoch() {
        return this.epoch;
    }

    public final String getNavigatorId() {
        return this.navigatorId;
    }

    public final String getScreenInstanceId() {
        return this.screenInstanceId;
    }

    public final String getScreenType() {
        return this.screenType;
    }

    public final String getTransitionId() {
        return this.transitionId;
    }

    public int hashCode() {
        int m34585c = AbstractC13186t92.m34585c(this.screenInstanceId.hashCode() * 31, 31, this.screenType);
        String str = this.contextPath;
        int m34585c2 = AbstractC13186t92.m34585c((m34585c + (str == null ? 0 : str.hashCode())) * 31, 31, this.navigatorId);
        String str2 = this.transitionId;
        return Long.hashCode(this.epoch) + ((m34585c2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.screenInstanceId;
        String str2 = this.screenType;
        String str3 = this.contextPath;
        String str4 = this.navigatorId;
        String str5 = this.transitionId;
        long j = this.epoch;
        StringBuilder m34593k = AbstractC13186t92.m34593k("NavigationEntry(screenInstanceId=", str, ", screenType=", str2, ", contextPath=");
        AbstractC8323vk.m35210u(m34593k, str3, ", navigatorId=", str4, ", transitionId=");
        m34593k.append(str5);
        m34593k.append(", epoch=");
        m34593k.append(j);
        m34593k.append(")");
        return m34593k.toString();
    }

    public /* synthetic */ NavigationEntry(String str, String str2, String str3, String str4, String str5, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? BuildConfig.FLAVOR : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? INSTANCE.nextEpoch$adapty_ui_release() : j);
    }
}
