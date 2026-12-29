package com.adapty.p007ui.internal.store;

import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BG\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\u0010\tJ\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003JK\u0010\u0011\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b¨\u0006\u0018"}, m32050d2 = {"Lcom/adapty/ui/internal/store/NavigationState;", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "", "Lcom/adapty/ui/internal/ui/NavigationEntry;", "closingEntries", "Lcom/adapty/ui/internal/store/ClosingNavigator;", "pending", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "getClosingEntries", "()Ljava/util/Map;", "getEntries", "getPending", "component1", "component2", "component3", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* data */ class NavigationState {
    private final Map<String, ClosingNavigator> closingEntries;
    private final Map<String, NavigationEntry> entries;
    private final Map<String, NavigationEntry> pending;

    public NavigationState() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NavigationState copy$default(NavigationState navigationState, Map map, Map map2, Map map3, int i, Object obj) {
        if ((i & 1) != 0) {
            map = navigationState.entries;
        }
        if ((i & 2) != 0) {
            map2 = navigationState.closingEntries;
        }
        if ((i & 4) != 0) {
            map3 = navigationState.pending;
        }
        return navigationState.copy(map, map2, map3);
    }

    public final Map<String, NavigationEntry> component1() {
        return this.entries;
    }

    public final Map<String, ClosingNavigator> component2() {
        return this.closingEntries;
    }

    public final Map<String, NavigationEntry> component3() {
        return this.pending;
    }

    public final NavigationState copy(Map<String, NavigationEntry> entries, Map<String, ClosingNavigator> closingEntries, Map<String, NavigationEntry> pending) {
        AbstractC10379bz0.m10865q(entries, RemoteConfigConstants.ResponseFieldKey.ENTRIES);
        AbstractC10379bz0.m10865q(closingEntries, "closingEntries");
        AbstractC10379bz0.m10865q(pending, "pending");
        return new NavigationState(entries, closingEntries, pending);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationState)) {
            return false;
        }
        NavigationState navigationState = (NavigationState) other;
        return AbstractC10379bz0.m10859k(this.entries, navigationState.entries) && AbstractC10379bz0.m10859k(this.closingEntries, navigationState.closingEntries) && AbstractC10379bz0.m10859k(this.pending, navigationState.pending);
    }

    public final Map<String, ClosingNavigator> getClosingEntries() {
        return this.closingEntries;
    }

    public final Map<String, NavigationEntry> getEntries() {
        return this.entries;
    }

    public final Map<String, NavigationEntry> getPending() {
        return this.pending;
    }

    public int hashCode() {
        return this.pending.hashCode() + AbstractC0804Lz.m4588e(this.entries.hashCode() * 31, 31, this.closingEntries);
    }

    public String toString() {
        return "NavigationState(entries=" + this.entries + ", closingEntries=" + this.closingEntries + ", pending=" + this.pending + ")";
    }

    public NavigationState(Map<String, NavigationEntry> map, Map<String, ClosingNavigator> map2, Map<String, NavigationEntry> map3) {
        AbstractC10379bz0.m10865q(map, RemoteConfigConstants.ResponseFieldKey.ENTRIES);
        AbstractC10379bz0.m10865q(map2, "closingEntries");
        AbstractC10379bz0.m10865q(map3, "pending");
        this.entries = map;
        this.closingEntries = map2;
        this.pending = map3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ NavigationState(java.util.Map r2, java.util.Map r3, java.util.Map r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
        /*
            r1 = this;
            r6 = r5 & 1
            t00 r0 = p000.C13157t00.f57499a
            if (r6 == 0) goto L7
            r2 = r0
        L7:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            r3 = r0
        Lc:
            r5 = r5 & 4
            if (r5 == 0) goto L11
            r4 = r0
        L11:
            r1.<init>(r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.p007ui.internal.store.NavigationState.<init>(java.util.Map, java.util.Map, java.util.Map, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
