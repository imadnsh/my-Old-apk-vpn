package androidx.media3.exoplayer;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.C1848C;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.Effect;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.image.ImageOutput;
import java.util.List;
import p000.AbstractC10968fd2;
import p000.C0552IM;
import p000.C10315bd2;
import p000.C11081gG1;
import p000.C1353UO;
import p000.C13940xp1;
import p000.C6626gP;
import p000.C7467jO;
import p000.C7801oN;
import p000.C7804oQ;
import p000.C7885pN;
import p000.C8499yP;
import p000.InterfaceC0601J7;
import p000.InterfaceC0943O7;
import p000.InterfaceC11861l32;
import p000.InterfaceC12749qY0;
import p000.InterfaceC13238tY0;
import p000.InterfaceC1376Ul;
import p000.InterfaceC13777wp1;
import p000.InterfaceC1384Ut;
import p000.InterfaceC8824De0;
import p000.T30;
import p000.TG1;
import p000.TP0;
import p000.U30;
import p000.Um2;
import p000.Vc2;
import p000.W30;
import p000.WG1;
import p000.WO1;
import p000.WP0;
import p000.WT1;
import p000.X30;
import p000.Y30;
import p000.Z30;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public interface ExoPlayer extends Player {

    @UnstableApi
    public static final long DEFAULT_DETACH_SURFACE_TIMEOUT_MS = 2000;

    @UnstableApi
    public static final long DEFAULT_RELEASE_TIMEOUT_MS = 500;

    @UnstableApi
    @Deprecated
    public interface AudioComponent {
        @Deprecated
        void clearAuxEffectInfo();

        @Deprecated
        AudioAttributes getAudioAttributes();

        @Deprecated
        int getAudioSessionId();

        @Deprecated
        boolean getSkipSilenceEnabled();

        @Deprecated
        float getVolume();

        @Deprecated
        void setAudioAttributes(AudioAttributes audioAttributes, boolean z);

        @Deprecated
        void setAudioSessionId(int i);

        @Deprecated
        void setAuxEffectInfo(AuxEffectInfo auxEffectInfo);

        @Deprecated
        void setSkipSilenceEnabled(boolean z);

        @Deprecated
        void setVolume(float f);
    }

    @UnstableApi
    public interface AudioOffloadListener {
        default void onOffloadedPlayback(boolean z) {
        }

        default void onSleepingForOffloadChanged(boolean z) {
        }
    }

    public static final class Builder {
        InterfaceC8824De0 analyticsCollectorFunction;
        AudioAttributes audioAttributes;
        InterfaceC11861l32 bandwidthMeterSupplier;
        boolean buildCalled;
        Clock clock;
        final Context context;
        long detachSurfaceTimeoutMs;
        boolean deviceVolumeControlEnabled;
        boolean dynamicSchedulingEnabled;
        long foregroundModeTimeoutMs;
        boolean handleAudioBecomingNoisy;
        boolean handleAudioFocus;
        TP0 livePlaybackSpeedControl;
        InterfaceC11861l32 loadControlSupplier;
        Looper looper;
        long maxSeekToPreviousPositionMs;
        InterfaceC11861l32 mediaSourceFactorySupplier;
        boolean pauseAtEndOfMediaItems;
        Looper playbackLooper;
        String playerName;
        int priority;
        PriorityTaskManager priorityTaskManager;
        long releaseTimeoutMs;
        InterfaceC11861l32 renderersFactorySupplier;
        long seekBackIncrementMs;
        long seekForwardIncrementMs;
        WO1 seekParameters;
        boolean skipSilenceEnabled;
        boolean suppressPlaybackOnUnsuitableOutput;
        InterfaceC11861l32 trackSelectorSupplier;
        boolean useLazyPreparation;
        boolean usePlatformDiagnostics;
        int videoChangeFrameRateStrategy;
        int videoScalingMode;
        int wakeMode;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public Builder(final android.content.Context r4) {
            /*
                r3 = this;
                V30 r0 = new V30
                r1 = 0
                r0.<init>()
                V30 r1 = new V30
                r2 = 1
                r1.<init>()
                r3.<init>(r4, r0, r1)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.ExoPlayer.Builder.<init>(android.content.Context):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ WG1 lambda$new$0(Context context) {
            return new C8499yP(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ InterfaceC12749qY0 lambda$new$1(Context context) {
            return new C6626gP(context, new C7467jO());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ AbstractC10968fd2 lambda$new$10(AbstractC10968fd2 abstractC10968fd2) {
            return abstractC10968fd2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ WP0 lambda$new$11(WP0 wp0) {
            return wp0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ InterfaceC1376Ul lambda$new$12(InterfaceC1376Ul interfaceC1376Ul) {
            return interfaceC1376Ul;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ InterfaceC0601J7 lambda$new$13(InterfaceC0601J7 interfaceC0601J7, Clock clock) {
            return interfaceC0601J7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ AbstractC10968fd2 lambda$new$14(Context context) {
            return new C7804oQ(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static InterfaceC1376Ul lambda$new$15(Context context) {
            C7885pN c7885pN;
            C11081gG1 c11081gG1 = C7885pN.f54763n;
            synchronized (C7885pN.class) {
                try {
                    if (C7885pN.f54769t == null) {
                        C7801oN c7801oN = new C7801oN(context);
                        C7885pN.f54769t = new C7885pN(c7801oN.f53948a, c7801oN.f53949b, c7801oN.f53950c, c7801oN.f53951d, c7801oN.f53952e);
                    }
                    c7885pN = C7885pN.f54769t;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c7885pN;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ WG1 lambda$new$2(WG1 wg1) {
            return wg1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ InterfaceC12749qY0 lambda$new$3(Context context) {
            return new C6626gP(context, new C7467jO());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ WG1 lambda$new$4(Context context) {
            return new C8499yP(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ InterfaceC12749qY0 lambda$new$5(InterfaceC12749qY0 interfaceC12749qY0) {
            return interfaceC12749qY0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ WG1 lambda$new$6(WG1 wg1) {
            return wg1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ InterfaceC12749qY0 lambda$new$7(InterfaceC12749qY0 interfaceC12749qY0) {
            return interfaceC12749qY0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ WG1 lambda$new$8(WG1 wg1) {
            return wg1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ InterfaceC12749qY0 lambda$new$9(InterfaceC12749qY0 interfaceC12749qY0) {
            return interfaceC12749qY0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ InterfaceC0601J7 lambda$setAnalyticsCollector$21(InterfaceC0601J7 interfaceC0601J7, Clock clock) {
            return interfaceC0601J7;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ InterfaceC1376Ul lambda$setBandwidthMeter$20(InterfaceC1376Ul interfaceC1376Ul) {
            return interfaceC1376Ul;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ WP0 lambda$setLoadControl$19(WP0 wp0) {
            return wp0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ InterfaceC12749qY0 lambda$setMediaSourceFactory$17(InterfaceC12749qY0 interfaceC12749qY0) {
            return interfaceC12749qY0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ WG1 lambda$setRenderersFactory$16(WG1 wg1) {
            return wg1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ AbstractC10968fd2 lambda$setTrackSelector$18(AbstractC10968fd2 abstractC10968fd2) {
            return abstractC10968fd2;
        }

        public ExoPlayer build() {
            Assertions.checkState(!this.buildCalled);
            this.buildCalled = true;
            return new ExoPlayerImpl(this, null);
        }

        public C1885o buildSimpleExoPlayer() {
            Assertions.checkState(!this.buildCalled);
            this.buildCalled = true;
            return new C1885o(this);
        }

        @UnstableApi
        public Builder experimentalSetDynamicSchedulingEnabled(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.dynamicSchedulingEnabled = z;
            return this;
        }

        @UnstableApi
        public Builder experimentalSetForegroundModeTimeoutMs(long j) {
            Assertions.checkState(!this.buildCalled);
            this.foregroundModeTimeoutMs = j;
            return this;
        }

        @UnstableApi
        public Builder setAnalyticsCollector(InterfaceC0601J7 interfaceC0601J7) {
            Assertions.checkState(!this.buildCalled);
            Assertions.checkNotNull(interfaceC0601J7);
            this.analyticsCollectorFunction = new U30(interfaceC0601J7, 0);
            return this;
        }

        public Builder setAudioAttributes(AudioAttributes audioAttributes, boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.audioAttributes = (AudioAttributes) Assertions.checkNotNull(audioAttributes);
            this.handleAudioFocus = z;
            return this;
        }

        @UnstableApi
        public Builder setBandwidthMeter(InterfaceC1376Ul interfaceC1376Ul) {
            Assertions.checkState(!this.buildCalled);
            Assertions.checkNotNull(interfaceC1376Ul);
            this.bandwidthMeterSupplier = new Y30(interfaceC1376Ul, 0);
            return this;
        }

        @UnstableApi
        public Builder setClock(Clock clock) {
            Assertions.checkState(!this.buildCalled);
            this.clock = clock;
            return this;
        }

        @UnstableApi
        public Builder setDetachSurfaceTimeoutMs(long j) {
            Assertions.checkState(!this.buildCalled);
            this.detachSurfaceTimeoutMs = j;
            return this;
        }

        @UnstableApi
        public Builder setDeviceVolumeControlEnabled(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.deviceVolumeControlEnabled = z;
            return this;
        }

        public Builder setHandleAudioBecomingNoisy(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.handleAudioBecomingNoisy = z;
            return this;
        }

        @UnstableApi
        public Builder setLivePlaybackSpeedControl(TP0 tp0) {
            Assertions.checkState(!this.buildCalled);
            this.livePlaybackSpeedControl = (TP0) Assertions.checkNotNull(tp0);
            return this;
        }

        @UnstableApi
        public Builder setLoadControl(WP0 wp0) {
            Assertions.checkState(!this.buildCalled);
            Assertions.checkNotNull(wp0);
            this.loadControlSupplier = new T30(wp0, 0);
            return this;
        }

        @UnstableApi
        public Builder setLooper(Looper looper) {
            Assertions.checkState(!this.buildCalled);
            Assertions.checkNotNull(looper);
            this.looper = looper;
            return this;
        }

        @UnstableApi
        public Builder setMaxSeekToPreviousPositionMs(long j) {
            Assertions.checkArgument(j >= 0);
            Assertions.checkState(!this.buildCalled);
            this.maxSeekToPreviousPositionMs = j;
            return this;
        }

        public Builder setMediaSourceFactory(InterfaceC12749qY0 interfaceC12749qY0) {
            Assertions.checkState(!this.buildCalled);
            Assertions.checkNotNull(interfaceC12749qY0);
            this.mediaSourceFactorySupplier = new X30(interfaceC12749qY0, 3);
            return this;
        }

        @UnstableApi
        public Builder setName(String str) {
            Assertions.checkState(!this.buildCalled);
            this.playerName = str;
            return this;
        }

        @UnstableApi
        public Builder setPauseAtEndOfMediaItems(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.pauseAtEndOfMediaItems = z;
            return this;
        }

        @UnstableApi
        public Builder setPlaybackLooper(Looper looper) {
            Assertions.checkState(!this.buildCalled);
            this.playbackLooper = looper;
            return this;
        }

        @UnstableApi
        public Builder setPriority(int i) {
            Assertions.checkState(!this.buildCalled);
            this.priority = i;
            return this;
        }

        @UnstableApi
        public Builder setPriorityTaskManager(PriorityTaskManager priorityTaskManager) {
            Assertions.checkState(!this.buildCalled);
            this.priorityTaskManager = priorityTaskManager;
            return this;
        }

        @UnstableApi
        public Builder setReleaseTimeoutMs(long j) {
            Assertions.checkState(!this.buildCalled);
            this.releaseTimeoutMs = j;
            return this;
        }

        @UnstableApi
        public Builder setRenderersFactory(WG1 wg1) {
            Assertions.checkState(!this.buildCalled);
            Assertions.checkNotNull(wg1);
            this.renderersFactorySupplier = new W30(wg1, 0);
            return this;
        }

        @UnstableApi
        public Builder setSeekBackIncrementMs(long j) {
            Assertions.checkArgument(j > 0);
            Assertions.checkState(!this.buildCalled);
            this.seekBackIncrementMs = j;
            return this;
        }

        @UnstableApi
        public Builder setSeekForwardIncrementMs(long j) {
            Assertions.checkArgument(j > 0);
            Assertions.checkState(!this.buildCalled);
            this.seekForwardIncrementMs = j;
            return this;
        }

        @UnstableApi
        public Builder setSeekParameters(WO1 wo1) {
            Assertions.checkState(!this.buildCalled);
            this.seekParameters = (WO1) Assertions.checkNotNull(wo1);
            return this;
        }

        @UnstableApi
        public Builder setSkipSilenceEnabled(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.skipSilenceEnabled = z;
            return this;
        }

        @UnstableApi
        public Builder setSuppressPlaybackOnUnsuitableOutput(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.suppressPlaybackOnUnsuitableOutput = z;
            return this;
        }

        @UnstableApi
        public Builder setTrackSelector(AbstractC10968fd2 abstractC10968fd2) {
            Assertions.checkState(!this.buildCalled);
            Assertions.checkNotNull(abstractC10968fd2);
            this.trackSelectorSupplier = new Z30(abstractC10968fd2, 1);
            return this;
        }

        @UnstableApi
        public Builder setUseLazyPreparation(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.useLazyPreparation = z;
            return this;
        }

        @UnstableApi
        public Builder setUsePlatformDiagnostics(boolean z) {
            Assertions.checkState(!this.buildCalled);
            this.usePlatformDiagnostics = z;
            return this;
        }

        @UnstableApi
        public Builder setVideoChangeFrameRateStrategy(int i) {
            Assertions.checkState(!this.buildCalled);
            this.videoChangeFrameRateStrategy = i;
            return this;
        }

        @UnstableApi
        public Builder setVideoScalingMode(int i) {
            Assertions.checkState(!this.buildCalled);
            this.videoScalingMode = i;
            return this;
        }

        public Builder setWakeMode(int i) {
            Assertions.checkState(!this.buildCalled);
            this.wakeMode = i;
            return this;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        @androidx.media3.common.util.UnstableApi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public Builder(final android.content.Context r4, p000.WG1 r5) {
            /*
                r3 = this;
                W30 r0 = new W30
                r1 = 2
                r0.<init>(r5, r1)
                V30 r1 = new V30
                r2 = 2
                r1.<init>()
                r3.<init>(r4, r0, r1)
                androidx.media3.common.util.Assertions.checkNotNull(r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.ExoPlayer.Builder.<init>(android.content.Context, WG1):void");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        @androidx.media3.common.util.UnstableApi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public Builder(final android.content.Context r4, p000.InterfaceC12749qY0 r5) {
            /*
                r3 = this;
                V30 r0 = new V30
                r1 = 5
                r0.<init>()
                X30 r1 = new X30
                r2 = 2
                r1.<init>(r5, r2)
                r3.<init>(r4, r0, r1)
                androidx.media3.common.util.Assertions.checkNotNull(r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.ExoPlayer.Builder.<init>(android.content.Context, qY0):void");
        }

        @UnstableApi
        public Builder(Context context, WG1 wg1, InterfaceC12749qY0 interfaceC12749qY0) {
            this(context, new W30(wg1, 1), new X30(interfaceC12749qY0, 0));
            Assertions.checkNotNull(wg1);
            Assertions.checkNotNull(interfaceC12749qY0);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        @androidx.media3.common.util.UnstableApi
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public Builder(android.content.Context r9, p000.WG1 r10, p000.InterfaceC12749qY0 r11, p000.AbstractC10968fd2 r12, p000.WP0 r13, p000.InterfaceC1376Ul r14, p000.InterfaceC0601J7 r15) {
            /*
                r8 = this;
                W30 r2 = new W30
                r0 = 3
                r2.<init>(r10, r0)
                X30 r3 = new X30
                r0 = 1
                r3.<init>(r11, r0)
                Z30 r4 = new Z30
                r0 = 0
                r4.<init>(r12, r0)
                T30 r5 = new T30
                r0 = 1
                r5.<init>(r13, r0)
                Y30 r6 = new Y30
                r13 = 1
                r6.<init>(r14, r13)
                U30 r7 = new U30
                r7.<init>(r15, r13)
                r0 = r8
                r1 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                androidx.media3.common.util.Assertions.checkNotNull(r10)
                androidx.media3.common.util.Assertions.checkNotNull(r11)
                androidx.media3.common.util.Assertions.checkNotNull(r12)
                androidx.media3.common.util.Assertions.checkNotNull(r14)
                androidx.media3.common.util.Assertions.checkNotNull(r15)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.ExoPlayer.Builder.<init>(android.content.Context, WG1, qY0, fd2, WP0, Ul, J7):void");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private Builder(final android.content.Context r9, p000.InterfaceC11861l32 r10, p000.InterfaceC11861l32 r11) {
            /*
                r8 = this;
                V30 r4 = new V30
                r0 = 3
                r4.<init>()
                yC r5 = new yC
                r0 = 2
                r5.<init>(r0)
                V30 r6 = new V30
                r0 = 4
                r6.<init>()
                Jr r7 = new Jr
                r0 = 7
                r7.<init>(r0)
                r0 = r8
                r1 = r9
                r2 = r10
                r3 = r11
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.ExoPlayer.Builder.<init>(android.content.Context, l32, l32):void");
        }

        private Builder(Context context, InterfaceC11861l32 interfaceC11861l32, InterfaceC11861l32 interfaceC11861l322, InterfaceC11861l32 interfaceC11861l323, InterfaceC11861l32 interfaceC11861l324, InterfaceC11861l32 interfaceC11861l325, InterfaceC8824De0 interfaceC8824De0) {
            this.context = (Context) Assertions.checkNotNull(context);
            this.renderersFactorySupplier = interfaceC11861l32;
            this.mediaSourceFactorySupplier = interfaceC11861l322;
            this.trackSelectorSupplier = interfaceC11861l323;
            this.loadControlSupplier = interfaceC11861l324;
            this.bandwidthMeterSupplier = interfaceC11861l325;
            this.analyticsCollectorFunction = interfaceC8824De0;
            this.looper = Util.getCurrentOrMainLooper();
            this.audioAttributes = AudioAttributes.DEFAULT;
            this.wakeMode = 0;
            this.videoScalingMode = 1;
            this.videoChangeFrameRateStrategy = 0;
            this.useLazyPreparation = true;
            this.seekParameters = WO1.f16931c;
            this.seekBackIncrementMs = C1848C.DEFAULT_SEEK_BACK_INCREMENT_MS;
            this.seekForwardIncrementMs = C1848C.DEFAULT_SEEK_FORWARD_INCREMENT_MS;
            this.maxSeekToPreviousPositionMs = C1848C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
            this.livePlaybackSpeedControl = new C1353UO(Util.msToUs(20L), Util.msToUs(500L));
            this.clock = Clock.DEFAULT;
            this.releaseTimeoutMs = 500L;
            this.detachSurfaceTimeoutMs = 2000L;
            this.usePlatformDiagnostics = true;
            this.playerName = "";
            this.priority = -1000;
        }
    }

    @UnstableApi
    @Deprecated
    public interface DeviceComponent {
        @Deprecated
        void decreaseDeviceVolume();

        @Deprecated
        DeviceInfo getDeviceInfo();

        @Deprecated
        int getDeviceVolume();

        @Deprecated
        void increaseDeviceVolume();

        @Deprecated
        boolean isDeviceMuted();

        @Deprecated
        void setDeviceMuted(boolean z);

        @Deprecated
        void setDeviceVolume(int i);
    }

    @UnstableApi
    public static class PreloadConfiguration {
        public static final PreloadConfiguration DEFAULT = new PreloadConfiguration(C1848C.TIME_UNSET);
        public final long targetPreloadDurationUs;

        public PreloadConfiguration(long j) {
            this.targetPreloadDurationUs = j;
        }
    }

    @UnstableApi
    @Deprecated
    public interface TextComponent {
        @Deprecated
        CueGroup getCurrentCues();
    }

    @UnstableApi
    @Deprecated
    public interface VideoComponent {
        @Deprecated
        void clearCameraMotionListener(InterfaceC1384Ut interfaceC1384Ut);

        @Deprecated
        void clearVideoFrameMetadataListener(Um2 um2);

        @Deprecated
        void clearVideoSurface();

        @Deprecated
        void clearVideoSurface(Surface surface);

        @Deprecated
        void clearVideoSurfaceHolder(SurfaceHolder surfaceHolder);

        @Deprecated
        void clearVideoSurfaceView(SurfaceView surfaceView);

        @Deprecated
        void clearVideoTextureView(TextureView textureView);

        @Deprecated
        int getVideoChangeFrameRateStrategy();

        @Deprecated
        int getVideoScalingMode();

        @Deprecated
        VideoSize getVideoSize();

        @Deprecated
        void setCameraMotionListener(InterfaceC1384Ut interfaceC1384Ut);

        @Deprecated
        void setVideoChangeFrameRateStrategy(int i);

        @Deprecated
        void setVideoFrameMetadataListener(Um2 um2);

        @Deprecated
        void setVideoScalingMode(int i);

        @Deprecated
        void setVideoSurface(Surface surface);

        @Deprecated
        void setVideoSurfaceHolder(SurfaceHolder surfaceHolder);

        @Deprecated
        void setVideoSurfaceView(SurfaceView surfaceView);

        @Deprecated
        void setVideoTextureView(TextureView textureView);
    }

    void addAnalyticsListener(InterfaceC0943O7 interfaceC0943O7);

    @UnstableApi
    void addAudioOffloadListener(AudioOffloadListener audioOffloadListener);

    @UnstableApi
    void addMediaSource(int i, InterfaceC13238tY0 interfaceC13238tY0);

    @UnstableApi
    void addMediaSource(InterfaceC13238tY0 interfaceC13238tY0);

    @UnstableApi
    void addMediaSources(int i, List<InterfaceC13238tY0> list);

    @UnstableApi
    void addMediaSources(List<InterfaceC13238tY0> list);

    @UnstableApi
    void clearAuxEffectInfo();

    @UnstableApi
    void clearCameraMotionListener(InterfaceC1384Ut interfaceC1384Ut);

    @UnstableApi
    void clearVideoFrameMetadataListener(Um2 um2);

    @UnstableApi
    C13940xp1 createMessage(InterfaceC13777wp1 interfaceC13777wp1);

    @UnstableApi
    InterfaceC0601J7 getAnalyticsCollector();

    @UnstableApi
    @Deprecated
    AudioComponent getAudioComponent();

    @UnstableApi
    C0552IM getAudioDecoderCounters();

    @UnstableApi
    Format getAudioFormat();

    @UnstableApi
    int getAudioSessionId();

    @UnstableApi
    Clock getClock();

    @UnstableApi
    @Deprecated
    Vc2 getCurrentTrackGroups();

    @UnstableApi
    @Deprecated
    C10315bd2 getCurrentTrackSelections();

    @UnstableApi
    @Deprecated
    DeviceComponent getDeviceComponent();

    @UnstableApi
    boolean getPauseAtEndOfMediaItems();

    @UnstableApi
    Looper getPlaybackLooper();

    @Override // androidx.media3.common.Player
    ExoPlaybackException getPlayerError();

    @UnstableApi
    PreloadConfiguration getPreloadConfiguration();

    @UnstableApi
    TG1 getRenderer(int i);

    @UnstableApi
    int getRendererCount();

    @UnstableApi
    int getRendererType(int i);

    @UnstableApi
    WO1 getSeekParameters();

    @UnstableApi
    boolean getSkipSilenceEnabled();

    @UnstableApi
    @Deprecated
    TextComponent getTextComponent();

    @UnstableApi
    AbstractC10968fd2 getTrackSelector();

    @UnstableApi
    int getVideoChangeFrameRateStrategy();

    @UnstableApi
    @Deprecated
    VideoComponent getVideoComponent();

    @UnstableApi
    C0552IM getVideoDecoderCounters();

    @UnstableApi
    Format getVideoFormat();

    @UnstableApi
    int getVideoScalingMode();

    @UnstableApi
    boolean isReleased();

    @UnstableApi
    boolean isSleepingForOffload();

    @UnstableApi
    boolean isTunnelingEnabled();

    @UnstableApi
    @Deprecated
    void prepare(InterfaceC13238tY0 interfaceC13238tY0);

    @UnstableApi
    @Deprecated
    void prepare(InterfaceC13238tY0 interfaceC13238tY0, boolean z, boolean z2);

    @Override // androidx.media3.common.Player
    void release();

    void removeAnalyticsListener(InterfaceC0943O7 interfaceC0943O7);

    @UnstableApi
    void removeAudioOffloadListener(AudioOffloadListener audioOffloadListener);

    @Override // androidx.media3.common.Player
    void replaceMediaItem(int i, MediaItem mediaItem);

    @Override // androidx.media3.common.Player
    void replaceMediaItems(int i, int i2, List<MediaItem> list);

    @UnstableApi
    void setAudioSessionId(int i);

    @UnstableApi
    void setAuxEffectInfo(AuxEffectInfo auxEffectInfo);

    @UnstableApi
    void setCameraMotionListener(InterfaceC1384Ut interfaceC1384Ut);

    @UnstableApi
    void setForegroundMode(boolean z);

    void setHandleAudioBecomingNoisy(boolean z);

    @UnstableApi
    void setImageOutput(ImageOutput imageOutput);

    @UnstableApi
    void setMediaSource(InterfaceC13238tY0 interfaceC13238tY0);

    @UnstableApi
    void setMediaSource(InterfaceC13238tY0 interfaceC13238tY0, long j);

    @UnstableApi
    void setMediaSource(InterfaceC13238tY0 interfaceC13238tY0, boolean z);

    @UnstableApi
    void setMediaSources(List<InterfaceC13238tY0> list);

    @UnstableApi
    void setMediaSources(List<InterfaceC13238tY0> list, int i, long j);

    @UnstableApi
    void setMediaSources(List<InterfaceC13238tY0> list, boolean z);

    @UnstableApi
    void setPauseAtEndOfMediaItems(boolean z);

    @UnstableApi
    void setPreferredAudioDevice(AudioDeviceInfo audioDeviceInfo);

    @UnstableApi
    void setPreloadConfiguration(PreloadConfiguration preloadConfiguration);

    @UnstableApi
    void setPriority(int i);

    @UnstableApi
    void setPriorityTaskManager(PriorityTaskManager priorityTaskManager);

    @UnstableApi
    void setSeekParameters(WO1 wo1);

    @UnstableApi
    void setShuffleOrder(WT1 wt1);

    @UnstableApi
    void setSkipSilenceEnabled(boolean z);

    @UnstableApi
    void setVideoChangeFrameRateStrategy(int i);

    @UnstableApi
    void setVideoEffects(List<Effect> list);

    @UnstableApi
    void setVideoFrameMetadataListener(Um2 um2);

    @UnstableApi
    void setVideoScalingMode(int i);

    void setWakeMode(int i);
}
