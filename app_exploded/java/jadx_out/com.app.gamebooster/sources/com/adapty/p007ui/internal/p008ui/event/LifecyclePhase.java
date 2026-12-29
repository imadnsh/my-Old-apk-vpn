package com.adapty.p007ui.internal.p008ui.event;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m32050d2 = {"Lcom/adapty/ui/internal/ui/event/LifecyclePhase;", "", "key", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "WILL_APPEAR", "DID_APPEAR", "WILL_DISAPPEAR", "DID_DISAPPEAR", "adapty-ui_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public enum LifecyclePhase {
    WILL_APPEAR("on_will_appear"),
    DID_APPEAR("on_did_appear"),
    WILL_DISAPPEAR("on_will_disappear"),
    DID_DISAPPEAR("on_did_disappear");

    private final String key;

    LifecyclePhase(String str) {
        this.key = str;
    }

    public final String getKey() {
        return this.key;
    }
}
