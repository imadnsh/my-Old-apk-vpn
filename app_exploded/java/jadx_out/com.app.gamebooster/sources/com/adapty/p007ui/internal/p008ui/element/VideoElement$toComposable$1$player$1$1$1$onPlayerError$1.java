package com.adapty.p007ui.internal.p008ui.element;

import androidx.media3.common.PlaybackException;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.EI0;
import p000.InterfaceC13254te0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class VideoElement$toComposable$1$player$1$1$1$onPlayerError$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ PlaybackException $error;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoElement$toComposable$1$player$1$1$1$onPlayerError$1(PlaybackException playbackException) {
        super(0);
        this.$error = playbackException;
    }

    @Override // p000.InterfaceC13254te0
    public final String invoke() {
        PlaybackException playbackException = this.$error;
        int i = playbackException.errorCode;
        String errorCodeName = playbackException.getErrorCodeName();
        String message = this.$error.getMessage();
        StringBuilder sb = new StringBuilder("UI (video) v4.0.0 error: playback error: (");
        sb.append(i);
        sb.append(" / ");
        sb.append(errorCodeName);
        sb.append(" / ");
        return AbstractC0804Lz.m4595l(message, ")", sb);
    }
}
