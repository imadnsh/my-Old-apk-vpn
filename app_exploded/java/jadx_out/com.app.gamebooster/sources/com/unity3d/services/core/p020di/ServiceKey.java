package com.unity3d.services.core.p020di;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.XD0;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\b\u0002\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001b\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m32050d2 = {"Lcom/unity3d/services/core/di/ServiceKey;", "", "", "named", "LXD0;", "instanceClass", "<init>", "(Ljava/lang/String;LXD0;)V", "component1", "()Ljava/lang/String;", "component2", "()LXD0;", "copy", "(Ljava/lang/String;LXD0;)Lcom/unity3d/services/core/di/ServiceKey;", "toString", "", "hashCode", "()I", C5266r2.f37146d, "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getNamed", "LXD0;", "getInstanceClass", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* data */ class ServiceKey {
    private final XD0 instanceClass;
    private final String named;

    public ServiceKey(String str, XD0 xd0) {
        AbstractC10379bz0.m10865q(str, "named");
        AbstractC10379bz0.m10865q(xd0, "instanceClass");
        this.named = str;
        this.instanceClass = xd0;
    }

    public static /* synthetic */ ServiceKey copy$default(ServiceKey serviceKey, String str, XD0 xd0, int i, Object obj) {
        if ((i & 1) != 0) {
            str = serviceKey.named;
        }
        if ((i & 2) != 0) {
            xd0 = serviceKey.instanceClass;
        }
        return serviceKey.copy(str, xd0);
    }

    /* renamed from: component1, reason: from getter */
    public final String getNamed() {
        return this.named;
    }

    /* renamed from: component2, reason: from getter */
    public final XD0 getInstanceClass() {
        return this.instanceClass;
    }

    public final ServiceKey copy(String named, XD0 instanceClass) {
        AbstractC10379bz0.m10865q(named, "named");
        AbstractC10379bz0.m10865q(instanceClass, "instanceClass");
        return new ServiceKey(named, instanceClass);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ServiceKey)) {
            return false;
        }
        ServiceKey serviceKey = (ServiceKey) other;
        return AbstractC10379bz0.m10859k(this.named, serviceKey.named) && AbstractC10379bz0.m10859k(this.instanceClass, serviceKey.instanceClass);
    }

    public final XD0 getInstanceClass() {
        return this.instanceClass;
    }

    public final String getNamed() {
        return this.named;
    }

    public int hashCode() {
        return this.instanceClass.hashCode() + (this.named.hashCode() * 31);
    }

    public String toString() {
        return "ServiceKey(named=" + this.named + ", instanceClass=" + this.instanceClass + ')';
    }

    public /* synthetic */ ServiceKey(String str, XD0 xd0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, xd0);
    }
}
