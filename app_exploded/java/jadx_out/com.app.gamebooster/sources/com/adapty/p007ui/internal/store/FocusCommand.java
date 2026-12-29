package com.adapty.p007ui.internal.store;

import com.ironsource.C5266r2;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, m32050d2 = {"Lcom/adapty/ui/internal/store/FocusCommand;", "", "focusId", "", "(Ljava/lang/String;)V", "getFocusId", "()Ljava/lang/String;", "component1", "copy", "equals", "", C5266r2.f37146d, "hashCode", "", "toString", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* data */ class FocusCommand {
    private final String focusId;

    public FocusCommand(String str) {
        this.focusId = str;
    }

    public static /* synthetic */ FocusCommand copy$default(FocusCommand focusCommand, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = focusCommand.focusId;
        }
        return focusCommand.copy(str);
    }

    /* renamed from: component1, reason: from getter */
    public final String getFocusId() {
        return this.focusId;
    }

    public final FocusCommand copy(String focusId) {
        return new FocusCommand(focusId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof FocusCommand) && AbstractC10379bz0.m10859k(this.focusId, ((FocusCommand) other).focusId);
    }

    public final String getFocusId() {
        return this.focusId;
    }

    public int hashCode() {
        String str = this.focusId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return AbstractC8323vk.m35203n("FocusCommand(focusId=", this.focusId, ")");
    }
}
