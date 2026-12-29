package com.adapty.p007ui.internal.store;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, m32050d2 = {"Lcom/adapty/ui/internal/store/ScrollCommand;", "", "instanceId", "", "kind", "value", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInstanceId", "()Ljava/lang/String;", "getKind", "getValue", "component1", "component2", "component3", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* data */ class ScrollCommand {
    private final String instanceId;
    private final String kind;
    private final String value;

    public ScrollCommand(String str, String str2, String str3) {
        AbstractC10379bz0.m10865q(str, "instanceId");
        AbstractC10379bz0.m10865q(str2, "kind");
        AbstractC10379bz0.m10865q(str3, "value");
        this.instanceId = str;
        this.kind = str2;
        this.value = str3;
    }

    public static /* synthetic */ ScrollCommand copy$default(ScrollCommand scrollCommand, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = scrollCommand.instanceId;
        }
        if ((i & 2) != 0) {
            str2 = scrollCommand.kind;
        }
        if ((i & 4) != 0) {
            str3 = scrollCommand.value;
        }
        return scrollCommand.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getInstanceId() {
        return this.instanceId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* renamed from: component3, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public final ScrollCommand copy(String instanceId, String kind, String value) {
        AbstractC10379bz0.m10865q(instanceId, "instanceId");
        AbstractC10379bz0.m10865q(kind, "kind");
        AbstractC10379bz0.m10865q(value, "value");
        return new ScrollCommand(instanceId, kind, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScrollCommand)) {
            return false;
        }
        ScrollCommand scrollCommand = (ScrollCommand) other;
        return AbstractC10379bz0.m10859k(this.instanceId, scrollCommand.instanceId) && AbstractC10379bz0.m10859k(this.kind, scrollCommand.kind) && AbstractC10379bz0.m10859k(this.value, scrollCommand.value);
    }

    public final String getInstanceId() {
        return this.instanceId;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode() + AbstractC13186t92.m34585c(this.instanceId.hashCode() * 31, 31, this.kind);
    }

    public String toString() {
        return AbstractC0804Lz.m4595l(this.value, ")", AbstractC13186t92.m34593k("ScrollCommand(instanceId=", this.instanceId, ", kind=", this.kind, ", value="));
    }
}
