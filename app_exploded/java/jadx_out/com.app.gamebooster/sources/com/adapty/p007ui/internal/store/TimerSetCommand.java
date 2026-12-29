package com.adapty.p007ui.internal.store;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC9327Mm1;

@Metadata(m32049d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m32050d2 = {"Lcom/adapty/ui/internal/store/TimerSetCommand;", "", "endAtSeconds", "", "(J)V", "getEndAtSeconds", "()J", "component1", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* data */ class TimerSetCommand {
    private final long endAtSeconds;

    public TimerSetCommand(long j) {
        this.endAtSeconds = j;
    }

    public static /* synthetic */ TimerSetCommand copy$default(TimerSetCommand timerSetCommand, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = timerSetCommand.endAtSeconds;
        }
        return timerSetCommand.copy(j);
    }

    /* renamed from: component1, reason: from getter */
    public final long getEndAtSeconds() {
        return this.endAtSeconds;
    }

    public final TimerSetCommand copy(long endAtSeconds) {
        return new TimerSetCommand(endAtSeconds);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TimerSetCommand) && this.endAtSeconds == ((TimerSetCommand) other).endAtSeconds;
    }

    public final long getEndAtSeconds() {
        return this.endAtSeconds;
    }

    public int hashCode() {
        return Long.hashCode(this.endAtSeconds);
    }

    public String toString() {
        return AbstractC9327Mm1.m4806m(this.endAtSeconds, "TimerSetCommand(endAtSeconds=", ")");
    }
}
