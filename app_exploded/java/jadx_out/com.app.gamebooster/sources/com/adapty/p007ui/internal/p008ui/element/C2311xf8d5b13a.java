package com.adapty.p007ui.internal.p008ui.element;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC9327Mm1;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: com.adapty.ui.internal.ui.element.VideoElement$toComposable$1$player$1$1$1$onPlaybackStateChanged$1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C2311xf8d5b13a extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ int $playbackState;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2311xf8d5b13a(int i) {
        super(0);
        this.$playbackState = i;
    }

    @Override // p000.InterfaceC13254te0
    public final String invoke() {
        return AbstractC9327Mm1.m4805l(this.$playbackState, "UI (video) v4.0.0: onPlaybackStateChanged: ");
    }
}
