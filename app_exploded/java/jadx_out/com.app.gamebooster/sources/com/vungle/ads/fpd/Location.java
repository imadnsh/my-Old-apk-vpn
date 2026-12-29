package com.vungle.ads.fpd;

import com.ironsource.C3378F1;
import com.ironsource.C5216o9;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AQ1;
import p000.AbstractC10379bz0;
import p000.GQ1;
import p000.HQ1;
import p000.InterfaceC14014yF0;
import p000.InterfaceC7592lC;
import p000.InterfaceC7607lR;

@GQ1
@Metadata(m32049d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u001b\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0002\u0010\bJ(\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fHÇ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m32050d2 = {"Lcom/vungle/ads/fpd/Location;", "", "<init>", "()V", "", "seen1", "LHQ1;", "serializationConstructorMarker", "(ILHQ1;)V", C3378F1.f28376o, "LlC;", "output", "LAQ1;", "serialDesc", "LTi2;", "write$Self", "(Lcom/vungle/ads/fpd/Location;LlC;LAQ1;)V", "", C5216o9.f36910i, "setCountry", "(Ljava/lang/String;)Lcom/vungle/ads/fpd/Location;", "regionState", "setRegionState", "dma", "setDma", "(I)Lcom/vungle/ads/fpd/Location;", "Companion", "$serializer", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Location {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m32050d2 = {"Lcom/vungle/ads/fpd/Location$Companion;", "", "LyF0;", "Lcom/vungle/ads/fpd/Location;", "serializer", "()LyF0;", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final InterfaceC14014yF0 serializer() {
            return Location$$serializer.INSTANCE;
        }

        public Companion() {
        }
    }

    public Location() {
    }

    public static final void write$Self(Location self, InterfaceC7592lC output, AQ1 serialDesc) {
        AbstractC10379bz0.m10865q(self, C3378F1.f28376o);
        AbstractC10379bz0.m10865q(output, "output");
        AbstractC10379bz0.m10865q(serialDesc, "serialDesc");
    }

    @InterfaceC7607lR
    public final Location setCountry(String country) {
        AbstractC10379bz0.m10865q(country, C5216o9.f36910i);
        return this;
    }

    @InterfaceC7607lR
    public final Location setDma(int dma) {
        return this;
    }

    @InterfaceC7607lR
    public final Location setRegionState(String regionState) {
        AbstractC10379bz0.m10865q(regionState, "regionState");
        return this;
    }

    @InterfaceC7607lR
    public /* synthetic */ Location(int i, HQ1 hq1) {
    }
}
