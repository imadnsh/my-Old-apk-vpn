package com.adapty.p007ui.internal.p008ui.element;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.p004ui.PlayerView;
import com.adapty.p007ui.internal.p008ui.attributes.AspectRatio;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import p000.AbstractC10379bz0;
import p000.EI0;

@Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class VideoElement$toComposable$1$5$1 extends EI0 implements Function1 {
    final /* synthetic */ ExoPlayer $player;
    final /* synthetic */ VideoElement this$0;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AspectRatio.values().length];
            try {
                iArr[AspectRatio.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AspectRatio.STRETCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoElement$toComposable$1$5$1(VideoElement videoElement, ExoPlayer exoPlayer) {
        super(1);
        this.this$0 = videoElement;
        this.$player = exoPlayer;
    }

    @Override // kotlin.jvm.functions.Function1
    public final View invoke(Context context) {
        PlayerView createPlayerView;
        AbstractC10379bz0.m10865q(context, "context");
        createPlayerView = this.this$0.createPlayerView(context);
        if (createPlayerView == null) {
            return new View(context);
        }
        ExoPlayer exoPlayer = this.$player;
        VideoElement videoElement = this.this$0;
        createPlayerView.setPlayer(exoPlayer);
        createPlayerView.setUseController(false);
        createPlayerView.setShutterBackgroundColor(0);
        createPlayerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        int i = WhenMappings.$EnumSwitchMapping$0[videoElement.getAspectRatio().ordinal()];
        if (i != 1) {
            if (i != 2) {
                createPlayerView.setResizeMode(0);
                return createPlayerView;
            }
            createPlayerView.setResizeMode(3);
            return createPlayerView;
        }
        createPlayerView.setResizeMode(4);
        if (exoPlayer == null) {
            return createPlayerView;
        }
        exoPlayer.setVideoScalingMode(2);
        return createPlayerView;
    }
}
