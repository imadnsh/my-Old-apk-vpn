package com.adapty.p007ui.internal.p008ui.element;

import android.content.Context;
import android.net.Uri;
import androidx.compose.foundation.layout.AbstractC1783b;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import com.adapty.p007ui.AdaptyUI;
import com.adapty.p007ui.internal.p008ui.CompositionLocalUtilsKt;
import com.adapty.p007ui.internal.p008ui.ModifierKt;
import com.adapty.p007ui.internal.p008ui.NavigationEntry;
import com.adapty.p007ui.internal.p008ui.attributes.AlignKt;
import com.adapty.p007ui.internal.p008ui.attributes.AspectRatio;
import com.adapty.p007ui.internal.store.Message;
import com.adapty.p007ui.internal.utils.AssetKt;
import com.adapty.p007ui.internal.utils.StringSource;
import com.adapty.p007ui.internal.utils.UtilsKt;
import com.adapty.p007ui.internal.utils.VideoUtils;
import com.adapty.utils.AdaptyLogLevel;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.AbstractC0492HP;
import p000.AbstractC0804Lz;
import p000.AbstractC1010P8;
import p000.AbstractC10379bz0;
import p000.AbstractC11621je0;
import p000.AbstractC12602pe0;
import p000.AbstractC1277TC;
import p000.AbstractC13426uh0;
import p000.AbstractC1977bq;
import p000.AbstractC9028Gz0;
import p000.C0039Ab;
import p000.C0250Dn;
import p000.C1033PU;
import p000.C10713e11;
import p000.C10933fO0;
import p000.C1276TB;
import p000.C14046yV0;
import p000.C1472WB;
import p000.C6548fC;
import p000.C90;
import p000.EI0;
import p000.EnumC10270bJ0;
import p000.InterfaceC0966OU;
import p000.InterfaceC11096gO0;
import p000.InterfaceC11202h11;
import p000.InterfaceC12255nX0;
import p000.InterfaceC13119sn1;
import p000.InterfaceC13254te0;
import p000.InterfaceC1340UB;
import p000.InterfaceC1537XB;
import p000.InterfaceC7869p7;
import p000.Ti2;
import p000.V31;

@Metadata(m32049d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m32050d2 = {"LTi2;", "invoke", "(LXB;I)V", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class VideoElement$toComposable$1 extends EI0 implements Function2 {
    final /* synthetic */ Function1 $dispatch;
    final /* synthetic */ InterfaceC11202h11 $modifier;
    final /* synthetic */ VideoElement this$0;

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.VideoElement$toComposable$1$2 */
    public static final class C23082 extends EI0 implements Function1 {
        final /* synthetic */ ExoPlayer $player;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23082(ExoPlayer exoPlayer) {
            super(1);
            this.$player = exoPlayer;
        }

        @Override // kotlin.jvm.functions.Function1
        public final InterfaceC11096gO0 invoke(final C10933fO0 c10933fO0) {
            AbstractC10379bz0.m10865q(c10933fO0, "$this$LifecycleStartEffect");
            ExoPlayer exoPlayer = this.$player;
            if (exoPlayer != null) {
                exoPlayer.setPlayWhenReady(true);
            }
            final ExoPlayer exoPlayer2 = this.$player;
            return new InterfaceC11096gO0() { // from class: com.adapty.ui.internal.ui.element.VideoElement$toComposable$1$2$invoke$$inlined$onStopOrDispose$1
                @Override // p000.InterfaceC11096gO0
                public void runStopOrDisposeEffect() {
                    ExoPlayer exoPlayer3 = exoPlayer2;
                    if (exoPlayer3 != null) {
                        exoPlayer3.setPlayWhenReady(false);
                    }
                }
            };
        }
    }

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.VideoElement$toComposable$1$3 */
    public static final class C23093 extends EI0 implements Function1 {
        final /* synthetic */ ExoPlayer $player;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23093(ExoPlayer exoPlayer) {
            super(1);
            this.$player = exoPlayer;
        }

        @Override // kotlin.jvm.functions.Function1
        public final InterfaceC0966OU invoke(C1033PU c1033pu) {
            AbstractC10379bz0.m10865q(c1033pu, "$this$DisposableEffect");
            final ExoPlayer exoPlayer = this.$player;
            return new InterfaceC0966OU() { // from class: com.adapty.ui.internal.ui.element.VideoElement$toComposable$1$3$invoke$$inlined$onDispose$1
                @Override // p000.InterfaceC0966OU
                public void dispose() {
                    ExoPlayer exoPlayer2 = ExoPlayer.this;
                    if (exoPlayer2 != null) {
                        exoPlayer2.release();
                    }
                }
            };
        }
    }

    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.ui.internal.ui.element.VideoElement$toComposable$1$4 */
    public static final class C23104 extends EI0 implements Function1 {
        final /* synthetic */ Function1 $dispatch;
        final /* synthetic */ boolean $manualLoop;
        final /* synthetic */ ExoPlayer $player;
        final /* synthetic */ NavigationEntry $screen;
        final /* synthetic */ VideoElement this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23104(ExoPlayer exoPlayer, Function1 function1, VideoElement videoElement, NavigationEntry navigationEntry, boolean z) {
            super(1);
            this.$player = exoPlayer;
            this.$dispatch = function1;
            this.this$0 = videoElement;
            this.$screen = navigationEntry;
            this.$manualLoop = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [androidx.media3.common.Player$Listener, com.adapty.ui.internal.ui.element.VideoElement$toComposable$1$4$listener$1] */
        @Override // kotlin.jvm.functions.Function1
        public final InterfaceC0966OU invoke(C1033PU c1033pu) {
            AbstractC10379bz0.m10865q(c1033pu, "$this$DisposableEffect");
            final Function1 function1 = this.$dispatch;
            final VideoElement videoElement = this.this$0;
            final NavigationEntry navigationEntry = this.$screen;
            final boolean z = this.$manualLoop;
            final ExoPlayer exoPlayer = this.$player;
            final ?? r1 = new Player.Listener() { // from class: com.adapty.ui.internal.ui.element.VideoElement$toComposable$1$4$listener$1
                @Override // androidx.media3.common.Player.Listener
                public void onPlaybackStateChanged(int i) {
                    if (i == 4) {
                        Function1.this.invoke(new Message.ActionsRequested(videoElement.getActions$adapty_ui_video_release(), navigationEntry));
                        if (z) {
                            exoPlayer.seekTo(0L);
                            exoPlayer.play();
                        }
                    }
                }
            };
            this.$player.addListener(r1);
            final ExoPlayer exoPlayer2 = this.$player;
            return new InterfaceC0966OU() { // from class: com.adapty.ui.internal.ui.element.VideoElement$toComposable$1$4$invoke$$inlined$onDispose$1
                @Override // p000.InterfaceC0966OU
                public void dispose() {
                    ExoPlayer.this.removeListener(r1);
                }
            };
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoElement$toComposable$1(VideoElement videoElement, InterfaceC11202h11 interfaceC11202h11, Function1 function1) {
        super(2);
        this.this$0 = videoElement;
        this.$modifier = interfaceC11202h11;
        this.$dispatch = function1;
    }

    private static final boolean invoke$lambda$1(V31 v31) {
        return ((Boolean) v31.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$2(V31 v31, boolean z) {
        v31.setValue(Boolean.valueOf(z));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1537XB) obj, ((Number) obj2).intValue());
        return Ti2.f14964a;
    }

    public final void invoke(InterfaceC1537XB interfaceC1537XB, int i) {
        AdaptyUI.FlowConfiguration.Asset.Video video;
        AdaptyUI.FlowConfiguration.Asset.Video video2;
        AdaptyUI.FlowConfiguration.Asset.Video video3;
        Uri parse;
        InterfaceC11202h11 m9424c;
        if ((i & 11) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return;
            }
        }
        String resolve = AssetKt.resolve(this.this$0.getAssetId().getSource(), interfaceC1537XB, StringSource.$stable);
        if (resolve == null) {
            return;
        }
        Map<String, AdaptyUI.FlowConfiguration.Asset> resolveAssets = CompositionLocalUtilsKt.resolveAssets(interfaceC1537XB, 0);
        C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
        c6548fC2.m29338Z(-1200797525);
        AdaptyUI.FlowConfiguration.Asset asset = UtilsKt.getAsset(resolveAssets, resolve, true, c6548fC2, 392);
        if (asset != null) {
            if (!(asset instanceof AdaptyUI.FlowConfiguration.Asset.Video)) {
                asset = null;
            }
            video = (AdaptyUI.FlowConfiguration.Asset.Video) asset;
        } else {
            video = null;
        }
        AdaptyUI.FlowConfiguration.Asset asset2 = UtilsKt.getAsset(resolveAssets, resolve, false, c6548fC2, 392);
        if (asset2 != null) {
            if (!(asset2 instanceof AdaptyUI.FlowConfiguration.Asset.Video)) {
                asset2 = null;
            }
            video2 = (AdaptyUI.FlowConfiguration.Asset.Video) asset2;
        } else {
            video2 = null;
        }
        AdaptyUI.FlowConfiguration.Asset.Composite composite = (video == null || video2 == null) ? video2 != null ? new AdaptyUI.FlowConfiguration.Asset.Composite(video2, null, 2, null) : null : new AdaptyUI.FlowConfiguration.Asset.Composite(video, video2);
        c6548fC2.m29367p(false);
        if (composite == null || (video3 = (AdaptyUI.FlowConfiguration.Asset.Video) composite.getMain()) == null) {
            return;
        }
        Object m29325L = c6548fC2.m29325L();
        Object obj = C1472WB.f16785a;
        if (m29325L == obj) {
            m29325L = AbstractC11621je0.m31648I(Boolean.FALSE);
            c6548fC2.m29358j0(m29325L);
        }
        final V31 v31 = (V31) m29325L;
        Context context = (Context) c6548fC2.m29357j(AbstractC1010P8.f11357b);
        boolean z = this.this$0.getLoop() && !this.this$0.getActions$adapty_ui_video_release().isEmpty();
        VideoElement videoElement = this.this$0;
        Object m29325L2 = c6548fC2.m29325L();
        if (m29325L2 == obj) {
            ExoPlayer createPlayer = VideoUtils.createPlayer(context);
            if (createPlayer != null) {
                createPlayer.setVolume(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                createPlayer.setRepeatMode((!videoElement.getLoop() || z) ? 0 : 2);
                createPlayer.addListener(new Player.Listener() { // from class: com.adapty.ui.internal.ui.element.VideoElement$toComposable$1$player$1$1$1
                    @Override // androidx.media3.common.Player.Listener
                    public void onPlaybackStateChanged(int i2) {
                        super.onPlaybackStateChanged(i2);
                        UtilsKt.log(AdaptyLogLevel.VERBOSE, new C2311xf8d5b13a(i2));
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public void onPlayerError(PlaybackException playbackException) {
                        AbstractC10379bz0.m10865q(playbackException, "error");
                        super.onPlayerError(playbackException);
                        UtilsKt.log(AdaptyLogLevel.ERROR, new VideoElement$toComposable$1$player$1$1$1$onPlayerError$1(playbackException));
                    }

                    @Override // androidx.media3.common.Player.Listener
                    public void onRenderedFirstFrame() {
                        VideoElement$toComposable$1.invoke$lambda$2(V31.this, true);
                        super.onRenderedFirstFrame();
                    }
                });
                m29325L2 = createPlayer;
            } else {
                m29325L2 = null;
            }
            c6548fC2.m29358j0(m29325L2);
        }
        ExoPlayer exoPlayer = (ExoPlayer) m29325L2;
        boolean m29349f = c6548fC2.m29349f(video3.getSource());
        Object m29325L3 = c6548fC2.m29325L();
        if (m29349f || m29325L3 == obj) {
            AdaptyUI.FlowConfiguration.Asset.Video.Source source = video3.getSource();
            if (source instanceof AdaptyUI.FlowConfiguration.Asset.Video.Source.Uri) {
                parse = ((AdaptyUI.FlowConfiguration.Asset.Video.Source.Uri) source).getUri();
            } else {
                if (!(source instanceof AdaptyUI.FlowConfiguration.Asset.Video.Source.AndroidAsset)) {
                    throw new NoWhenBranchMatchedException();
                }
                parse = Uri.parse("asset:///" + ((AdaptyUI.FlowConfiguration.Asset.Video.Source.AndroidAsset) source).getPath());
            }
            if (exoPlayer != null) {
                AbstractC10379bz0.m10864p(parse, "uri");
                exoPlayer.setMediaItem(VideoUtils.asMediaItem(parse));
            }
            if (exoPlayer != null) {
                exoPlayer.prepare();
            }
            c6548fC2.m29358j0(parse);
        }
        AbstractC0492HP.m3123e(null, new C23082(exoPlayer), c6548fC2, 6);
        AbstractC9028Gz0.m2877e(Ti2.f14964a, new C23093(exoPlayer), c6548fC2);
        c6548fC2.m29338Z(1656305703);
        if (!this.this$0.getActions$adapty_ui_video_release().isEmpty() && exoPlayer != null) {
            AbstractC9028Gz0.m2877e(exoPlayer, new C23104(exoPlayer, this.$dispatch, this.this$0, (NavigationEntry) c6548fC2.m29357j(CompositionLocalUtilsKt.getLocalScreenInstance()), z), c6548fC2);
        }
        c6548fC2.m29367p(false);
        Float ratio$adapty_ui_release = video3.getRatio$adapty_ui_release();
        c6548fC2.m29338Z(1656306593);
        if (ratio$adapty_ui_release != null) {
            m9424c = VideoElementKt.videoAspectLayout(this.$modifier, ratio$adapty_ui_release.floatValue(), this.this$0.getAspectRatio() != AspectRatio.FIT, (InterfaceC7869p7) c6548fC2.m29357j(AlignKt.getLocalContentAlignment()), (EnumC10270bJ0) c6548fC2.m29357j(AbstractC1277TC.f14557n));
        } else {
            m9424c = AbstractC1783b.m9424c(AbstractC1783b.m9425d(this.$modifier, 1.0f), 1.0f);
        }
        c6548fC2.m29367p(false);
        C0250Dn c0250Dn = C14046yV0.f61195f;
        Function1 function1 = this.$dispatch;
        VideoElement videoElement2 = this.this$0;
        InterfaceC12255nX0 m10735d = AbstractC1977bq.m10735d(false, c0250Dn);
        int hashCode = Long.hashCode(c6548fC2.f44763T);
        InterfaceC13119sn1 m29361l = c6548fC2.m29361l();
        InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC2, m9424c);
        InterfaceC1340UB.f15274S8.getClass();
        InterfaceC13254te0 interfaceC13254te0 = C1276TB.f14533b;
        c6548fC2.m29344c0();
        if (c6548fC2.f44762S) {
            c6548fC2.m29359k(interfaceC13254te0);
        } else {
            c6548fC2.m29364m0();
        }
        C90.m1074Z(c6548fC2, m10735d, C1276TB.f14537f);
        C90.m1074Z(c6548fC2, m29361l, C1276TB.f14536e);
        C0039Ab c0039Ab = C1276TB.f14538g;
        if (c6548fC2.f44762S || !AbstractC10379bz0.m10859k(c6548fC2.m29325L(), Integer.valueOf(hashCode))) {
            AbstractC0804Lz.m4602s(hashCode, c6548fC2, hashCode, c0039Ab);
        }
        C90.m1074Z(c6548fC2, m34941E, C1276TB.f14535d);
        C10713e11 c10713e11 = C10713e11.f43760a;
        AbstractC12602pe0.m33353b(new VideoElement$toComposable$1$5$1(videoElement2, exoPlayer), AbstractC1783b.m9424c(AbstractC1783b.m9425d(c10713e11, 1.0f), 1.0f), null, c6548fC2, 48, 4);
        if (!invoke$lambda$1(v31)) {
            boolean m29349f2 = c6548fC2.m29349f(resolve);
            Object m29325L4 = c6548fC2.m29325L();
            if (m29349f2 || m29325L4 == obj) {
                m29325L4 = new ImageElement(resolve.concat(VideoElement.VIDEO_PREVIEW_ASSET_SUFFIX), videoElement2.getAspectRatio(), videoElement2.getBaseProps());
                c6548fC2.m29358j0(m29325L4);
            }
            ImageElement imageElement = (ImageElement) m29325L4;
            imageElement.toComposable(function1, ModifierKt.fillWithBaseParams(c10713e11, imageElement, c6548fC2, 6)).invoke(c6548fC2, 0);
        }
        c6548fC2.m29367p(true);
    }
}
