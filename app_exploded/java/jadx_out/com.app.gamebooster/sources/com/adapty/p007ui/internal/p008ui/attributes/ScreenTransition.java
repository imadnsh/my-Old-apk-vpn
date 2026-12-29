package com.adapty.p007ui.internal.p008ui.attributes;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13186t92;

@Metadata(m32049d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B1\u0012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0013\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0007HÆ\u0003J;\u0010\u0010\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001b\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000bR\u001b\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0017"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/attributes/ScreenTransition;", "", "outgoing", "", "Lcom/adapty/ui/internal/ui/attributes/Animation;", "incoming", "isIncomingOnTop", "", "(Ljava/util/List;Ljava/util/List;Z)V", "getIncoming", "()Ljava/util/List;", "()Z", "getOutgoing", "component1", "component2", "component3", "copy", "equals", C5266r2.f37146d, "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final /* data */ class ScreenTransition {
    private final List<Animation<?>> incoming;
    private final boolean isIncomingOnTop;
    private final List<Animation<?>> outgoing;

    /* JADX WARN: Multi-variable type inference failed */
    public ScreenTransition(List<? extends Animation<?>> list, List<? extends Animation<?>> list2, boolean z) {
        AbstractC10379bz0.m10865q(list, "outgoing");
        AbstractC10379bz0.m10865q(list2, "incoming");
        this.outgoing = list;
        this.incoming = list2;
        this.isIncomingOnTop = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ScreenTransition copy$default(ScreenTransition screenTransition, List list, List list2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = screenTransition.outgoing;
        }
        if ((i & 2) != 0) {
            list2 = screenTransition.incoming;
        }
        if ((i & 4) != 0) {
            z = screenTransition.isIncomingOnTop;
        }
        return screenTransition.copy(list, list2, z);
    }

    public final List<Animation<?>> component1() {
        return this.outgoing;
    }

    public final List<Animation<?>> component2() {
        return this.incoming;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsIncomingOnTop() {
        return this.isIncomingOnTop;
    }

    public final ScreenTransition copy(List<? extends Animation<?>> outgoing, List<? extends Animation<?>> incoming, boolean isIncomingOnTop) {
        AbstractC10379bz0.m10865q(outgoing, "outgoing");
        AbstractC10379bz0.m10865q(incoming, "incoming");
        return new ScreenTransition(outgoing, incoming, isIncomingOnTop);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenTransition)) {
            return false;
        }
        ScreenTransition screenTransition = (ScreenTransition) other;
        return AbstractC10379bz0.m10859k(this.outgoing, screenTransition.outgoing) && AbstractC10379bz0.m10859k(this.incoming, screenTransition.incoming) && this.isIncomingOnTop == screenTransition.isIncomingOnTop;
    }

    public final List<Animation<?>> getIncoming() {
        return this.incoming;
    }

    public final List<Animation<?>> getOutgoing() {
        return this.outgoing;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m34586d = AbstractC13186t92.m34586d(this.outgoing.hashCode() * 31, 31, this.incoming);
        boolean z = this.isIncomingOnTop;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return m34586d + i;
    }

    public final boolean isIncomingOnTop() {
        return this.isIncomingOnTop;
    }

    public String toString() {
        return "ScreenTransition(outgoing=" + this.outgoing + ", incoming=" + this.incoming + ", isIncomingOnTop=" + this.isIncomingOnTop + ")";
    }
}
