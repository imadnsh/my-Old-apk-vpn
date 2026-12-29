package androidx.media3.exoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackSession;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.AuxEffectInfo;
import androidx.media3.common.BasePlayer;
import androidx.media3.common.C1848C;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.Effect;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Format;
import androidx.media3.common.IllegalSeekPositionException;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoFrameProcessor;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.Cue;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.ExoPlayerImplInternal;
import androidx.media3.exoplayer.image.ImageOutput;
import com.ironsource.C5126m4;
import com.ironsource.C5211o4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import p000.AbstractC0578Im;
import p000.AbstractC10623dW0;
import p000.AbstractC10968fd2;
import p000.AbstractC1151RE;
import p000.AbstractC12315ns0;
import p000.C0552IM;
import p000.C0762LM;
import p000.C0852Mj;
import p000.C0877N7;
import p000.C10315bd2;
import p000.C11081gG1;
import p000.C11131gd2;
import p000.C11366i12;
import p000.C1159RM;
import p000.C11606jY1;
import p000.C11663js0;
import p000.C11768kY0;
import p000.C1224SM;
import p000.C12253nW0;
import p000.C1249Sl;
import p000.C12732qP1;
import p000.C12912rY0;
import p000.C13451up1;
import p000.C13940xp1;
import p000.C1483WM;
import p000.C1507Wj;
import p000.C6627gQ;
import p000.C6693hQ;
import p000.C6758iQ;
import p000.C7469jQ;
import p000.C7623lf;
import p000.C7647m;
import p000.C7804oQ;
import p000.C7885pN;
import p000.C8499yP;
import p000.C8588zj;
import p000.C8901Ep1;
import p000.C9089Ib2;
import p000.C9979Yo1;
import p000.EY0;
import p000.InterfaceC0601J7;
import p000.InterfaceC0787Lj;
import p000.InterfaceC0943O7;
import p000.InterfaceC10558d40;
import p000.InterfaceC10835en2;
import p000.InterfaceC11203h12;
import p000.InterfaceC11443iY1;
import p000.InterfaceC11688k01;
import p000.InterfaceC12368o92;
import p000.InterfaceC12749qY0;
import p000.InterfaceC13238tY0;
import p000.InterfaceC1376Ul;
import p000.InterfaceC13777wp1;
import p000.InterfaceC1384Ut;
import p000.InterfaceC14052yY0;
import p000.InterfaceC1440Vj;
import p000.InterfaceC8523yj;
import p000.Ow2;
import p000.RunnableC7512k5;
import p000.TG1;
import p000.Tm2;
import p000.Um2;
import p000.VG1;
import p000.VT1;
import p000.Vc2;
import p000.Vq2;
import p000.WG1;
import p000.WO1;
import p000.WP0;
import p000.WT1;
import p000.Zs2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class ExoPlayerImpl extends BasePlayer implements ExoPlayer, ExoPlayer.AudioComponent, ExoPlayer.VideoComponent, ExoPlayer.TextComponent, ExoPlayer.DeviceComponent {
    private static final String TAG = "ExoPlayerImpl";
    private final InterfaceC0601J7 analyticsCollector;
    private final Context applicationContext;
    private final Looper applicationLooper;
    private AudioAttributes audioAttributes;
    private final C8588zj audioBecomingNoisyManager;
    private C0552IM audioDecoderCounters;
    private final C0852Mj audioFocusManager;
    private Format audioFormat;
    private AudioManager audioManager;
    private final CopyOnWriteArraySet<ExoPlayer.AudioOffloadListener> audioOffloadListeners;
    private int audioSessionId;
    private Player.Commands availableCommands;
    private final InterfaceC1376Ul bandwidthMeter;
    private InterfaceC1384Ut cameraMotionListener;
    private final Clock clock;
    private final ComponentListener componentListener;
    private final ConditionVariable constructorFinished;
    private CueGroup currentCueGroup;
    private final long detachSurfaceTimeoutMs;
    private DeviceInfo deviceInfo;
    final C11131gd2 emptyTrackSelectorResult;
    private boolean foregroundMode;
    private final FrameMetadataListener frameMetadataListener;
    private boolean hasNotifiedFullWrongThreadWarning;
    private final ExoPlayerImplInternal internalPlayer;
    private boolean isPriorityTaskManagerRegistered;
    private AudioTrack keepSessionIdAudioTrack;
    private final ListenerSet<Player.Listener> listeners;
    private int maskingPeriodIndex;
    private int maskingWindowIndex;
    private long maskingWindowPositionMs;
    private final long maxSeekToPreviousPositionMs;
    private MediaMetadata mediaMetadata;
    private final InterfaceC12749qY0 mediaSourceFactory;
    private final List<MediaSourceHolderSnapshot> mediaSourceHolderSnapshots;
    private Surface ownedSurface;
    private boolean pauseAtEndOfMediaItems;
    private boolean pendingDiscontinuity;
    private int pendingDiscontinuityReason;
    private int pendingOperationAcks;
    private final Timeline.Period period;
    final Player.Commands permanentAvailableCommands;
    private C9979Yo1 playbackInfo;
    private final HandlerWrapper playbackInfoUpdateHandler;
    private final ExoPlayerImplInternal.PlaybackInfoUpdateListener playbackInfoUpdateListener;
    private boolean playerReleased;
    private MediaMetadata playlistMetadata;
    private ExoPlayer.PreloadConfiguration preloadConfiguration;
    private int priority;
    private PriorityTaskManager priorityTaskManager;
    private final TG1[] renderers;
    private int repeatMode;
    private final long seekBackIncrementMs;
    private final long seekForwardIncrementMs;
    private WO1 seekParameters;
    private boolean shuffleModeEnabled;
    private WT1 shuffleOrder;
    private boolean skipSilenceEnabled;
    private C11606jY1 sphericalGLSurfaceView;
    private MediaMetadata staticAndDynamicMediaMetadata;
    private final C11366i12 streamVolumeManager;
    private final boolean suppressPlaybackOnUnsuitableOutput;
    private SurfaceHolder surfaceHolder;
    private boolean surfaceHolderSurfaceIsVideoOutput;
    private Size surfaceSize;
    private TextureView textureView;
    private boolean throwsWhenUsingWrongThread;
    private final AbstractC10968fd2 trackSelector;
    private final boolean useLazyPreparation;
    private int videoChangeFrameRateStrategy;
    private C0552IM videoDecoderCounters;
    private Format videoFormat;
    private Um2 videoFrameMetadataListener;
    private Object videoOutput;
    private int videoScalingMode;
    private VideoSize videoSize;
    private float volume;
    private final Vq2 wakeLockManager;
    private final Zs2 wifiLockManager;
    private final Player wrappingPlayer;

    public static final class Api23 {
        private Api23() {
        }

        public static boolean isSuitableAudioOutputPresentInAudioDeviceInfoList(Context context, AudioDeviceInfo[] audioDeviceInfoArr) {
            if (!Util.isWear(context)) {
                return true;
            }
            for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 5 || audioDeviceInfo.getType() == 6 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                    return true;
                }
                int i = Util.SDK_INT;
                if (i >= 26 && audioDeviceInfo.getType() == 22) {
                    return true;
                }
                if (i >= 28 && audioDeviceInfo.getType() == 23) {
                    return true;
                }
                if (i >= 31 && (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 27)) {
                    return true;
                }
                if (i >= 33 && audioDeviceInfo.getType() == 30) {
                    return true;
                }
            }
            return false;
        }

        public static void registerAudioDeviceCallback(AudioManager audioManager, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            audioManager.registerAudioDeviceCallback(audioDeviceCallback, handler);
        }
    }

    public static final class Api31 {
        private Api31() {
        }

        public static C13451up1 registerMediaMetricsListener(Context context, ExoPlayerImpl exoPlayerImpl, boolean z, String str) {
            PlaybackSession createPlaybackSession;
            C11768kY0 c11768kY0;
            LogSessionId sessionId;
            LogSessionId logSessionId;
            MediaMetricsManager m6300p = AbstractC1151RE.m6300p(context.getSystemService("media_metrics"));
            if (m6300p == null) {
                c11768kY0 = null;
            } else {
                createPlaybackSession = m6300p.createPlaybackSession();
                c11768kY0 = new C11768kY0(context, createPlaybackSession);
            }
            if (c11768kY0 == null) {
                Log.m10132w(ExoPlayerImpl.TAG, "MediaMetricsService unavailable.");
                logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
                return new C13451up1(logSessionId, str);
            }
            if (z) {
                exoPlayerImpl.addAnalyticsListener(c11768kY0);
            }
            sessionId = c11768kY0.f50952c.getSessionId();
            return new C13451up1(sessionId, str);
        }
    }

    public final class ComponentListener implements InterfaceC10835en2, InterfaceC1440Vj, InterfaceC12368o92, InterfaceC11688k01, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, InterfaceC11443iY1, InterfaceC0787Lj, InterfaceC8523yj, InterfaceC11203h12, ExoPlayer.AudioOffloadListener {
        private ComponentListener() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onMetadata$4(Player.Listener listener) {
            listener.onMediaMetadataChanged(ExoPlayerImpl.this.mediaMetadata);
        }

        @Override // p000.InterfaceC0787Lj
        public void executePlayerCommand(int i) {
            ExoPlayerImpl.this.updatePlayWhenReady(ExoPlayerImpl.this.getPlayWhenReady(), i, ExoPlayerImpl.getPlayWhenReadyChangeReason(i));
        }

        @Override // p000.InterfaceC8523yj
        public void onAudioBecomingNoisy() {
            ExoPlayerImpl.this.updatePlayWhenReady(false, -1, 3);
        }

        @Override // p000.InterfaceC1440Vj
        public void onAudioCodecError(Exception exc) {
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            c1483wm.m7909k(c1483wm.m7908h(), IronSourceError.ERROR_RV_LOAD_SUCCESS_WRONG_AUCTION_ID, new C1224SM(6));
        }

        @Override // p000.InterfaceC1440Vj
        public void onAudioDecoderInitialized(String str, long j, long j2) {
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            c1483wm.m7909k(c1483wm.m7908h(), 1008, new C1159RM(14));
        }

        @Override // p000.InterfaceC1440Vj
        public void onAudioDecoderReleased(String str) {
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            c1483wm.m7909k(c1483wm.m7908h(), 1012, new C1159RM(0));
        }

        @Override // p000.InterfaceC1440Vj
        public void onAudioDisabled(C0552IM c0552im) {
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            c1483wm.m7909k(c1483wm.m7905c(c1483wm.f16870d.f16220e), C5211o4.f36846i, new C1159RM(23));
            ExoPlayerImpl.this.audioFormat = null;
            ExoPlayerImpl.this.audioDecoderCounters = null;
        }

        @Override // p000.InterfaceC1440Vj
        public void onAudioEnabled(C0552IM c0552im) {
            ExoPlayerImpl.this.audioDecoderCounters = c0552im;
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            c1483wm.m7909k(c1483wm.m7908h(), 1007, new C1224SM(25));
        }

        @Override // p000.InterfaceC1440Vj
        public void onAudioInputFormatChanged(Format format, C0762LM c0762lm) {
            ExoPlayerImpl.this.audioFormat = format;
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            c1483wm.m7909k(c1483wm.m7908h(), 1009, new C1224SM(2));
        }

        @Override // p000.InterfaceC1440Vj
        public void onAudioPositionAdvancing(long j) {
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            c1483wm.m7909k(c1483wm.m7908h(), 1010, new C1159RM(12));
        }

        @Override // p000.InterfaceC1440Vj
        public void onAudioSinkError(Exception exc) {
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            c1483wm.m7909k(c1483wm.m7908h(), C5211o4.f36847j, new C1224SM(9));
        }

        @Override // p000.InterfaceC1440Vj
        public void onAudioTrackInitialized(C1507Wj c1507Wj) {
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            c1483wm.m7909k(c1483wm.m7908h(), IronSourceError.ERROR_RV_LOAD_FAIL_WRONG_AUCTION_ID, new C1159RM(28));
        }

        @Override // p000.InterfaceC1440Vj
        public void onAudioTrackReleased(C1507Wj c1507Wj) {
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            c1483wm.m7909k(c1483wm.m7908h(), IronSourceError.ERROR_RV_INIT_FAILED_TIMEOUT, new C1224SM(8));
        }

        @Override // p000.InterfaceC1440Vj
        public void onAudioUnderrun(int i, long j, long j2) {
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            c1483wm.m7909k(c1483wm.m7908h(), 1011, new C1159RM(7));
        }

        @Override // p000.InterfaceC12368o92
        public void onCues(List<Cue> list) {
            ExoPlayerImpl.this.listeners.sendEvent(27, new C1872b(list, 6));
        }

        @Override // p000.InterfaceC10835en2
        public void onDroppedFrames(int i, long j) {
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            c1483wm.m7909k(c1483wm.m7905c(c1483wm.f16870d.f16220e), 1018, new C1159RM(17));
        }

        @Override // p000.InterfaceC11688k01
        public void onMetadata(Metadata metadata) {
            ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
            exoPlayerImpl.staticAndDynamicMediaMetadata = exoPlayerImpl.staticAndDynamicMediaMetadata.buildUpon().populateFromMetadata(metadata).build();
            MediaMetadata buildUpdatedMediaMetadata = ExoPlayerImpl.this.buildUpdatedMediaMetadata();
            if (!buildUpdatedMediaMetadata.equals(ExoPlayerImpl.this.mediaMetadata)) {
                ExoPlayerImpl.this.mediaMetadata = buildUpdatedMediaMetadata;
                ExoPlayerImpl.this.listeners.queueEvent(14, new C1872b(this, 4));
            }
            ExoPlayerImpl.this.listeners.queueEvent(28, new C1872b(metadata, 5));
            ExoPlayerImpl.this.listeners.flushEvents();
        }

        @Override // p000.InterfaceC10835en2
        public void onRenderedFirstFrame(Object obj, long j) {
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            C0877N7 m7908h = c1483wm.m7908h();
            c1483wm.m7909k(m7908h, 26, new C7647m(m7908h, obj, j));
            if (ExoPlayerImpl.this.videoOutput == obj) {
                ExoPlayerImpl.this.listeners.sendEvent(26, new C12732qP1(4));
            }
        }

        @Override // p000.InterfaceC1440Vj
        public void onSkipSilenceEnabledChanged(boolean z) {
            if (ExoPlayerImpl.this.skipSilenceEnabled == z) {
                return;
            }
            ExoPlayerImpl.this.skipSilenceEnabled = z;
            ExoPlayerImpl.this.listeners.sendEvent(23, new C1874d(z, 2));
        }

        @Override // androidx.media3.exoplayer.ExoPlayer.AudioOffloadListener
        public void onSleepingForOffloadChanged(boolean z) {
            ExoPlayerImpl.this.updateWakeAndWifiLock();
        }

        @Override // p000.InterfaceC11203h12
        public void onStreamTypeChanged(int i) {
            DeviceInfo createDeviceInfo = ExoPlayerImpl.createDeviceInfo(ExoPlayerImpl.this.streamVolumeManager);
            if (createDeviceInfo.equals(ExoPlayerImpl.this.deviceInfo)) {
                return;
            }
            ExoPlayerImpl.this.deviceInfo = createDeviceInfo;
            ExoPlayerImpl.this.listeners.sendEvent(29, new C1872b(createDeviceInfo, 8));
        }

        @Override // p000.InterfaceC11203h12
        public void onStreamVolumeChanged(final int i, final boolean z) {
            ExoPlayerImpl.this.listeners.sendEvent(30, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.l
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onDeviceVolumeChanged(i, z);
                }
            });
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            ExoPlayerImpl.this.setSurfaceTextureInternal(surfaceTexture);
            ExoPlayerImpl.this.maybeNotifySurfaceSizeChanged(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            ExoPlayerImpl.this.setVideoOutputInternal(null);
            ExoPlayerImpl.this.maybeNotifySurfaceSizeChanged(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            ExoPlayerImpl.this.maybeNotifySurfaceSizeChanged(i, i2);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // p000.InterfaceC10835en2
        public void onVideoCodecError(Exception exc) {
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            c1483wm.m7909k(c1483wm.m7908h(), IronSourceError.ERROR_RV_LOAD_FAIL_UNEXPECTED, new C1159RM(6));
        }

        @Override // p000.InterfaceC10835en2
        public void onVideoDecoderInitialized(String str, long j, long j2) {
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            c1483wm.m7909k(c1483wm.m7908h(), C5211o4.f36849l, new C1224SM(7));
        }

        @Override // p000.InterfaceC10835en2
        public void onVideoDecoderReleased(String str) {
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            c1483wm.m7909k(c1483wm.m7908h(), 1019, new C1159RM(16));
        }

        @Override // p000.InterfaceC10835en2
        public void onVideoDisabled(C0552IM c0552im) {
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            C0877N7 m7905c = c1483wm.m7905c(c1483wm.f16870d.f16220e);
            c1483wm.m7909k(m7905c, 1020, new C7647m(m7905c, (Object) c0552im, 14));
            ExoPlayerImpl.this.videoFormat = null;
            ExoPlayerImpl.this.videoDecoderCounters = null;
        }

        @Override // p000.InterfaceC10835en2
        public void onVideoEnabled(C0552IM c0552im) {
            ExoPlayerImpl.this.videoDecoderCounters = c0552im;
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            c1483wm.m7909k(c1483wm.m7908h(), 1015, new C1224SM(3));
        }

        @Override // p000.InterfaceC10835en2
        public void onVideoFrameProcessingOffset(long j, int i) {
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            c1483wm.m7909k(c1483wm.m7905c(c1483wm.f16870d.f16220e), IronSourceError.ERROR_RV_EMPTY_DEFAULT_PLACEMENT, new C1159RM(22));
        }

        @Override // p000.InterfaceC10835en2
        public void onVideoInputFormatChanged(Format format, C0762LM c0762lm) {
            ExoPlayerImpl.this.videoFormat = format;
            C1483WM c1483wm = (C1483WM) ExoPlayerImpl.this.analyticsCollector;
            c1483wm.m7909k(c1483wm.m7908h(), 1017, new C1159RM(26));
        }

        @Override // p000.InterfaceC10835en2
        public void onVideoSizeChanged(VideoSize videoSize) {
            ExoPlayerImpl.this.videoSize = videoSize;
            ExoPlayerImpl.this.listeners.sendEvent(25, new C1872b(videoSize, 7));
        }

        @Override // p000.InterfaceC11443iY1
        public void onVideoSurfaceCreated(Surface surface) {
            ExoPlayerImpl.this.setVideoOutputInternal(surface);
        }

        @Override // p000.InterfaceC11443iY1
        public void onVideoSurfaceDestroyed(Surface surface) {
            ExoPlayerImpl.this.setVideoOutputInternal(null);
        }

        @Override // p000.InterfaceC0787Lj
        public void setVolumeMultiplier(float f) {
            ExoPlayerImpl.this.sendVolumeToRenderers();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            ExoPlayerImpl.this.maybeNotifySurfaceSizeChanged(i2, i3);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (ExoPlayerImpl.this.surfaceHolderSurfaceIsVideoOutput) {
                ExoPlayerImpl.this.setVideoOutputInternal(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (ExoPlayerImpl.this.surfaceHolderSurfaceIsVideoOutput) {
                ExoPlayerImpl.this.setVideoOutputInternal(null);
            }
            ExoPlayerImpl.this.maybeNotifySurfaceSizeChanged(0, 0);
        }

        @Override // p000.InterfaceC12368o92
        public void onCues(CueGroup cueGroup) {
            ExoPlayerImpl.this.currentCueGroup = cueGroup;
            ExoPlayerImpl.this.listeners.sendEvent(27, new C1872b(cueGroup, 3));
        }
    }

    public static final class FrameMetadataListener implements Um2, InterfaceC1384Ut, InterfaceC13777wp1 {
        public static final int MSG_SET_CAMERA_MOTION_LISTENER = 8;
        public static final int MSG_SET_SPHERICAL_SURFACE_VIEW = 10000;
        public static final int MSG_SET_VIDEO_FRAME_METADATA_LISTENER = 7;
        private InterfaceC1384Ut cameraMotionListener;
        private InterfaceC1384Ut internalCameraMotionListener;
        private Um2 internalVideoFrameMetadataListener;
        private Um2 videoFrameMetadataListener;

        private FrameMetadataListener() {
        }

        @Override // p000.InterfaceC13777wp1
        public void handleMessage(int i, Object obj) {
            if (i == 7) {
                this.videoFrameMetadataListener = (Um2) obj;
                return;
            }
            if (i == 8) {
                this.cameraMotionListener = (InterfaceC1384Ut) obj;
                return;
            }
            if (i != 10000) {
                return;
            }
            C11606jY1 c11606jY1 = (C11606jY1) obj;
            if (c11606jY1 == null) {
                this.internalVideoFrameMetadataListener = null;
                this.internalCameraMotionListener = null;
            } else {
                this.internalVideoFrameMetadataListener = c11606jY1.getVideoFrameMetadataListener();
                this.internalCameraMotionListener = c11606jY1.getCameraMotionListener();
            }
        }

        @Override // p000.InterfaceC1384Ut
        public void onCameraMotion(long j, float[] fArr) {
            InterfaceC1384Ut interfaceC1384Ut = this.internalCameraMotionListener;
            if (interfaceC1384Ut != null) {
                interfaceC1384Ut.onCameraMotion(j, fArr);
            }
            InterfaceC1384Ut interfaceC1384Ut2 = this.cameraMotionListener;
            if (interfaceC1384Ut2 != null) {
                interfaceC1384Ut2.onCameraMotion(j, fArr);
            }
        }

        @Override // p000.InterfaceC1384Ut
        public void onCameraMotionReset() {
            InterfaceC1384Ut interfaceC1384Ut = this.internalCameraMotionListener;
            if (interfaceC1384Ut != null) {
                interfaceC1384Ut.onCameraMotionReset();
            }
            InterfaceC1384Ut interfaceC1384Ut2 = this.cameraMotionListener;
            if (interfaceC1384Ut2 != null) {
                interfaceC1384Ut2.onCameraMotionReset();
            }
        }

        @Override // p000.Um2
        public void onVideoFrameAboutToBeRendered(long j, long j2, Format format, MediaFormat mediaFormat) {
            long j3;
            long j4;
            Format format2;
            MediaFormat mediaFormat2;
            Um2 um2 = this.internalVideoFrameMetadataListener;
            if (um2 != null) {
                um2.onVideoFrameAboutToBeRendered(j, j2, format, mediaFormat);
                mediaFormat2 = mediaFormat;
                format2 = format;
                j4 = j2;
                j3 = j;
            } else {
                j3 = j;
                j4 = j2;
                format2 = format;
                mediaFormat2 = mediaFormat;
            }
            Um2 um22 = this.videoFrameMetadataListener;
            if (um22 != null) {
                um22.onVideoFrameAboutToBeRendered(j3, j4, format2, mediaFormat2);
            }
        }
    }

    public static final class MediaSourceHolderSnapshot implements InterfaceC14052yY0 {
        private final InterfaceC13238tY0 mediaSource;
        private Timeline timeline;
        private final Object uid;

        public MediaSourceHolderSnapshot(Object obj, C12253nW0 c12253nW0) {
            this.uid = obj;
            this.mediaSource = c12253nW0;
            this.timeline = c12253nW0.f53272o;
        }

        @Override // p000.InterfaceC14052yY0
        public Timeline getTimeline() {
            return this.timeline;
        }

        @Override // p000.InterfaceC14052yY0
        public Object getUid() {
            return this.uid;
        }

        public void updateTimeline(Timeline timeline) {
            this.timeline = timeline;
        }
    }

    public final class NoSuitableOutputPlaybackSuppressionAudioDeviceCallback extends AudioDeviceCallback {
        private NoSuitableOutputPlaybackSuppressionAudioDeviceCallback() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (ExoPlayerImpl.this.hasSupportedAudioOutput() && ExoPlayerImpl.this.playbackInfo.f18838n == 3) {
                ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
                exoPlayerImpl.updatePlaybackInfoForPlayWhenReadyAndSuppressionReasonStates(exoPlayerImpl.playbackInfo.f18836l, 1, 0);
            }
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (ExoPlayerImpl.this.hasSupportedAudioOutput()) {
                return;
            }
            ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
            exoPlayerImpl.updatePlaybackInfoForPlayWhenReadyAndSuppressionReasonStates(exoPlayerImpl.playbackInfo.f18836l, 1, 3);
        }
    }

    static {
        MediaLibraryInfo.registerModule("media3.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public ExoPlayerImpl(ExoPlayer.Builder builder, Player player) {
        ConditionVariable conditionVariable = new ConditionVariable();
        this.constructorFinished = conditionVariable;
        try {
            Log.m10130i(TAG, "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + Util.DEVICE_DEBUG_INFO + C5126m4.j.f36039e);
            Context applicationContext = builder.context.getApplicationContext();
            this.applicationContext = applicationContext;
            InterfaceC0601J7 interfaceC0601J7 = (InterfaceC0601J7) builder.analyticsCollectorFunction.apply(builder.clock);
            this.analyticsCollector = interfaceC0601J7;
            this.priority = builder.priority;
            this.priorityTaskManager = builder.priorityTaskManager;
            this.audioAttributes = builder.audioAttributes;
            this.videoScalingMode = builder.videoScalingMode;
            this.videoChangeFrameRateStrategy = builder.videoChangeFrameRateStrategy;
            this.skipSilenceEnabled = builder.skipSilenceEnabled;
            this.detachSurfaceTimeoutMs = builder.detachSurfaceTimeoutMs;
            ComponentListener componentListener = new ComponentListener();
            this.componentListener = componentListener;
            FrameMetadataListener frameMetadataListener = new FrameMetadataListener();
            this.frameMetadataListener = frameMetadataListener;
            Handler handler = new Handler(builder.looper);
            TG1[] m36081a = ((C8499yP) ((WG1) builder.renderersFactorySupplier.get())).m36081a(handler, componentListener, componentListener, componentListener, componentListener);
            this.renderers = m36081a;
            Assertions.checkState(m36081a.length > 0);
            AbstractC10968fd2 abstractC10968fd2 = (AbstractC10968fd2) builder.trackSelectorSupplier.get();
            this.trackSelector = abstractC10968fd2;
            this.mediaSourceFactory = (InterfaceC12749qY0) builder.mediaSourceFactorySupplier.get();
            InterfaceC1376Ul interfaceC1376Ul = (InterfaceC1376Ul) builder.bandwidthMeterSupplier.get();
            this.bandwidthMeter = interfaceC1376Ul;
            this.useLazyPreparation = builder.useLazyPreparation;
            this.seekParameters = builder.seekParameters;
            this.seekBackIncrementMs = builder.seekBackIncrementMs;
            this.seekForwardIncrementMs = builder.seekForwardIncrementMs;
            this.maxSeekToPreviousPositionMs = builder.maxSeekToPreviousPositionMs;
            this.pauseAtEndOfMediaItems = builder.pauseAtEndOfMediaItems;
            Looper looper = builder.looper;
            this.applicationLooper = looper;
            Clock clock = builder.clock;
            this.clock = clock;
            Player player2 = player == null ? this : player;
            this.wrappingPlayer = player2;
            boolean z = builder.suppressPlaybackOnUnsuitableOutput;
            this.suppressPlaybackOnUnsuitableOutput = z;
            this.listeners = new ListenerSet<>(looper, clock, new C1880j(this, 1));
            this.audioOffloadListeners = new CopyOnWriteArraySet<>();
            this.mediaSourceHolderSnapshots = new ArrayList();
            this.shuffleOrder = new VT1();
            this.preloadConfiguration = ExoPlayer.PreloadConfiguration.DEFAULT;
            C11131gd2 c11131gd2 = new C11131gd2(new VG1[m36081a.length], new InterfaceC10558d40[m36081a.length], Tracks.EMPTY, null);
            this.emptyTrackSelectorResult = c11131gd2;
            this.period = new Timeline.Period();
            Player.Commands.Builder addAll = new Player.Commands.Builder().addAll(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32);
            abstractC10968fd2.getClass();
            Player.Commands build = addAll.addIf(29, true).addIf(23, builder.deviceVolumeControlEnabled).addIf(25, builder.deviceVolumeControlEnabled).addIf(33, builder.deviceVolumeControlEnabled).addIf(26, builder.deviceVolumeControlEnabled).addIf(34, builder.deviceVolumeControlEnabled).build();
            this.permanentAvailableCommands = build;
            this.availableCommands = new Player.Commands.Builder().addAll(build).add(4).add(10).build();
            this.playbackInfoUpdateHandler = clock.createHandler(looper, null);
            C1880j c1880j = new C1880j(this, 2);
            this.playbackInfoUpdateListener = c1880j;
            this.playbackInfo = C9979Yo1.m8683i(c11131gd2);
            ((C1483WM) interfaceC0601J7).m7910m(player2, looper);
            int i = Util.SDK_INT;
            ExoPlayerImplInternal exoPlayerImplInternal = new ExoPlayerImplInternal(m36081a, abstractC10968fd2, c11131gd2, (WP0) builder.loadControlSupplier.get(), interfaceC1376Ul, this.repeatMode, this.shuffleModeEnabled, interfaceC0601J7, this.seekParameters, builder.livePlaybackSpeedControl, builder.releaseTimeoutMs, this.pauseAtEndOfMediaItems, builder.dynamicSchedulingEnabled, looper, clock, c1880j, i < 31 ? new C13451up1(builder.playerName) : Api31.registerMediaMetricsListener(applicationContext, this, builder.usePlatformDiagnostics, builder.playerName), builder.playbackLooper, this.preloadConfiguration);
            this.internalPlayer = exoPlayerImplInternal;
            this.volume = 1.0f;
            this.repeatMode = 0;
            MediaMetadata mediaMetadata = MediaMetadata.EMPTY;
            this.mediaMetadata = mediaMetadata;
            this.playlistMetadata = mediaMetadata;
            this.staticAndDynamicMediaMetadata = mediaMetadata;
            this.maskingWindowIndex = -1;
            if (i < 21) {
                this.audioSessionId = initializeKeepSessionIdAudioTrack(0);
            } else {
                this.audioSessionId = Util.generateAudioSessionIdV21(applicationContext);
            }
            this.currentCueGroup = CueGroup.EMPTY_TIME_ZERO;
            this.throwsWhenUsingWrongThread = true;
            addListener(interfaceC0601J7);
            Handler handler2 = new Handler(looper);
            C7885pN c7885pN = (C7885pN) interfaceC1376Ul;
            c7885pN.getClass();
            Assertions.checkNotNull(handler2);
            Assertions.checkNotNull(interfaceC0601J7);
            Ow2 ow2 = c7885pN.f54771b;
            ow2.getClass();
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ow2.f11278a;
            Assertions.checkNotNull(handler2);
            Assertions.checkNotNull(interfaceC0601J7);
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C1249Sl c1249Sl = (C1249Sl) it.next();
                if (c1249Sl.f14110b == interfaceC0601J7) {
                    c1249Sl.f14111c = true;
                    copyOnWriteArrayList.remove(c1249Sl);
                }
            }
            copyOnWriteArrayList.add(new C1249Sl(handler2, interfaceC0601J7));
            addAudioOffloadListener(componentListener);
            long j = builder.foregroundModeTimeoutMs;
            if (j > 0) {
                exoPlayerImplInternal.experimentalSetForegroundModeTimeoutMs(j);
            }
            C8588zj c8588zj = new C8588zj(builder.context, handler, componentListener);
            this.audioBecomingNoisyManager = c8588zj;
            c8588zj.m36347a(builder.handleAudioBecomingNoisy);
            C0852Mj c0852Mj = new C0852Mj(builder.context, handler, componentListener);
            this.audioFocusManager = c0852Mj;
            c0852Mj.m4769b(builder.handleAudioFocus ? this.audioAttributes : null);
            if (z && i >= 23) {
                AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
                this.audioManager = audioManager;
                Api23.registerAudioDeviceCallback(audioManager, new NoSuitableOutputPlaybackSuppressionAudioDeviceCallback(), new Handler(looper));
            }
            if (builder.deviceVolumeControlEnabled) {
                C11366i12 c11366i12 = new C11366i12(builder.context, handler, componentListener);
                this.streamVolumeManager = c11366i12;
                int streamTypeForAudioUsage = Util.getStreamTypeForAudioUsage(this.audioAttributes.usage);
                if (c11366i12.f46778f != streamTypeForAudioUsage) {
                    c11366i12.f46778f = streamTypeForAudioUsage;
                    c11366i12.m30164c();
                    c11366i12.f46775c.onStreamTypeChanged(streamTypeForAudioUsage);
                }
            } else {
                this.streamVolumeManager = null;
            }
            Vq2 vq2 = new Vq2(builder.context);
            this.wakeLockManager = vq2;
            vq2.m7754a(builder.wakeMode != 0);
            Zs2 zs2 = new Zs2(builder.context);
            this.wifiLockManager = zs2;
            zs2.m9081a(builder.wakeMode == 2);
            this.deviceInfo = createDeviceInfo(this.streamVolumeManager);
            this.videoSize = VideoSize.UNKNOWN;
            this.surfaceSize = Size.UNKNOWN;
            abstractC10968fd2.mo29493a(this.audioAttributes);
            sendRendererMessage(1, 10, Integer.valueOf(this.audioSessionId));
            sendRendererMessage(2, 10, Integer.valueOf(this.audioSessionId));
            sendRendererMessage(1, 3, this.audioAttributes);
            sendRendererMessage(2, 4, Integer.valueOf(this.videoScalingMode));
            sendRendererMessage(2, 5, Integer.valueOf(this.videoChangeFrameRateStrategy));
            sendRendererMessage(1, 9, Boolean.valueOf(this.skipSilenceEnabled));
            sendRendererMessage(2, 7, frameMetadataListener);
            sendRendererMessage(6, 8, frameMetadataListener);
            sendRendererMessage(16, Integer.valueOf(this.priority));
            conditionVariable.open();
        } catch (Throwable th) {
            this.constructorFinished.open();
            throw th;
        }
    }

    private List<EY0> addMediaSourceHolders(int i, List<InterfaceC13238tY0> list) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            EY0 ey0 = new EY0(list.get(i2), this.useLazyPreparation);
            arrayList.add(ey0);
            this.mediaSourceHolderSnapshots.add(i2 + i, new MediaSourceHolderSnapshot(ey0.f3458b, ey0.f3457a));
        }
        this.shuffleOrder = ((VT1) this.shuffleOrder).m7627a(i, arrayList.size());
        return arrayList;
    }

    private C9979Yo1 addMediaSourcesInternal(C9979Yo1 c9979Yo1, int i, List<InterfaceC13238tY0> list) {
        Timeline timeline = c9979Yo1.f18825a;
        this.pendingOperationAcks++;
        List<EY0> addMediaSourceHolders = addMediaSourceHolders(i, list);
        Timeline createMaskingTimeline = createMaskingTimeline();
        C9979Yo1 maskTimelineAndPosition = maskTimelineAndPosition(c9979Yo1, createMaskingTimeline, getPeriodPositionUsAfterTimelineChanged(timeline, createMaskingTimeline, getCurrentWindowIndexInternal(c9979Yo1), getContentPositionInternal(c9979Yo1)));
        this.internalPlayer.addMediaSources(i, addMediaSourceHolders, this.shuffleOrder);
        return maskTimelineAndPosition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MediaMetadata buildUpdatedMediaMetadata() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.isEmpty()) {
            return this.staticAndDynamicMediaMetadata;
        }
        return this.staticAndDynamicMediaMetadata.buildUpon().populate(currentTimeline.getWindow(getCurrentMediaItemIndex(), this.window).mediaItem.mediaMetadata).build();
    }

    private boolean canUpdateMediaSourcesWithMediaItems(int i, int i2, List<MediaItem> list) {
        if (i2 - i != list.size()) {
            return false;
        }
        for (int i3 = i; i3 < i2; i3++) {
            if (!this.mediaSourceHolderSnapshots.get(i3).mediaSource.mo7026g(list.get(i3 - i))) {
                return false;
            }
        }
        return true;
    }

    private int computePlaybackSuppressionReason(boolean z, int i) {
        if (i == 0) {
            return 1;
        }
        if (!this.suppressPlaybackOnUnsuitableOutput) {
            return 0;
        }
        if (!z || hasSupportedAudioOutput()) {
            return (z || this.playbackInfo.f18838n != 3) ? 0 : 3;
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static DeviceInfo createDeviceInfo(C11366i12 c11366i12) {
        return new DeviceInfo.Builder(0).setMinVolume((c11366i12 == null || Util.SDK_INT < 28) ? 0 : c11366i12.f46776d.getStreamMinVolume(c11366i12.f46778f)).setMaxVolume(c11366i12 != null ? c11366i12.f46776d.getStreamMaxVolume(c11366i12.f46778f) : 0).build();
    }

    private Timeline createMaskingTimeline() {
        return new C8901Ep1(this.mediaSourceHolderSnapshots, this.shuffleOrder);
    }

    private List<InterfaceC13238tY0> createMediaSources(List<MediaItem> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            arrayList.add(this.mediaSourceFactory.mo10207a(list.get(i)));
        }
        return arrayList;
    }

    private C13940xp1 createMessageInternal(InterfaceC13777wp1 interfaceC13777wp1) {
        int currentWindowIndexInternal = getCurrentWindowIndexInternal(this.playbackInfo);
        ExoPlayerImplInternal exoPlayerImplInternal = this.internalPlayer;
        Timeline timeline = this.playbackInfo.f18825a;
        if (currentWindowIndexInternal == -1) {
            currentWindowIndexInternal = 0;
        }
        return new C13940xp1(exoPlayerImplInternal, interfaceC13777wp1, timeline, currentWindowIndexInternal, this.clock, exoPlayerImplInternal.getPlaybackLooper());
    }

    private Pair<Boolean, Integer> evaluateMediaItemTransitionReason(C9979Yo1 c9979Yo1, C9979Yo1 c9979Yo12, boolean z, int i, boolean z2, boolean z3) {
        Timeline timeline = c9979Yo12.f18825a;
        C12912rY0 c12912rY0 = c9979Yo12.f18826b;
        Timeline timeline2 = c9979Yo1.f18825a;
        C12912rY0 c12912rY02 = c9979Yo1.f18826b;
        if (timeline2.isEmpty() && timeline.isEmpty()) {
            return new Pair<>(Boolean.FALSE, -1);
        }
        int i2 = 3;
        if (timeline2.isEmpty() != timeline.isEmpty()) {
            return new Pair<>(Boolean.TRUE, 3);
        }
        if (timeline.getWindow(timeline.getPeriodByUid(c12912rY0.f56196a, this.period).windowIndex, this.window).uid.equals(timeline2.getWindow(timeline2.getPeriodByUid(c12912rY02.f56196a, this.period).windowIndex, this.window).uid)) {
            return (z && i == 0 && c12912rY0.f56199d < c12912rY02.f56199d) ? new Pair<>(Boolean.TRUE, 0) : (z && i == 1 && z3) ? new Pair<>(Boolean.TRUE, 2) : new Pair<>(Boolean.FALSE, -1);
        }
        if (z && i == 0) {
            i2 = 1;
        } else if (z && i == 1) {
            i2 = 2;
        } else if (!z2) {
            throw new IllegalStateException();
        }
        return new Pair<>(Boolean.TRUE, Integer.valueOf(i2));
    }

    private long getContentPositionInternal(C9979Yo1 c9979Yo1) {
        C12912rY0 c12912rY0 = c9979Yo1.f18826b;
        long j = c9979Yo1.f18827c;
        Timeline timeline = c9979Yo1.f18825a;
        if (!c12912rY0.m33837b()) {
            return Util.usToMs(getCurrentPositionUsInternal(c9979Yo1));
        }
        timeline.getPeriodByUid(c9979Yo1.f18826b.f56196a, this.period);
        if (j == C1848C.TIME_UNSET) {
            return timeline.getWindow(getCurrentWindowIndexInternal(c9979Yo1), this.window).getDefaultPositionMs();
        }
        return Util.usToMs(j) + this.period.getPositionInWindowMs();
    }

    private long getCurrentPositionUsInternal(C9979Yo1 c9979Yo1) {
        if (c9979Yo1.f18825a.isEmpty()) {
            return Util.msToUs(this.maskingWindowPositionMs);
        }
        long m8692j = c9979Yo1.f18840p ? c9979Yo1.m8692j() : c9979Yo1.f18843s;
        return c9979Yo1.f18826b.m33837b() ? m8692j : periodPositionUsToWindowPositionUs(c9979Yo1.f18825a, c9979Yo1.f18826b, m8692j);
    }

    private int getCurrentWindowIndexInternal(C9979Yo1 c9979Yo1) {
        return c9979Yo1.f18825a.isEmpty() ? this.maskingWindowIndex : c9979Yo1.f18825a.getPeriodByUid(c9979Yo1.f18826b.f56196a, this.period).windowIndex;
    }

    private Pair<Object, Long> getPeriodPositionUsAfterTimelineChanged(Timeline timeline, Timeline timeline2, int i, long j) {
        boolean isEmpty = timeline.isEmpty();
        long j2 = C1848C.TIME_UNSET;
        if (isEmpty || timeline2.isEmpty()) {
            boolean z = !timeline.isEmpty() && timeline2.isEmpty();
            int i2 = z ? -1 : i;
            if (!z) {
                j2 = j;
            }
            return maskWindowPositionMsOrGetPeriodPositionUs(timeline2, i2, j2);
        }
        Pair<Object, Long> periodPositionUs = timeline.getPeriodPositionUs(this.window, this.period, i, Util.msToUs(j));
        Object obj = ((Pair) Util.castNonNull(periodPositionUs)).first;
        if (timeline2.getIndexOfPeriod(obj) != -1) {
            return periodPositionUs;
        }
        int resolveSubsequentPeriod = ExoPlayerImplInternal.resolveSubsequentPeriod(this.window, this.period, this.repeatMode, this.shuffleModeEnabled, obj, timeline, timeline2);
        return resolveSubsequentPeriod != -1 ? maskWindowPositionMsOrGetPeriodPositionUs(timeline2, resolveSubsequentPeriod, timeline2.getWindow(resolveSubsequentPeriod, this.window).getDefaultPositionMs()) : maskWindowPositionMsOrGetPeriodPositionUs(timeline2, -1, C1848C.TIME_UNSET);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getPlayWhenReadyChangeReason(int i) {
        return i == -1 ? 2 : 1;
    }

    private Player.PositionInfo getPositionInfo(long j) {
        Object obj;
        int i;
        MediaItem mediaItem;
        Object obj2;
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        if (this.playbackInfo.f18825a.isEmpty()) {
            obj = null;
            i = -1;
            mediaItem = null;
            obj2 = null;
        } else {
            C9979Yo1 c9979Yo1 = this.playbackInfo;
            Object obj3 = c9979Yo1.f18826b.f56196a;
            c9979Yo1.f18825a.getPeriodByUid(obj3, this.period);
            i = this.playbackInfo.f18825a.getIndexOfPeriod(obj3);
            obj2 = obj3;
            obj = this.playbackInfo.f18825a.getWindow(currentMediaItemIndex, this.window).uid;
            mediaItem = this.window.mediaItem;
        }
        int i2 = i;
        long usToMs = Util.usToMs(j);
        long usToMs2 = this.playbackInfo.f18826b.m33837b() ? Util.usToMs(getRequestedContentPositionUs(this.playbackInfo)) : usToMs;
        C12912rY0 c12912rY0 = this.playbackInfo.f18826b;
        return new Player.PositionInfo(obj, currentMediaItemIndex, mediaItem, obj2, i2, usToMs, usToMs2, c12912rY0.f56197b, c12912rY0.f56198c);
    }

    private Player.PositionInfo getPreviousPositionInfo(int i, C9979Yo1 c9979Yo1, int i2) {
        int i3;
        Object obj;
        MediaItem mediaItem;
        Object obj2;
        int i4;
        long j;
        long requestedContentPositionUs;
        Timeline.Period period = new Timeline.Period();
        if (c9979Yo1.f18825a.isEmpty()) {
            i3 = i2;
            obj = null;
            mediaItem = null;
            obj2 = null;
            i4 = -1;
        } else {
            Object obj3 = c9979Yo1.f18826b.f56196a;
            c9979Yo1.f18825a.getPeriodByUid(obj3, period);
            int i5 = period.windowIndex;
            int indexOfPeriod = c9979Yo1.f18825a.getIndexOfPeriod(obj3);
            Object obj4 = c9979Yo1.f18825a.getWindow(i5, this.window).uid;
            mediaItem = this.window.mediaItem;
            obj2 = obj3;
            i4 = indexOfPeriod;
            obj = obj4;
            i3 = i5;
        }
        if (i == 0) {
            if (c9979Yo1.f18826b.m33837b()) {
                C12912rY0 c12912rY0 = c9979Yo1.f18826b;
                j = period.getAdDurationUs(c12912rY0.f56197b, c12912rY0.f56198c);
                requestedContentPositionUs = getRequestedContentPositionUs(c9979Yo1);
            } else {
                j = c9979Yo1.f18826b.f56200e != -1 ? getRequestedContentPositionUs(this.playbackInfo) : period.positionInWindowUs + period.durationUs;
                requestedContentPositionUs = j;
            }
        } else if (c9979Yo1.f18826b.m33837b()) {
            j = c9979Yo1.f18843s;
            requestedContentPositionUs = getRequestedContentPositionUs(c9979Yo1);
        } else {
            j = period.positionInWindowUs + c9979Yo1.f18843s;
            requestedContentPositionUs = j;
        }
        long usToMs = Util.usToMs(j);
        long usToMs2 = Util.usToMs(requestedContentPositionUs);
        C12912rY0 c12912rY02 = c9979Yo1.f18826b;
        return new Player.PositionInfo(obj, i3, mediaItem, obj2, i4, usToMs, usToMs2, c12912rY02.f56197b, c12912rY02.f56198c);
    }

    private static long getRequestedContentPositionUs(C9979Yo1 c9979Yo1) {
        Timeline.Window window = new Timeline.Window();
        Timeline.Period period = new Timeline.Period();
        c9979Yo1.f18825a.getPeriodByUid(c9979Yo1.f18826b.f56196a, period);
        long j = c9979Yo1.f18827c;
        return j == C1848C.TIME_UNSET ? c9979Yo1.f18825a.getWindow(period.windowIndex, window).getDefaultPositionUs() : period.getPositionInWindowUs() + j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: handlePlaybackInfo, reason: merged with bridge method [inline-methods] */
    public void lambda$new$1(ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
        boolean z;
        long j;
        int i = this.pendingOperationAcks - playbackInfoUpdate.operationAcks;
        this.pendingOperationAcks = i;
        boolean z2 = true;
        if (playbackInfoUpdate.positionDiscontinuity) {
            this.pendingDiscontinuityReason = playbackInfoUpdate.discontinuityReason;
            this.pendingDiscontinuity = true;
        }
        if (i == 0) {
            Timeline timeline = playbackInfoUpdate.playbackInfo.f18825a;
            if (!this.playbackInfo.f18825a.isEmpty() && timeline.isEmpty()) {
                this.maskingWindowIndex = -1;
                this.maskingWindowPositionMs = 0L;
                this.maskingPeriodIndex = 0;
            }
            if (!timeline.isEmpty()) {
                List asList = Arrays.asList(((C8901Ep1) timeline).f3745h);
                Assertions.checkState(asList.size() == this.mediaSourceHolderSnapshots.size());
                for (int i2 = 0; i2 < asList.size(); i2++) {
                    this.mediaSourceHolderSnapshots.get(i2).updateTimeline((Timeline) asList.get(i2));
                }
            }
            boolean z3 = this.pendingDiscontinuity;
            long j2 = C1848C.TIME_UNSET;
            if (z3) {
                if (playbackInfoUpdate.playbackInfo.f18826b.equals(this.playbackInfo.f18826b) && playbackInfoUpdate.playbackInfo.f18828d == this.playbackInfo.f18843s) {
                    z2 = false;
                }
                if (z2) {
                    if (timeline.isEmpty() || playbackInfoUpdate.playbackInfo.f18826b.m33837b()) {
                        j = playbackInfoUpdate.playbackInfo.f18828d;
                    } else {
                        C9979Yo1 c9979Yo1 = playbackInfoUpdate.playbackInfo;
                        j = periodPositionUsToWindowPositionUs(timeline, c9979Yo1.f18826b, c9979Yo1.f18828d);
                    }
                    j2 = j;
                }
                z = z2;
            } else {
                z = false;
            }
            this.pendingDiscontinuity = false;
            updatePlaybackInfo(playbackInfoUpdate.playbackInfo, 1, z, this.pendingDiscontinuityReason, j2, -1, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasSupportedAudioOutput() {
        AudioManager audioManager = this.audioManager;
        if (audioManager == null || Util.SDK_INT < 23) {
            return true;
        }
        return Api23.isSuitableAudioOutputPresentInAudioDeviceInfoList(this.applicationContext, audioManager.getDevices(2));
    }

    private int initializeKeepSessionIdAudioTrack(int i) {
        AudioTrack audioTrack = this.keepSessionIdAudioTrack;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i) {
            this.keepSessionIdAudioTrack.release();
            this.keepSessionIdAudioTrack = null;
        }
        if (this.keepSessionIdAudioTrack == null) {
            this.keepSessionIdAudioTrack = new AudioTrack(3, Sdk.SDKError.Reason.VUNGLE_OIT_CREATION_ERROR_VALUE, 4, 2, 2, 0, i);
        }
        return this.keepSessionIdAudioTrack.getAudioSessionId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Player.Listener listener, FlagSet flagSet) {
        listener.onEvents(this.wrappingPlayer, new Player.Events(flagSet));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
        this.playbackInfoUpdateHandler.post(new RunnableC1879i(0, this, playbackInfoUpdate));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$release$5(Player.Listener listener) {
        listener.onPlayerError(new ExoPlaybackException(2, new ExoTimeoutException("Player release timed out."), 1003));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setPlaylistMetadata$7(Player.Listener listener) {
        listener.onPlaylistMetadataChanged(this.playlistMetadata);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateAvailableCommands$26(Player.Listener listener) {
        listener.onAvailableCommandsChanged(this.availableCommands);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$12(C9979Yo1 c9979Yo1, int i, Player.Listener listener) {
        listener.onTimelineChanged(c9979Yo1.f18825a, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$13(int i, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, Player.Listener listener) {
        listener.onPositionDiscontinuity(i);
        listener.onPositionDiscontinuity(positionInfo, positionInfo2, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$15(C9979Yo1 c9979Yo1, Player.Listener listener) {
        listener.onPlayerErrorChanged(c9979Yo1.f18830f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$16(C9979Yo1 c9979Yo1, Player.Listener listener) {
        listener.onPlayerError(c9979Yo1.f18830f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$17(C9979Yo1 c9979Yo1, Player.Listener listener) {
        listener.onTracksChanged(c9979Yo1.f18833i.f45716d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$19(C9979Yo1 c9979Yo1, Player.Listener listener) {
        listener.onLoadingChanged(c9979Yo1.f18831g);
        listener.onIsLoadingChanged(c9979Yo1.f18831g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$20(C9979Yo1 c9979Yo1, Player.Listener listener) {
        listener.onPlayerStateChanged(c9979Yo1.f18836l, c9979Yo1.f18829e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$21(C9979Yo1 c9979Yo1, Player.Listener listener) {
        listener.onPlaybackStateChanged(c9979Yo1.f18829e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$22(C9979Yo1 c9979Yo1, Player.Listener listener) {
        listener.onPlayWhenReadyChanged(c9979Yo1.f18836l, c9979Yo1.f18837m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$23(C9979Yo1 c9979Yo1, Player.Listener listener) {
        listener.onPlaybackSuppressionReasonChanged(c9979Yo1.f18838n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$24(C9979Yo1 c9979Yo1, Player.Listener listener) {
        listener.onIsPlayingChanged(c9979Yo1.m8693k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updatePlaybackInfo$25(C9979Yo1 c9979Yo1, Player.Listener listener) {
        listener.onPlaybackParametersChanged(c9979Yo1.f18839o);
    }

    private C9979Yo1 maskTimelineAndPosition(C9979Yo1 c9979Yo1, Timeline timeline, Pair<Object, Long> pair) {
        List list;
        Assertions.checkArgument(timeline.isEmpty() || pair != null);
        Timeline timeline2 = c9979Yo1.f18825a;
        long contentPositionInternal = getContentPositionInternal(c9979Yo1);
        C9979Yo1 m8691h = c9979Yo1.m8691h(timeline);
        if (timeline.isEmpty()) {
            C12912rY0 c12912rY0 = C9979Yo1.f18824u;
            long msToUs = Util.msToUs(this.maskingWindowPositionMs);
            C9979Yo1 m8685b = m8691h.m8686c(c12912rY0, msToUs, msToUs, msToUs, 0L, Vc2.f16373d, this.emptyTrackSelectorResult, C11081gG1.f45491e).m8685b(c12912rY0);
            m8685b.f18841q = m8685b.f18843s;
            return m8685b;
        }
        Object obj = m8691h.f18826b.f56196a;
        boolean equals = obj.equals(((Pair) Util.castNonNull(pair)).first);
        C12912rY0 c12912rY02 = !equals ? new C12912rY0(pair.first) : m8691h.f18826b;
        long longValue = ((Long) pair.second).longValue();
        long msToUs2 = Util.msToUs(contentPositionInternal);
        if (!timeline2.isEmpty()) {
            msToUs2 -= timeline2.getPeriodByUid(obj, this.period).getPositionInWindowUs();
        }
        if (!equals || longValue < msToUs2) {
            C12912rY0 c12912rY03 = c12912rY02;
            Assertions.checkState(!c12912rY03.m33837b());
            Vc2 vc2 = !equals ? Vc2.f16373d : m8691h.f18832h;
            C11131gd2 c11131gd2 = !equals ? this.emptyTrackSelectorResult : m8691h.f18833i;
            if (equals) {
                list = m8691h.f18834j;
            } else {
                C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
                list = C11081gG1.f45491e;
            }
            C9979Yo1 m8685b2 = m8691h.m8686c(c12912rY03, longValue, longValue, longValue, 0L, vc2, c11131gd2, list).m8685b(c12912rY03);
            m8685b2.f18841q = longValue;
            return m8685b2;
        }
        if (longValue != msToUs2) {
            C12912rY0 c12912rY04 = c12912rY02;
            Assertions.checkState(!c12912rY04.m33837b());
            long max = Math.max(0L, m8691h.f18842r - (longValue - msToUs2));
            long j = m8691h.f18841q;
            if (m8691h.f18835k.equals(m8691h.f18826b)) {
                j = longValue + max;
            }
            C9979Yo1 m8686c = m8691h.m8686c(c12912rY04, longValue, longValue, longValue, max, m8691h.f18832h, m8691h.f18833i, m8691h.f18834j);
            m8686c.f18841q = j;
            return m8686c;
        }
        int indexOfPeriod = timeline.getIndexOfPeriod(m8691h.f18835k.f56196a);
        if (indexOfPeriod != -1 && timeline.getPeriod(indexOfPeriod, this.period).windowIndex == timeline.getPeriodByUid(c12912rY02.f56196a, this.period).windowIndex) {
            return m8691h;
        }
        timeline.getPeriodByUid(c12912rY02.f56196a, this.period);
        long adDurationUs = c12912rY02.m33837b() ? this.period.getAdDurationUs(c12912rY02.f56197b, c12912rY02.f56198c) : this.period.durationUs;
        C12912rY0 c12912rY05 = c12912rY02;
        C9979Yo1 m8685b3 = m8691h.m8686c(c12912rY05, m8691h.f18843s, m8691h.f18843s, m8691h.f18828d, adDurationUs - m8691h.f18843s, m8691h.f18832h, m8691h.f18833i, m8691h.f18834j).m8685b(c12912rY05);
        m8685b3.f18841q = adDurationUs;
        return m8685b3;
    }

    private Pair<Object, Long> maskWindowPositionMsOrGetPeriodPositionUs(Timeline timeline, int i, long j) {
        if (timeline.isEmpty()) {
            this.maskingWindowIndex = i;
            if (j == C1848C.TIME_UNSET) {
                j = 0;
            }
            this.maskingWindowPositionMs = j;
            this.maskingPeriodIndex = 0;
            return null;
        }
        if (i == -1 || i >= timeline.getWindowCount()) {
            i = timeline.getFirstWindowIndex(this.shuffleModeEnabled);
            j = timeline.getWindow(i, this.window).getDefaultPositionMs();
        }
        return timeline.getPeriodPositionUs(this.window, this.period, i, Util.msToUs(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeNotifySurfaceSizeChanged(final int i, final int i2) {
        if (i == this.surfaceSize.getWidth() && i2 == this.surfaceSize.getHeight()) {
            return;
        }
        this.surfaceSize = new Size(i, i2);
        this.listeners.sendEvent(24, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.f
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((Player.Listener) obj).onSurfaceSizeChanged(i, i2);
            }
        });
        sendRendererMessage(2, 14, new Size(i, i2));
    }

    private long periodPositionUsToWindowPositionUs(Timeline timeline, C12912rY0 c12912rY0, long j) {
        timeline.getPeriodByUid(c12912rY0.f56196a, this.period);
        return this.period.getPositionInWindowUs() + j;
    }

    private C9979Yo1 removeMediaItemsInternal(C9979Yo1 c9979Yo1, int i, int i2) {
        int currentWindowIndexInternal = getCurrentWindowIndexInternal(c9979Yo1);
        long contentPositionInternal = getContentPositionInternal(c9979Yo1);
        Timeline timeline = c9979Yo1.f18825a;
        int size = this.mediaSourceHolderSnapshots.size();
        this.pendingOperationAcks++;
        removeMediaSourceHolders(i, i2);
        Timeline createMaskingTimeline = createMaskingTimeline();
        C9979Yo1 maskTimelineAndPosition = maskTimelineAndPosition(c9979Yo1, createMaskingTimeline, getPeriodPositionUsAfterTimelineChanged(timeline, createMaskingTimeline, currentWindowIndexInternal, contentPositionInternal));
        int i3 = maskTimelineAndPosition.f18829e;
        if (i3 != 1 && i3 != 4 && i < i2 && i2 == size && currentWindowIndexInternal >= maskTimelineAndPosition.f18825a.getWindowCount()) {
            maskTimelineAndPosition = maskTimelineAndPosition.m8690g(4);
        }
        this.internalPlayer.removeMediaSources(i, i2, this.shuffleOrder);
        return maskTimelineAndPosition;
    }

    private void removeMediaSourceHolders(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            this.mediaSourceHolderSnapshots.remove(i3);
        }
        VT1 vt1 = (VT1) this.shuffleOrder;
        int i4 = i2 - i;
        int[] iArr = vt1.f16271b;
        int[] iArr2 = new int[iArr.length - i4];
        int i5 = 0;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            int i7 = iArr[i6];
            if (i7 < i || i7 >= i2) {
                int i8 = i6 - i5;
                if (i7 >= i) {
                    i7 -= i4;
                }
                iArr2[i8] = i7;
            } else {
                i5++;
            }
        }
        this.shuffleOrder = new VT1(iArr2, new Random(vt1.f16270a.nextLong()));
    }

    private void removeSurfaceCallbacks() {
        if (this.sphericalGLSurfaceView != null) {
            C13940xp1 createMessageInternal = createMessageInternal(this.frameMetadataListener);
            createMessageInternal.m35874e(10000);
            createMessageInternal.m35873d(null);
            createMessageInternal.m35872c();
            C11606jY1 c11606jY1 = this.sphericalGLSurfaceView;
            c11606jY1.f50086a.remove(this.componentListener);
            this.sphericalGLSurfaceView = null;
        }
        TextureView textureView = this.textureView;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.componentListener) {
                Log.m10132w(TAG, "SurfaceTextureListener already unset or replaced.");
            } else {
                this.textureView.setSurfaceTextureListener(null);
            }
            this.textureView = null;
        }
        SurfaceHolder surfaceHolder = this.surfaceHolder;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.componentListener);
            this.surfaceHolder = null;
        }
    }

    private void sendRendererMessage(int i, Object obj) {
        sendRendererMessage(-1, i, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendVolumeToRenderers() {
        sendRendererMessage(1, 2, Float.valueOf(this.volume * this.audioFocusManager.f9579g));
    }

    private void setMediaSourcesInternal(List<InterfaceC13238tY0> list, int i, long j, boolean z) {
        long j2;
        int i2;
        int i3;
        int i4 = i;
        int currentWindowIndexInternal = getCurrentWindowIndexInternal(this.playbackInfo);
        long currentPosition = getCurrentPosition();
        this.pendingOperationAcks++;
        if (!this.mediaSourceHolderSnapshots.isEmpty()) {
            removeMediaSourceHolders(0, this.mediaSourceHolderSnapshots.size());
        }
        List<EY0> addMediaSourceHolders = addMediaSourceHolders(0, list);
        Timeline createMaskingTimeline = createMaskingTimeline();
        if (!createMaskingTimeline.isEmpty() && i4 >= createMaskingTimeline.getWindowCount()) {
            throw new IllegalSeekPositionException(createMaskingTimeline, i4, j);
        }
        if (z) {
            i4 = createMaskingTimeline.getFirstWindowIndex(this.shuffleModeEnabled);
            j2 = C1848C.TIME_UNSET;
        } else {
            if (i4 == -1) {
                i2 = currentWindowIndexInternal;
                j2 = currentPosition;
                C9979Yo1 maskTimelineAndPosition = maskTimelineAndPosition(this.playbackInfo, createMaskingTimeline, maskWindowPositionMsOrGetPeriodPositionUs(createMaskingTimeline, i2, j2));
                i3 = maskTimelineAndPosition.f18829e;
                if (i2 != -1 && i3 != 1) {
                    i3 = (!createMaskingTimeline.isEmpty() || i2 >= createMaskingTimeline.getWindowCount()) ? 4 : 2;
                }
                C9979Yo1 m8690g = maskTimelineAndPosition.m8690g(i3);
                this.internalPlayer.setMediaSources(addMediaSourceHolders, i2, Util.msToUs(j2), this.shuffleOrder);
                updatePlaybackInfo(m8690g, 0, this.playbackInfo.f18826b.f56196a.equals(m8690g.f18826b.f56196a) && !this.playbackInfo.f18825a.isEmpty(), 4, getCurrentPositionUsInternal(m8690g), -1, false);
            }
            j2 = j;
        }
        i2 = i4;
        C9979Yo1 maskTimelineAndPosition2 = maskTimelineAndPosition(this.playbackInfo, createMaskingTimeline, maskWindowPositionMsOrGetPeriodPositionUs(createMaskingTimeline, i2, j2));
        i3 = maskTimelineAndPosition2.f18829e;
        if (i2 != -1) {
            if (createMaskingTimeline.isEmpty()) {
            }
        }
        C9979Yo1 m8690g2 = maskTimelineAndPosition2.m8690g(i3);
        this.internalPlayer.setMediaSources(addMediaSourceHolders, i2, Util.msToUs(j2), this.shuffleOrder);
        updatePlaybackInfo(m8690g2, 0, this.playbackInfo.f18826b.f56196a.equals(m8690g2.f18826b.f56196a) && !this.playbackInfo.f18825a.isEmpty(), 4, getCurrentPositionUsInternal(m8690g2), -1, false);
    }

    private void setNonVideoOutputSurfaceHolderInternal(SurfaceHolder surfaceHolder) {
        this.surfaceHolderSurfaceIsVideoOutput = false;
        this.surfaceHolder = surfaceHolder;
        surfaceHolder.addCallback(this.componentListener);
        Surface surface = this.surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            maybeNotifySurfaceSizeChanged(0, 0);
        } else {
            Rect surfaceFrame = this.surfaceHolder.getSurfaceFrame();
            maybeNotifySurfaceSizeChanged(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSurfaceTextureInternal(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        setVideoOutputInternal(surface);
        this.ownedSurface = surface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVideoOutputInternal(Object obj) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        for (TG1 tg1 : this.renderers) {
            if (((AbstractC0578Im) tg1).f6582b == 2) {
                C13940xp1 createMessageInternal = createMessageInternal(tg1);
                createMessageInternal.m35874e(1);
                createMessageInternal.m35873d(obj);
                createMessageInternal.m35872c();
                arrayList.add(createMessageInternal);
            }
        }
        Object obj2 = this.videoOutput;
        if (obj2 != null && obj2 != obj) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C13940xp1) it.next()).m35870a(this.detachSurfaceTimeoutMs);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z = true;
            }
            Object obj3 = this.videoOutput;
            Surface surface = this.ownedSurface;
            if (obj3 == surface) {
                surface.release();
                this.ownedSurface = null;
            }
        }
        this.videoOutput = obj;
        if (z) {
            stopInternal(new ExoPlaybackException(2, new ExoTimeoutException(3), 1003));
        }
    }

    private void stopInternal(ExoPlaybackException exoPlaybackException) {
        C9979Yo1 c9979Yo1 = this.playbackInfo;
        C9979Yo1 m8685b = c9979Yo1.m8685b(c9979Yo1.f18826b);
        m8685b.f18841q = m8685b.f18843s;
        m8685b.f18842r = 0L;
        C9979Yo1 m8690g = m8685b.m8690g(1);
        if (exoPlaybackException != null) {
            m8690g = m8690g.m8688e(exoPlaybackException);
        }
        this.pendingOperationAcks++;
        this.internalPlayer.stop();
        updatePlaybackInfo(m8690g, 0, false, 5, C1848C.TIME_UNSET, -1, false);
    }

    private void updateAvailableCommands() {
        Player.Commands commands = this.availableCommands;
        Player.Commands availableCommands = Util.getAvailableCommands(this.wrappingPlayer, this.permanentAvailableCommands);
        this.availableCommands = availableCommands;
        if (availableCommands.equals(commands)) {
            return;
        }
        this.listeners.queueEvent(13, new C1880j(this, 3));
    }

    private void updateMediaSourcesWithMediaItems(int i, int i2, List<MediaItem> list) {
        this.pendingOperationAcks++;
        this.internalPlayer.updateMediaSourcesWithMediaItems(i, i2, list);
        for (int i3 = i; i3 < i2; i3++) {
            MediaSourceHolderSnapshot mediaSourceHolderSnapshot = this.mediaSourceHolderSnapshots.get(i3);
            mediaSourceHolderSnapshot.updateTimeline(new C9089Ib2(mediaSourceHolderSnapshot.getTimeline(), list.get(i3 - i)));
        }
        updatePlaybackInfo(this.playbackInfo.m8691h(createMaskingTimeline()), 0, false, 4, C1848C.TIME_UNSET, -1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlayWhenReady(boolean z, int i, int i2) {
        boolean z2 = z && i != -1;
        int computePlaybackSuppressionReason = computePlaybackSuppressionReason(z2, i);
        C9979Yo1 c9979Yo1 = this.playbackInfo;
        if (c9979Yo1.f18836l == z2 && c9979Yo1.f18838n == computePlaybackSuppressionReason && c9979Yo1.f18837m == i2) {
            return;
        }
        updatePlaybackInfoForPlayWhenReadyAndSuppressionReasonStates(z2, i2, computePlaybackSuppressionReason);
    }

    private void updatePlaybackInfo(final C9979Yo1 c9979Yo1, final int i, boolean z, final int i2, long j, int i3, boolean z2) {
        boolean z3;
        boolean z4;
        C9979Yo1 c9979Yo12 = this.playbackInfo;
        this.playbackInfo = c9979Yo1;
        Timeline timeline = c9979Yo12.f18825a;
        Timeline timeline2 = c9979Yo1.f18825a;
        boolean z5 = c9979Yo1.f18840p;
        ExoPlaybackException exoPlaybackException = c9979Yo1.f18830f;
        List<Metadata> list = c9979Yo1.f18834j;
        boolean equals = timeline.equals(timeline2);
        Pair<Boolean, Integer> evaluateMediaItemTransitionReason = evaluateMediaItemTransitionReason(c9979Yo1, c9979Yo12, z, i2, !equals, z2);
        boolean booleanValue = ((Boolean) evaluateMediaItemTransitionReason.first).booleanValue();
        final int intValue = ((Integer) evaluateMediaItemTransitionReason.second).intValue();
        if (booleanValue) {
            r6 = timeline2.isEmpty() ? null : timeline2.getWindow(timeline2.getPeriodByUid(c9979Yo1.f18826b.f56196a, this.period).windowIndex, this.window).mediaItem;
            this.staticAndDynamicMediaMetadata = MediaMetadata.EMPTY;
        }
        if (booleanValue || !c9979Yo12.f18834j.equals(list)) {
            this.staticAndDynamicMediaMetadata = this.staticAndDynamicMediaMetadata.buildUpon().populateFromMetadata(list).build();
        }
        MediaMetadata buildUpdatedMediaMetadata = buildUpdatedMediaMetadata();
        boolean equals2 = buildUpdatedMediaMetadata.equals(this.mediaMetadata);
        this.mediaMetadata = buildUpdatedMediaMetadata;
        boolean z6 = c9979Yo12.f18836l != c9979Yo1.f18836l;
        boolean z7 = c9979Yo12.f18829e != c9979Yo1.f18829e;
        if (z7 || z6) {
            updateWakeAndWifiLock();
        }
        boolean z8 = c9979Yo12.f18831g;
        boolean z9 = c9979Yo1.f18831g;
        boolean z10 = z8 != z9;
        if (z10) {
            updatePriorityTaskManagerForIsLoadingChange(z9);
        }
        if (equals) {
            z3 = booleanValue;
            z4 = z6;
        } else {
            z3 = booleanValue;
            final int i4 = 0;
            z4 = z6;
            this.listeners.queueEvent(0, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.a
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    switch (i4) {
                        case 0:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$12((C9979Yo1) c9979Yo1, i, (Player.Listener) obj);
                            break;
                        default:
                            ((Player.Listener) obj).onMediaItemTransition((MediaItem) c9979Yo1, i);
                            break;
                    }
                }
            });
        }
        if (z) {
            final Player.PositionInfo previousPositionInfo = getPreviousPositionInfo(i2, c9979Yo12, i3);
            final Player.PositionInfo positionInfo = getPositionInfo(j);
            this.listeners.queueEvent(11, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.k
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.lambda$updatePlaybackInfo$13(i2, previousPositionInfo, positionInfo, (Player.Listener) obj);
                }
            });
        }
        if (z3) {
            final int i5 = 1;
            this.listeners.queueEvent(1, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.a
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    switch (i5) {
                        case 0:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$12((C9979Yo1) r1, intValue, (Player.Listener) obj);
                            break;
                        default:
                            ((Player.Listener) obj).onMediaItemTransition((MediaItem) r1, intValue);
                            break;
                    }
                }
            });
        }
        if (c9979Yo12.f18830f != exoPlaybackException) {
            final int i6 = 7;
            this.listeners.queueEvent(10, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.c
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    switch (i6) {
                        case 0:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$19(c9979Yo1, (Player.Listener) obj);
                            break;
                        case 1:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$20(c9979Yo1, (Player.Listener) obj);
                            break;
                        case 2:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$21(c9979Yo1, (Player.Listener) obj);
                            break;
                        case 3:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$22(c9979Yo1, (Player.Listener) obj);
                            break;
                        case 4:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$23(c9979Yo1, (Player.Listener) obj);
                            break;
                        case 5:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$24(c9979Yo1, (Player.Listener) obj);
                            break;
                        case 6:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$25(c9979Yo1, (Player.Listener) obj);
                            break;
                        case 7:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$15(c9979Yo1, (Player.Listener) obj);
                            break;
                        case 8:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$16(c9979Yo1, (Player.Listener) obj);
                            break;
                        default:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$17(c9979Yo1, (Player.Listener) obj);
                            break;
                    }
                }
            });
            if (exoPlaybackException != null) {
                final int i7 = 8;
                this.listeners.queueEvent(10, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.c
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        switch (i7) {
                            case 0:
                                ExoPlayerImpl.lambda$updatePlaybackInfo$19(c9979Yo1, (Player.Listener) obj);
                                break;
                            case 1:
                                ExoPlayerImpl.lambda$updatePlaybackInfo$20(c9979Yo1, (Player.Listener) obj);
                                break;
                            case 2:
                                ExoPlayerImpl.lambda$updatePlaybackInfo$21(c9979Yo1, (Player.Listener) obj);
                                break;
                            case 3:
                                ExoPlayerImpl.lambda$updatePlaybackInfo$22(c9979Yo1, (Player.Listener) obj);
                                break;
                            case 4:
                                ExoPlayerImpl.lambda$updatePlaybackInfo$23(c9979Yo1, (Player.Listener) obj);
                                break;
                            case 5:
                                ExoPlayerImpl.lambda$updatePlaybackInfo$24(c9979Yo1, (Player.Listener) obj);
                                break;
                            case 6:
                                ExoPlayerImpl.lambda$updatePlaybackInfo$25(c9979Yo1, (Player.Listener) obj);
                                break;
                            case 7:
                                ExoPlayerImpl.lambda$updatePlaybackInfo$15(c9979Yo1, (Player.Listener) obj);
                                break;
                            case 8:
                                ExoPlayerImpl.lambda$updatePlaybackInfo$16(c9979Yo1, (Player.Listener) obj);
                                break;
                            default:
                                ExoPlayerImpl.lambda$updatePlaybackInfo$17(c9979Yo1, (Player.Listener) obj);
                                break;
                        }
                    }
                });
            }
        }
        C11131gd2 c11131gd2 = c9979Yo12.f18833i;
        C11131gd2 c11131gd22 = c9979Yo1.f18833i;
        if (c11131gd2 != c11131gd22) {
            AbstractC10968fd2 abstractC10968fd2 = this.trackSelector;
            Object obj = c11131gd22.f45717e;
            ((AbstractC10623dW0) abstractC10968fd2).getClass();
            final int i8 = 9;
            this.listeners.queueEvent(2, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.c
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj2) {
                    switch (i8) {
                        case 0:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$19(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 1:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$20(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 2:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$21(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 3:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$22(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 4:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$23(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 5:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$24(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 6:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$25(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 7:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$15(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 8:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$16(c9979Yo1, (Player.Listener) obj2);
                            break;
                        default:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$17(c9979Yo1, (Player.Listener) obj2);
                            break;
                    }
                }
            });
        }
        if (!equals2) {
            this.listeners.queueEvent(14, new C1872b(this.mediaMetadata, 0));
        }
        if (z10) {
            final int i9 = 0;
            this.listeners.queueEvent(3, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.c
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj2) {
                    switch (i9) {
                        case 0:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$19(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 1:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$20(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 2:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$21(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 3:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$22(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 4:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$23(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 5:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$24(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 6:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$25(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 7:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$15(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 8:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$16(c9979Yo1, (Player.Listener) obj2);
                            break;
                        default:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$17(c9979Yo1, (Player.Listener) obj2);
                            break;
                    }
                }
            });
        }
        if (z7 || z4) {
            final int i10 = 1;
            this.listeners.queueEvent(-1, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.c
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj2) {
                    switch (i10) {
                        case 0:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$19(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 1:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$20(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 2:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$21(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 3:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$22(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 4:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$23(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 5:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$24(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 6:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$25(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 7:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$15(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 8:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$16(c9979Yo1, (Player.Listener) obj2);
                            break;
                        default:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$17(c9979Yo1, (Player.Listener) obj2);
                            break;
                    }
                }
            });
        }
        if (z7) {
            final int i11 = 2;
            this.listeners.queueEvent(4, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.c
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj2) {
                    switch (i11) {
                        case 0:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$19(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 1:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$20(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 2:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$21(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 3:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$22(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 4:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$23(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 5:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$24(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 6:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$25(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 7:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$15(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 8:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$16(c9979Yo1, (Player.Listener) obj2);
                            break;
                        default:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$17(c9979Yo1, (Player.Listener) obj2);
                            break;
                    }
                }
            });
        }
        if (z4 || c9979Yo12.f18837m != c9979Yo1.f18837m) {
            final int i12 = 3;
            this.listeners.queueEvent(5, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.c
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj2) {
                    switch (i12) {
                        case 0:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$19(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 1:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$20(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 2:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$21(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 3:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$22(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 4:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$23(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 5:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$24(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 6:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$25(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 7:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$15(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 8:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$16(c9979Yo1, (Player.Listener) obj2);
                            break;
                        default:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$17(c9979Yo1, (Player.Listener) obj2);
                            break;
                    }
                }
            });
        }
        if (c9979Yo12.f18838n != c9979Yo1.f18838n) {
            final int i13 = 4;
            this.listeners.queueEvent(6, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.c
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj2) {
                    switch (i13) {
                        case 0:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$19(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 1:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$20(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 2:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$21(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 3:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$22(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 4:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$23(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 5:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$24(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 6:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$25(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 7:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$15(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 8:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$16(c9979Yo1, (Player.Listener) obj2);
                            break;
                        default:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$17(c9979Yo1, (Player.Listener) obj2);
                            break;
                    }
                }
            });
        }
        if (c9979Yo12.m8693k() != c9979Yo1.m8693k()) {
            final int i14 = 5;
            this.listeners.queueEvent(7, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.c
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj2) {
                    switch (i14) {
                        case 0:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$19(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 1:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$20(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 2:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$21(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 3:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$22(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 4:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$23(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 5:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$24(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 6:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$25(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 7:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$15(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 8:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$16(c9979Yo1, (Player.Listener) obj2);
                            break;
                        default:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$17(c9979Yo1, (Player.Listener) obj2);
                            break;
                    }
                }
            });
        }
        if (!c9979Yo12.f18839o.equals(c9979Yo1.f18839o)) {
            final int i15 = 6;
            this.listeners.queueEvent(12, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.c
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj2) {
                    switch (i15) {
                        case 0:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$19(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 1:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$20(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 2:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$21(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 3:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$22(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 4:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$23(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 5:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$24(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 6:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$25(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 7:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$15(c9979Yo1, (Player.Listener) obj2);
                            break;
                        case 8:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$16(c9979Yo1, (Player.Listener) obj2);
                            break;
                        default:
                            ExoPlayerImpl.lambda$updatePlaybackInfo$17(c9979Yo1, (Player.Listener) obj2);
                            break;
                    }
                }
            });
        }
        updateAvailableCommands();
        this.listeners.flushEvents();
        if (c9979Yo12.f18840p != z5) {
            Iterator<ExoPlayer.AudioOffloadListener> it = this.audioOffloadListeners.iterator();
            while (it.hasNext()) {
                it.next().onSleepingForOffloadChanged(z5);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePlaybackInfoForPlayWhenReadyAndSuppressionReasonStates(boolean z, int i, int i2) {
        this.pendingOperationAcks++;
        C9979Yo1 c9979Yo1 = this.playbackInfo;
        if (c9979Yo1.f18840p) {
            c9979Yo1 = c9979Yo1.m8684a();
        }
        C9979Yo1 m8687d = c9979Yo1.m8687d(i, i2, z);
        this.internalPlayer.setPlayWhenReady(z, i, i2);
        updatePlaybackInfo(m8687d, 0, false, 5, C1848C.TIME_UNSET, -1, false);
    }

    private void updatePriorityTaskManagerForIsLoadingChange(boolean z) {
        PriorityTaskManager priorityTaskManager = this.priorityTaskManager;
        if (priorityTaskManager != null) {
            if (z && !this.isPriorityTaskManagerRegistered) {
                priorityTaskManager.add(this.priority);
                this.isPriorityTaskManagerRegistered = true;
            } else {
                if (z || !this.isPriorityTaskManagerRegistered) {
                    return;
                }
                priorityTaskManager.remove(this.priority);
                this.isPriorityTaskManagerRegistered = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateWakeAndWifiLock() {
        int playbackState = getPlaybackState();
        boolean z = false;
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                boolean isSleepingForOffload = isSleepingForOffload();
                Vq2 vq2 = this.wakeLockManager;
                if (getPlayWhenReady() && !isSleepingForOffload) {
                    z = true;
                }
                vq2.f16511d = z;
                PowerManager.WakeLock wakeLock = vq2.f16509b;
                if (wakeLock != null) {
                    if (vq2.f16510c && z) {
                        wakeLock.acquire();
                    } else {
                        wakeLock.release();
                    }
                }
                Zs2 zs2 = this.wifiLockManager;
                boolean playWhenReady = getPlayWhenReady();
                zs2.f19662d = playWhenReady;
                WifiManager.WifiLock wifiLock = zs2.f19660b;
                if (wifiLock == null) {
                    return;
                }
                if (zs2.f19661c && playWhenReady) {
                    wifiLock.acquire();
                    return;
                } else {
                    wifiLock.release();
                    return;
                }
            }
            if (playbackState != 4) {
                throw new IllegalStateException();
            }
        }
        Vq2 vq22 = this.wakeLockManager;
        vq22.f16511d = false;
        PowerManager.WakeLock wakeLock2 = vq22.f16509b;
        if (wakeLock2 != null) {
            wakeLock2.release();
        }
        Zs2 zs22 = this.wifiLockManager;
        zs22.f19662d = false;
        WifiManager.WifiLock wifiLock2 = zs22.f19660b;
        if (wifiLock2 == null) {
            return;
        }
        wifiLock2.release();
    }

    private void verifyApplicationThread() {
        this.constructorFinished.blockUninterruptible();
        if (Thread.currentThread() != getApplicationLooper().getThread()) {
            String formatInvariant = Util.formatInvariant("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), getApplicationLooper().getThread().getName());
            if (this.throwsWhenUsingWrongThread) {
                throw new IllegalStateException(formatInvariant);
            }
            Log.m10133w(TAG, formatInvariant, this.hasNotifiedFullWrongThreadWarning ? null : new IllegalStateException());
            this.hasNotifiedFullWrongThreadWarning = true;
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void addAnalyticsListener(InterfaceC0943O7 interfaceC0943O7) {
        InterfaceC0601J7 interfaceC0601J7 = this.analyticsCollector;
        InterfaceC0943O7 interfaceC0943O72 = (InterfaceC0943O7) Assertions.checkNotNull(interfaceC0943O7);
        C1483WM c1483wm = (C1483WM) interfaceC0601J7;
        c1483wm.getClass();
        Assertions.checkNotNull(interfaceC0943O72);
        c1483wm.f16872f.add(interfaceC0943O72);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void addAudioOffloadListener(ExoPlayer.AudioOffloadListener audioOffloadListener) {
        this.audioOffloadListeners.add(audioOffloadListener);
    }

    @Override // androidx.media3.common.Player
    public void addListener(Player.Listener listener) {
        this.listeners.add((Player.Listener) Assertions.checkNotNull(listener));
    }

    @Override // androidx.media3.common.Player
    public void addMediaItems(int i, List<MediaItem> list) {
        verifyApplicationThread();
        addMediaSources(i, createMediaSources(list));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void addMediaSource(InterfaceC13238tY0 interfaceC13238tY0) {
        verifyApplicationThread();
        addMediaSources(Collections.singletonList(interfaceC13238tY0));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void addMediaSources(List<InterfaceC13238tY0> list) {
        verifyApplicationThread();
        addMediaSources(this.mediaSourceHolderSnapshots.size(), list);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.AudioComponent
    public void clearAuxEffectInfo() {
        verifyApplicationThread();
        setAuxEffectInfo(new AuxEffectInfo(0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.VideoComponent
    public void clearCameraMotionListener(InterfaceC1384Ut interfaceC1384Ut) {
        verifyApplicationThread();
        if (this.cameraMotionListener != interfaceC1384Ut) {
            return;
        }
        C13940xp1 createMessageInternal = createMessageInternal(this.frameMetadataListener);
        createMessageInternal.m35874e(8);
        createMessageInternal.m35873d(null);
        createMessageInternal.m35872c();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.VideoComponent
    public void clearVideoFrameMetadataListener(Um2 um2) {
        verifyApplicationThread();
        if (this.videoFrameMetadataListener != um2) {
            return;
        }
        C13940xp1 createMessageInternal = createMessageInternal(this.frameMetadataListener);
        createMessageInternal.m35874e(7);
        createMessageInternal.m35873d(null);
        createMessageInternal.m35872c();
    }

    @Override // androidx.media3.common.Player
    public void clearVideoSurface() {
        verifyApplicationThread();
        removeSurfaceCallbacks();
        setVideoOutputInternal(null);
        maybeNotifySurfaceSizeChanged(0, 0);
    }

    @Override // androidx.media3.common.Player
    public void clearVideoSurfaceHolder(SurfaceHolder surfaceHolder) {
        verifyApplicationThread();
        if (surfaceHolder == null || surfaceHolder != this.surfaceHolder) {
            return;
        }
        clearVideoSurface();
    }

    @Override // androidx.media3.common.Player
    public void clearVideoSurfaceView(SurfaceView surfaceView) {
        verifyApplicationThread();
        clearVideoSurfaceHolder(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // androidx.media3.common.Player
    public void clearVideoTextureView(TextureView textureView) {
        verifyApplicationThread();
        if (textureView == null || textureView != this.textureView) {
            return;
        }
        clearVideoSurface();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public C13940xp1 createMessage(InterfaceC13777wp1 interfaceC13777wp1) {
        verifyApplicationThread();
        return createMessageInternal(interfaceC13777wp1);
    }

    @Override // androidx.media3.common.Player
    @Deprecated
    public void decreaseDeviceVolume() {
        verifyApplicationThread();
        C11366i12 c11366i12 = this.streamVolumeManager;
        if (c11366i12 != null) {
            AudioManager audioManager = c11366i12.f46776d;
            if (c11366i12.f46779g <= (Util.SDK_INT >= 28 ? audioManager.getStreamMinVolume(c11366i12.f46778f) : 0)) {
                return;
            }
            audioManager.adjustStreamVolume(c11366i12.f46778f, -1, 1);
            c11366i12.m30164c();
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public InterfaceC0601J7 getAnalyticsCollector() {
        verifyApplicationThread();
        return this.analyticsCollector;
    }

    @Override // androidx.media3.common.Player
    public Looper getApplicationLooper() {
        return this.applicationLooper;
    }

    @Override // androidx.media3.common.Player
    public AudioAttributes getAudioAttributes() {
        verifyApplicationThread();
        return this.audioAttributes;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @Deprecated
    public ExoPlayer.AudioComponent getAudioComponent() {
        verifyApplicationThread();
        return this;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public C0552IM getAudioDecoderCounters() {
        verifyApplicationThread();
        return this.audioDecoderCounters;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public Format getAudioFormat() {
        verifyApplicationThread();
        return this.audioFormat;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.AudioComponent
    public int getAudioSessionId() {
        verifyApplicationThread();
        return this.audioSessionId;
    }

    @Override // androidx.media3.common.Player
    public Player.Commands getAvailableCommands() {
        verifyApplicationThread();
        return this.availableCommands;
    }

    @Override // androidx.media3.common.Player
    public long getBufferedPosition() {
        verifyApplicationThread();
        if (!isPlayingAd()) {
            return getContentBufferedPosition();
        }
        C9979Yo1 c9979Yo1 = this.playbackInfo;
        return c9979Yo1.f18835k.equals(c9979Yo1.f18826b) ? Util.usToMs(this.playbackInfo.f18841q) : getDuration();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public Clock getClock() {
        return this.clock;
    }

    @Override // androidx.media3.common.Player
    public long getContentBufferedPosition() {
        verifyApplicationThread();
        if (this.playbackInfo.f18825a.isEmpty()) {
            return this.maskingWindowPositionMs;
        }
        C9979Yo1 c9979Yo1 = this.playbackInfo;
        if (c9979Yo1.f18835k.f56199d != c9979Yo1.f18826b.f56199d) {
            return c9979Yo1.f18825a.getWindow(getCurrentMediaItemIndex(), this.window).getDurationMs();
        }
        long j = c9979Yo1.f18841q;
        if (this.playbackInfo.f18835k.m33837b()) {
            C9979Yo1 c9979Yo12 = this.playbackInfo;
            Timeline.Period periodByUid = c9979Yo12.f18825a.getPeriodByUid(c9979Yo12.f18835k.f56196a, this.period);
            long adGroupTimeUs = periodByUid.getAdGroupTimeUs(this.playbackInfo.f18835k.f56197b);
            j = adGroupTimeUs == Long.MIN_VALUE ? periodByUid.durationUs : adGroupTimeUs;
        }
        C9979Yo1 c9979Yo13 = this.playbackInfo;
        return Util.usToMs(periodPositionUsToWindowPositionUs(c9979Yo13.f18825a, c9979Yo13.f18835k, j));
    }

    @Override // androidx.media3.common.Player
    public long getContentPosition() {
        verifyApplicationThread();
        return getContentPositionInternal(this.playbackInfo);
    }

    @Override // androidx.media3.common.Player
    public int getCurrentAdGroupIndex() {
        verifyApplicationThread();
        if (isPlayingAd()) {
            return this.playbackInfo.f18826b.f56197b;
        }
        return -1;
    }

    @Override // androidx.media3.common.Player
    public int getCurrentAdIndexInAdGroup() {
        verifyApplicationThread();
        if (isPlayingAd()) {
            return this.playbackInfo.f18826b.f56198c;
        }
        return -1;
    }

    @Override // androidx.media3.common.Player
    public CueGroup getCurrentCues() {
        verifyApplicationThread();
        return this.currentCueGroup;
    }

    @Override // androidx.media3.common.Player
    public int getCurrentMediaItemIndex() {
        verifyApplicationThread();
        int currentWindowIndexInternal = getCurrentWindowIndexInternal(this.playbackInfo);
        if (currentWindowIndexInternal == -1) {
            return 0;
        }
        return currentWindowIndexInternal;
    }

    @Override // androidx.media3.common.Player
    public int getCurrentPeriodIndex() {
        verifyApplicationThread();
        if (this.playbackInfo.f18825a.isEmpty()) {
            return this.maskingPeriodIndex;
        }
        C9979Yo1 c9979Yo1 = this.playbackInfo;
        return c9979Yo1.f18825a.getIndexOfPeriod(c9979Yo1.f18826b.f56196a);
    }

    @Override // androidx.media3.common.Player
    public long getCurrentPosition() {
        verifyApplicationThread();
        return Util.usToMs(getCurrentPositionUsInternal(this.playbackInfo));
    }

    @Override // androidx.media3.common.Player
    public Timeline getCurrentTimeline() {
        verifyApplicationThread();
        return this.playbackInfo.f18825a;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public Vc2 getCurrentTrackGroups() {
        verifyApplicationThread();
        return this.playbackInfo.f18832h;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public C10315bd2 getCurrentTrackSelections() {
        verifyApplicationThread();
        return new C10315bd2(this.playbackInfo.f18833i.f45715c);
    }

    @Override // androidx.media3.common.Player
    public Tracks getCurrentTracks() {
        verifyApplicationThread();
        return this.playbackInfo.f18833i.f45716d;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @Deprecated
    public ExoPlayer.DeviceComponent getDeviceComponent() {
        verifyApplicationThread();
        return this;
    }

    @Override // androidx.media3.common.Player
    public DeviceInfo getDeviceInfo() {
        verifyApplicationThread();
        return this.deviceInfo;
    }

    @Override // androidx.media3.common.Player
    public int getDeviceVolume() {
        verifyApplicationThread();
        C11366i12 c11366i12 = this.streamVolumeManager;
        if (c11366i12 != null) {
            return c11366i12.f46779g;
        }
        return 0;
    }

    @Override // androidx.media3.common.Player
    public long getDuration() {
        verifyApplicationThread();
        if (!isPlayingAd()) {
            return getContentDuration();
        }
        C9979Yo1 c9979Yo1 = this.playbackInfo;
        C12912rY0 c12912rY0 = c9979Yo1.f18826b;
        c9979Yo1.f18825a.getPeriodByUid(c12912rY0.f56196a, this.period);
        return Util.usToMs(this.period.getAdDurationUs(c12912rY0.f56197b, c12912rY0.f56198c));
    }

    @Override // androidx.media3.common.Player
    public long getMaxSeekToPreviousPosition() {
        verifyApplicationThread();
        return this.maxSeekToPreviousPositionMs;
    }

    @Override // androidx.media3.common.Player
    public MediaMetadata getMediaMetadata() {
        verifyApplicationThread();
        return this.mediaMetadata;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean getPauseAtEndOfMediaItems() {
        verifyApplicationThread();
        return this.pauseAtEndOfMediaItems;
    }

    @Override // androidx.media3.common.Player
    public boolean getPlayWhenReady() {
        verifyApplicationThread();
        return this.playbackInfo.f18836l;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public Looper getPlaybackLooper() {
        return this.internalPlayer.getPlaybackLooper();
    }

    @Override // androidx.media3.common.Player
    public PlaybackParameters getPlaybackParameters() {
        verifyApplicationThread();
        return this.playbackInfo.f18839o;
    }

    @Override // androidx.media3.common.Player
    public int getPlaybackState() {
        verifyApplicationThread();
        return this.playbackInfo.f18829e;
    }

    @Override // androidx.media3.common.Player
    public int getPlaybackSuppressionReason() {
        verifyApplicationThread();
        return this.playbackInfo.f18838n;
    }

    @Override // androidx.media3.common.Player
    public MediaMetadata getPlaylistMetadata() {
        verifyApplicationThread();
        return this.playlistMetadata;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public ExoPlayer.PreloadConfiguration getPreloadConfiguration() {
        return this.preloadConfiguration;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public TG1 getRenderer(int i) {
        verifyApplicationThread();
        return this.renderers[i];
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int getRendererCount() {
        verifyApplicationThread();
        return this.renderers.length;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public int getRendererType(int i) {
        verifyApplicationThread();
        return ((AbstractC0578Im) this.renderers[i]).f6582b;
    }

    @Override // androidx.media3.common.Player
    public int getRepeatMode() {
        verifyApplicationThread();
        return this.repeatMode;
    }

    @Override // androidx.media3.common.Player
    public long getSeekBackIncrement() {
        verifyApplicationThread();
        return this.seekBackIncrementMs;
    }

    @Override // androidx.media3.common.Player
    public long getSeekForwardIncrement() {
        verifyApplicationThread();
        return this.seekForwardIncrementMs;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public WO1 getSeekParameters() {
        verifyApplicationThread();
        return this.seekParameters;
    }

    @Override // androidx.media3.common.Player
    public boolean getShuffleModeEnabled() {
        verifyApplicationThread();
        return this.shuffleModeEnabled;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.AudioComponent
    public boolean getSkipSilenceEnabled() {
        verifyApplicationThread();
        return this.skipSilenceEnabled;
    }

    @Override // androidx.media3.common.Player
    public Size getSurfaceSize() {
        verifyApplicationThread();
        return this.surfaceSize;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @Deprecated
    public ExoPlayer.TextComponent getTextComponent() {
        verifyApplicationThread();
        return this;
    }

    @Override // androidx.media3.common.Player
    public long getTotalBufferedDuration() {
        verifyApplicationThread();
        return Util.usToMs(this.playbackInfo.f18842r);
    }

    @Override // androidx.media3.common.Player
    public TrackSelectionParameters getTrackSelectionParameters() {
        verifyApplicationThread();
        return ((C7804oQ) this.trackSelector).m32989d();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public AbstractC10968fd2 getTrackSelector() {
        verifyApplicationThread();
        return this.trackSelector;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.VideoComponent
    public int getVideoChangeFrameRateStrategy() {
        verifyApplicationThread();
        return this.videoChangeFrameRateStrategy;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @Deprecated
    public ExoPlayer.VideoComponent getVideoComponent() {
        verifyApplicationThread();
        return this;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public C0552IM getVideoDecoderCounters() {
        verifyApplicationThread();
        return this.videoDecoderCounters;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public Format getVideoFormat() {
        verifyApplicationThread();
        return this.videoFormat;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.VideoComponent
    public int getVideoScalingMode() {
        verifyApplicationThread();
        return this.videoScalingMode;
    }

    @Override // androidx.media3.common.Player
    public VideoSize getVideoSize() {
        verifyApplicationThread();
        return this.videoSize;
    }

    @Override // androidx.media3.common.Player
    public float getVolume() {
        verifyApplicationThread();
        return this.volume;
    }

    @Override // androidx.media3.common.Player
    @Deprecated
    public void increaseDeviceVolume() {
        verifyApplicationThread();
        C11366i12 c11366i12 = this.streamVolumeManager;
        if (c11366i12 != null) {
            int i = c11366i12.f46779g;
            AudioManager audioManager = c11366i12.f46776d;
            if (i >= audioManager.getStreamMaxVolume(c11366i12.f46778f)) {
                return;
            }
            audioManager.adjustStreamVolume(c11366i12.f46778f, 1, 1);
            c11366i12.m30164c();
        }
    }

    @Override // androidx.media3.common.Player
    public boolean isDeviceMuted() {
        verifyApplicationThread();
        C11366i12 c11366i12 = this.streamVolumeManager;
        if (c11366i12 != null) {
            return c11366i12.f46780h;
        }
        return false;
    }

    @Override // androidx.media3.common.Player
    public boolean isLoading() {
        verifyApplicationThread();
        return this.playbackInfo.f18831g;
    }

    @Override // androidx.media3.common.Player
    public boolean isPlayingAd() {
        verifyApplicationThread();
        return this.playbackInfo.f18826b.m33837b();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean isReleased() {
        verifyApplicationThread();
        return this.playerReleased;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean isSleepingForOffload() {
        verifyApplicationThread();
        return this.playbackInfo.f18840p;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public boolean isTunnelingEnabled() {
        verifyApplicationThread();
        for (VG1 vg1 : this.playbackInfo.f18833i.f45714b) {
            if (vg1 != null && vg1.f16176b) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.common.Player
    public void moveMediaItems(int i, int i2, int i3) {
        verifyApplicationThread();
        Assertions.checkArgument(i >= 0 && i <= i2 && i3 >= 0);
        int size = this.mediaSourceHolderSnapshots.size();
        int min = Math.min(i2, size);
        int min2 = Math.min(i3, size - (min - i));
        if (i >= size || i == min || i == min2) {
            return;
        }
        Timeline currentTimeline = getCurrentTimeline();
        this.pendingOperationAcks++;
        Util.moveItems(this.mediaSourceHolderSnapshots, i, min, min2);
        Timeline createMaskingTimeline = createMaskingTimeline();
        C9979Yo1 c9979Yo1 = this.playbackInfo;
        C9979Yo1 maskTimelineAndPosition = maskTimelineAndPosition(c9979Yo1, createMaskingTimeline, getPeriodPositionUsAfterTimelineChanged(currentTimeline, createMaskingTimeline, getCurrentWindowIndexInternal(c9979Yo1), getContentPositionInternal(this.playbackInfo)));
        this.internalPlayer.moveMediaSources(i, min, min2, this.shuffleOrder);
        updatePlaybackInfo(maskTimelineAndPosition, 0, false, 5, C1848C.TIME_UNSET, -1, false);
    }

    @Override // androidx.media3.common.Player
    public void prepare() {
        verifyApplicationThread();
        boolean playWhenReady = getPlayWhenReady();
        int m4771d = this.audioFocusManager.m4771d(2, playWhenReady);
        updatePlayWhenReady(playWhenReady, m4771d, getPlayWhenReadyChangeReason(m4771d));
        C9979Yo1 c9979Yo1 = this.playbackInfo;
        if (c9979Yo1.f18829e != 1) {
            return;
        }
        C9979Yo1 m8688e = c9979Yo1.m8688e(null);
        C9979Yo1 m8690g = m8688e.m8690g(m8688e.f18825a.isEmpty() ? 4 : 2);
        this.pendingOperationAcks++;
        this.internalPlayer.prepare();
        updatePlaybackInfo(m8690g, 1, false, 5, C1848C.TIME_UNSET, -1, false);
    }

    @Override // androidx.media3.common.Player
    public void release() {
        C7469jQ c7469jQ;
        C6758iQ c6758iQ;
        C7623lf c7623lf;
        AudioTrack audioTrack;
        Log.m10130i(TAG, "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.4.1] [" + Util.DEVICE_DEBUG_INFO + "] [" + MediaLibraryInfo.registeredModules() + C5126m4.j.f36039e);
        verifyApplicationThread();
        if (Util.SDK_INT < 21 && (audioTrack = this.keepSessionIdAudioTrack) != null) {
            audioTrack.release();
            this.keepSessionIdAudioTrack = null;
        }
        this.audioBecomingNoisyManager.m36347a(false);
        C11366i12 c11366i12 = this.streamVolumeManager;
        if (c11366i12 != null && (c7623lf = c11366i12.f46777e) != null) {
            try {
                c11366i12.f46773a.unregisterReceiver(c7623lf);
            } catch (RuntimeException e) {
                Log.m10133w("StreamVolumeManager", "Error unregistering stream volume receiver", e);
            }
            c11366i12.f46777e = null;
        }
        Vq2 vq2 = this.wakeLockManager;
        vq2.f16511d = false;
        PowerManager.WakeLock wakeLock = vq2.f16509b;
        if (wakeLock != null) {
            wakeLock.release();
        }
        Zs2 zs2 = this.wifiLockManager;
        zs2.f19662d = false;
        WifiManager.WifiLock wifiLock = zs2.f19660b;
        if (wifiLock != null) {
            wifiLock.release();
        }
        C0852Mj c0852Mj = this.audioFocusManager;
        c0852Mj.f9575c = null;
        c0852Mj.m4768a();
        c0852Mj.m4770c(0);
        if (!this.internalPlayer.release()) {
            this.listeners.sendEvent(10, new C1878h());
        }
        this.listeners.release();
        this.playbackInfoUpdateHandler.removeCallbacksAndMessages(null);
        InterfaceC1376Ul interfaceC1376Ul = this.bandwidthMeter;
        InterfaceC0601J7 interfaceC0601J7 = this.analyticsCollector;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((C7885pN) interfaceC1376Ul).f54771b.f11278a;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C1249Sl c1249Sl = (C1249Sl) it.next();
            if (c1249Sl.f14110b == interfaceC0601J7) {
                c1249Sl.f14111c = true;
                copyOnWriteArrayList.remove(c1249Sl);
            }
        }
        C9979Yo1 c9979Yo1 = this.playbackInfo;
        if (c9979Yo1.f18840p) {
            this.playbackInfo = c9979Yo1.m8684a();
        }
        C9979Yo1 m8690g = this.playbackInfo.m8690g(1);
        this.playbackInfo = m8690g;
        C9979Yo1 m8685b = m8690g.m8685b(m8690g.f18826b);
        this.playbackInfo = m8685b;
        m8685b.f18841q = m8685b.f18843s;
        this.playbackInfo.f18842r = 0L;
        C1483WM c1483wm = (C1483WM) this.analyticsCollector;
        ((HandlerWrapper) Assertions.checkStateNotNull(c1483wm.f16874h)).post(new RunnableC7512k5(c1483wm, 23));
        C7804oQ c7804oQ = (C7804oQ) this.trackSelector;
        synchronized (c7804oQ.f53975c) {
            try {
                if (Util.SDK_INT >= 32 && (c7469jQ = c7804oQ.f53980h) != null && (c6758iQ = c7469jQ.f49991d) != null && c7469jQ.f49990c != null) {
                    c7469jQ.f49988a.removeOnSpatializerStateChangedListener(c6758iQ);
                    ((Handler) Util.castNonNull(c7469jQ.f49990c)).removeCallbacksAndMessages(null);
                    c7469jQ.f49990c = null;
                    c7469jQ.f49991d = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c7804oQ.f45084a = null;
        c7804oQ.f45085b = null;
        removeSurfaceCallbacks();
        Surface surface = this.ownedSurface;
        if (surface != null) {
            surface.release();
            this.ownedSurface = null;
        }
        if (this.isPriorityTaskManagerRegistered) {
            ((PriorityTaskManager) Assertions.checkNotNull(this.priorityTaskManager)).remove(this.priority);
            this.isPriorityTaskManagerRegistered = false;
        }
        this.currentCueGroup = CueGroup.EMPTY_TIME_ZERO;
        this.playerReleased = true;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void removeAnalyticsListener(InterfaceC0943O7 interfaceC0943O7) {
        verifyApplicationThread();
        InterfaceC0601J7 interfaceC0601J7 = this.analyticsCollector;
        ((C1483WM) interfaceC0601J7).f16872f.remove((InterfaceC0943O7) Assertions.checkNotNull(interfaceC0943O7));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void removeAudioOffloadListener(ExoPlayer.AudioOffloadListener audioOffloadListener) {
        verifyApplicationThread();
        this.audioOffloadListeners.remove(audioOffloadListener);
    }

    @Override // androidx.media3.common.Player
    public void removeListener(Player.Listener listener) {
        verifyApplicationThread();
        this.listeners.remove((Player.Listener) Assertions.checkNotNull(listener));
    }

    @Override // androidx.media3.common.Player
    public void removeMediaItems(int i, int i2) {
        verifyApplicationThread();
        Assertions.checkArgument(i >= 0 && i2 >= i);
        int size = this.mediaSourceHolderSnapshots.size();
        int min = Math.min(i2, size);
        if (i >= size || i == min) {
            return;
        }
        C9979Yo1 removeMediaItemsInternal = removeMediaItemsInternal(this.playbackInfo, i, min);
        updatePlaybackInfo(removeMediaItemsInternal, 0, !removeMediaItemsInternal.f18826b.f56196a.equals(this.playbackInfo.f18826b.f56196a), 4, getCurrentPositionUsInternal(removeMediaItemsInternal), -1, false);
    }

    @Override // androidx.media3.common.Player
    public void replaceMediaItems(int i, int i2, List<MediaItem> list) {
        verifyApplicationThread();
        Assertions.checkArgument(i >= 0 && i2 >= i);
        int size = this.mediaSourceHolderSnapshots.size();
        if (i > size) {
            return;
        }
        int min = Math.min(i2, size);
        if (canUpdateMediaSourcesWithMediaItems(i, min, list)) {
            updateMediaSourcesWithMediaItems(i, min, list);
            return;
        }
        List<InterfaceC13238tY0> createMediaSources = createMediaSources(list);
        if (this.mediaSourceHolderSnapshots.isEmpty()) {
            setMediaSources(createMediaSources, this.maskingWindowIndex == -1);
        } else {
            C9979Yo1 removeMediaItemsInternal = removeMediaItemsInternal(addMediaSourcesInternal(this.playbackInfo, min, createMediaSources), i, min);
            updatePlaybackInfo(removeMediaItemsInternal, 0, !removeMediaItemsInternal.f18826b.f56196a.equals(this.playbackInfo.f18826b.f56196a), 4, getCurrentPositionUsInternal(removeMediaItemsInternal), -1, false);
        }
    }

    @Override // androidx.media3.common.BasePlayer
    public void seekTo(int i, long j, int i2, boolean z) {
        verifyApplicationThread();
        if (i == -1) {
            return;
        }
        Assertions.checkArgument(i >= 0);
        Timeline timeline = this.playbackInfo.f18825a;
        if (timeline.isEmpty() || i < timeline.getWindowCount()) {
            C1483WM c1483wm = (C1483WM) this.analyticsCollector;
            if (!c1483wm.f16875i) {
                C0877N7 m7904a = c1483wm.m7904a();
                c1483wm.f16875i = true;
                c1483wm.m7909k(m7904a, -1, new C1224SM(1));
            }
            this.pendingOperationAcks++;
            if (isPlayingAd()) {
                Log.m10132w(TAG, "seekTo ignored because an ad is playing");
                ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate = new ExoPlayerImplInternal.PlaybackInfoUpdate(this.playbackInfo);
                playbackInfoUpdate.incrementPendingOperationAcks(1);
                this.playbackInfoUpdateListener.onPlaybackInfoUpdate(playbackInfoUpdate);
                return;
            }
            C9979Yo1 c9979Yo1 = this.playbackInfo;
            int i3 = c9979Yo1.f18829e;
            if (i3 == 3 || (i3 == 4 && !timeline.isEmpty())) {
                c9979Yo1 = this.playbackInfo.m8690g(2);
            }
            int currentMediaItemIndex = getCurrentMediaItemIndex();
            C9979Yo1 maskTimelineAndPosition = maskTimelineAndPosition(c9979Yo1, timeline, maskWindowPositionMsOrGetPeriodPositionUs(timeline, i, j));
            this.internalPlayer.seekTo(timeline, i, Util.msToUs(j));
            updatePlaybackInfo(maskTimelineAndPosition, 0, true, 1, getCurrentPositionUsInternal(maskTimelineAndPosition), currentMediaItemIndex, z);
        }
    }

    @Override // androidx.media3.common.Player
    public void setAudioAttributes(AudioAttributes audioAttributes, boolean z) {
        int streamTypeForAudioUsage;
        verifyApplicationThread();
        if (this.playerReleased) {
            return;
        }
        if (!Util.areEqual(this.audioAttributes, audioAttributes)) {
            this.audioAttributes = audioAttributes;
            sendRendererMessage(1, 3, audioAttributes);
            C11366i12 c11366i12 = this.streamVolumeManager;
            if (c11366i12 != null && c11366i12.f46778f != (streamTypeForAudioUsage = Util.getStreamTypeForAudioUsage(audioAttributes.usage))) {
                c11366i12.f46778f = streamTypeForAudioUsage;
                c11366i12.m30164c();
                c11366i12.f46775c.onStreamTypeChanged(streamTypeForAudioUsage);
            }
            this.listeners.queueEvent(20, new C1872b(audioAttributes, 1));
        }
        this.audioFocusManager.m4769b(z ? audioAttributes : null);
        this.trackSelector.mo29493a(audioAttributes);
        boolean playWhenReady = getPlayWhenReady();
        int m4771d = this.audioFocusManager.m4771d(getPlaybackState(), playWhenReady);
        updatePlayWhenReady(playWhenReady, m4771d, getPlayWhenReadyChangeReason(m4771d));
        this.listeners.flushEvents();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.AudioComponent
    public void setAudioSessionId(int i) {
        verifyApplicationThread();
        if (this.audioSessionId == i) {
            return;
        }
        if (i == 0) {
            i = Util.SDK_INT < 21 ? initializeKeepSessionIdAudioTrack(0) : Util.generateAudioSessionIdV21(this.applicationContext);
        } else if (Util.SDK_INT < 21) {
            initializeKeepSessionIdAudioTrack(i);
        }
        this.audioSessionId = i;
        sendRendererMessage(1, 10, Integer.valueOf(i));
        sendRendererMessage(2, 10, Integer.valueOf(i));
        this.listeners.sendEvent(21, new C1877g(i, 0));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.AudioComponent
    public void setAuxEffectInfo(AuxEffectInfo auxEffectInfo) {
        verifyApplicationThread();
        sendRendererMessage(1, 6, auxEffectInfo);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.VideoComponent
    public void setCameraMotionListener(InterfaceC1384Ut interfaceC1384Ut) {
        verifyApplicationThread();
        this.cameraMotionListener = interfaceC1384Ut;
        C13940xp1 createMessageInternal = createMessageInternal(this.frameMetadataListener);
        createMessageInternal.m35874e(8);
        createMessageInternal.m35873d(interfaceC1384Ut);
        createMessageInternal.m35872c();
    }

    @Override // androidx.media3.common.Player
    @Deprecated
    public void setDeviceMuted(boolean z) {
        verifyApplicationThread();
        C11366i12 c11366i12 = this.streamVolumeManager;
        if (c11366i12 != null) {
            c11366i12.m30163b(1, z);
        }
    }

    @Override // androidx.media3.common.Player
    @Deprecated
    public void setDeviceVolume(int i) {
        verifyApplicationThread();
        C11366i12 c11366i12 = this.streamVolumeManager;
        if (c11366i12 != null) {
            AudioManager audioManager = c11366i12.f46776d;
            if (i < (Util.SDK_INT >= 28 ? audioManager.getStreamMinVolume(c11366i12.f46778f) : 0) || i > audioManager.getStreamMaxVolume(c11366i12.f46778f)) {
                return;
            }
            audioManager.setStreamVolume(c11366i12.f46778f, i, 1);
            c11366i12.m30164c();
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setForegroundMode(boolean z) {
        verifyApplicationThread();
        if (this.foregroundMode != z) {
            this.foregroundMode = z;
            if (this.internalPlayer.setForegroundMode(z)) {
                return;
            }
            stopInternal(new ExoPlaybackException(2, new ExoTimeoutException(2), 1003));
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setHandleAudioBecomingNoisy(boolean z) {
        verifyApplicationThread();
        if (this.playerReleased) {
            return;
        }
        this.audioBecomingNoisyManager.m36347a(z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setImageOutput(ImageOutput imageOutput) {
        verifyApplicationThread();
        sendRendererMessage(4, 15, imageOutput);
    }

    @Override // androidx.media3.common.Player
    public void setMediaItems(List<MediaItem> list, boolean z) {
        verifyApplicationThread();
        setMediaSources(createMediaSources(list), z);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setMediaSource(InterfaceC13238tY0 interfaceC13238tY0) {
        verifyApplicationThread();
        setMediaSources(Collections.singletonList(interfaceC13238tY0));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setMediaSources(List<InterfaceC13238tY0> list) {
        verifyApplicationThread();
        setMediaSources(list, true);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setPauseAtEndOfMediaItems(boolean z) {
        verifyApplicationThread();
        if (this.pauseAtEndOfMediaItems == z) {
            return;
        }
        this.pauseAtEndOfMediaItems = z;
        this.internalPlayer.setPauseAtEndOfWindow(z);
    }

    @Override // androidx.media3.common.Player
    public void setPlayWhenReady(boolean z) {
        verifyApplicationThread();
        int m4771d = this.audioFocusManager.m4771d(getPlaybackState(), z);
        updatePlayWhenReady(z, m4771d, getPlayWhenReadyChangeReason(m4771d));
    }

    @Override // androidx.media3.common.Player
    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        verifyApplicationThread();
        if (playbackParameters == null) {
            playbackParameters = PlaybackParameters.DEFAULT;
        }
        if (this.playbackInfo.f18839o.equals(playbackParameters)) {
            return;
        }
        C9979Yo1 m8689f = this.playbackInfo.m8689f(playbackParameters);
        this.pendingOperationAcks++;
        this.internalPlayer.setPlaybackParameters(playbackParameters);
        updatePlaybackInfo(m8689f, 0, false, 5, C1848C.TIME_UNSET, -1, false);
    }

    @Override // androidx.media3.common.Player
    public void setPlaylistMetadata(MediaMetadata mediaMetadata) {
        verifyApplicationThread();
        Assertions.checkNotNull(mediaMetadata);
        if (mediaMetadata.equals(this.playlistMetadata)) {
            return;
        }
        this.playlistMetadata = mediaMetadata;
        this.listeners.sendEvent(15, new C1880j(this, 0));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setPreferredAudioDevice(AudioDeviceInfo audioDeviceInfo) {
        verifyApplicationThread();
        sendRendererMessage(1, 12, audioDeviceInfo);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setPreloadConfiguration(ExoPlayer.PreloadConfiguration preloadConfiguration) {
        verifyApplicationThread();
        if (this.preloadConfiguration.equals(preloadConfiguration)) {
            return;
        }
        this.preloadConfiguration = preloadConfiguration;
        this.internalPlayer.setPreloadConfiguration(preloadConfiguration);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setPriority(int i) {
        verifyApplicationThread();
        if (this.priority == i) {
            return;
        }
        if (this.isPriorityTaskManagerRegistered) {
            PriorityTaskManager priorityTaskManager = (PriorityTaskManager) Assertions.checkNotNull(this.priorityTaskManager);
            priorityTaskManager.add(i);
            priorityTaskManager.remove(this.priority);
        }
        this.priority = i;
        sendRendererMessage(16, Integer.valueOf(i));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setPriorityTaskManager(PriorityTaskManager priorityTaskManager) {
        verifyApplicationThread();
        if (Util.areEqual(this.priorityTaskManager, priorityTaskManager)) {
            return;
        }
        if (this.isPriorityTaskManagerRegistered) {
            ((PriorityTaskManager) Assertions.checkNotNull(this.priorityTaskManager)).remove(this.priority);
        }
        if (priorityTaskManager == null || !isLoading()) {
            this.isPriorityTaskManagerRegistered = false;
        } else {
            priorityTaskManager.add(this.priority);
            this.isPriorityTaskManagerRegistered = true;
        }
        this.priorityTaskManager = priorityTaskManager;
    }

    @Override // androidx.media3.common.Player
    public void setRepeatMode(int i) {
        verifyApplicationThread();
        if (this.repeatMode != i) {
            this.repeatMode = i;
            this.internalPlayer.setRepeatMode(i);
            this.listeners.queueEvent(8, new C1877g(i, 1));
            updateAvailableCommands();
            this.listeners.flushEvents();
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setSeekParameters(WO1 wo1) {
        verifyApplicationThread();
        if (wo1 == null) {
            wo1 = WO1.f16931c;
        }
        if (this.seekParameters.equals(wo1)) {
            return;
        }
        this.seekParameters = wo1;
        this.internalPlayer.setSeekParameters(wo1);
    }

    @Override // androidx.media3.common.Player
    public void setShuffleModeEnabled(boolean z) {
        verifyApplicationThread();
        if (this.shuffleModeEnabled != z) {
            this.shuffleModeEnabled = z;
            this.internalPlayer.setShuffleModeEnabled(z);
            this.listeners.queueEvent(9, new C1874d(z, 1));
            updateAvailableCommands();
            this.listeners.flushEvents();
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setShuffleOrder(WT1 wt1) {
        verifyApplicationThread();
        Assertions.checkArgument(((VT1) wt1).f16271b.length == this.mediaSourceHolderSnapshots.size());
        this.shuffleOrder = wt1;
        Timeline createMaskingTimeline = createMaskingTimeline();
        C9979Yo1 maskTimelineAndPosition = maskTimelineAndPosition(this.playbackInfo, createMaskingTimeline, maskWindowPositionMsOrGetPeriodPositionUs(createMaskingTimeline, getCurrentMediaItemIndex(), getCurrentPosition()));
        this.pendingOperationAcks++;
        this.internalPlayer.setShuffleOrder(wt1);
        updatePlaybackInfo(maskTimelineAndPosition, 0, false, 5, C1848C.TIME_UNSET, -1, false);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.AudioComponent
    public void setSkipSilenceEnabled(boolean z) {
        verifyApplicationThread();
        if (this.skipSilenceEnabled == z) {
            return;
        }
        this.skipSilenceEnabled = z;
        sendRendererMessage(1, 9, Boolean.valueOf(z));
        this.listeners.sendEvent(23, new C1874d(z, 0));
    }

    public void setThrowsWhenUsingWrongThread(boolean z) {
        this.throwsWhenUsingWrongThread = z;
        this.listeners.setThrowsWhenUsingWrongThread(z);
        InterfaceC0601J7 interfaceC0601J7 = this.analyticsCollector;
        if (interfaceC0601J7 instanceof C1483WM) {
            ((C1483WM) interfaceC0601J7).f16872f.setThrowsWhenUsingWrongThread(z);
        }
    }

    @Override // androidx.media3.common.Player
    public void setTrackSelectionParameters(TrackSelectionParameters trackSelectionParameters) {
        verifyApplicationThread();
        this.trackSelector.getClass();
        if (trackSelectionParameters.equals(((C7804oQ) this.trackSelector).m32989d())) {
            return;
        }
        C7804oQ c7804oQ = (C7804oQ) this.trackSelector;
        if (trackSelectionParameters instanceof C6693hQ) {
            c7804oQ.getClass();
            c7804oQ.m32991i((C6693hQ) trackSelectionParameters);
        }
        C6627gQ c6627gQ = new C6627gQ(c7804oQ.m32989d());
        c6627gQ.m29770b(trackSelectionParameters);
        c7804oQ.m32991i(new C6693hQ(c6627gQ));
        this.listeners.sendEvent(19, new C1872b(trackSelectionParameters, 2));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.VideoComponent
    public void setVideoChangeFrameRateStrategy(int i) {
        verifyApplicationThread();
        if (this.videoChangeFrameRateStrategy == i) {
            return;
        }
        this.videoChangeFrameRateStrategy = i;
        sendRendererMessage(2, 5, Integer.valueOf(i));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setVideoEffects(List<Effect> list) {
        verifyApplicationThread();
        try {
            Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(VideoFrameProcessor.Factory.class);
            sendRendererMessage(2, 13, list);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            throw new IllegalStateException("Could not find required lib-effect dependencies.", e);
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.VideoComponent
    public void setVideoFrameMetadataListener(Um2 um2) {
        verifyApplicationThread();
        this.videoFrameMetadataListener = um2;
        C13940xp1 createMessageInternal = createMessageInternal(this.frameMetadataListener);
        createMessageInternal.m35874e(7);
        createMessageInternal.m35873d(um2);
        createMessageInternal.m35872c();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer, androidx.media3.exoplayer.ExoPlayer.VideoComponent
    public void setVideoScalingMode(int i) {
        verifyApplicationThread();
        this.videoScalingMode = i;
        sendRendererMessage(2, 4, Integer.valueOf(i));
    }

    @Override // androidx.media3.common.Player
    public void setVideoSurface(Surface surface) {
        verifyApplicationThread();
        removeSurfaceCallbacks();
        setVideoOutputInternal(surface);
        int i = surface == null ? 0 : -1;
        maybeNotifySurfaceSizeChanged(i, i);
    }

    @Override // androidx.media3.common.Player
    public void setVideoSurfaceHolder(SurfaceHolder surfaceHolder) {
        verifyApplicationThread();
        if (surfaceHolder == null) {
            clearVideoSurface();
            return;
        }
        removeSurfaceCallbacks();
        this.surfaceHolderSurfaceIsVideoOutput = true;
        this.surfaceHolder = surfaceHolder;
        surfaceHolder.addCallback(this.componentListener);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            setVideoOutputInternal(null);
            maybeNotifySurfaceSizeChanged(0, 0);
        } else {
            setVideoOutputInternal(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            maybeNotifySurfaceSizeChanged(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // androidx.media3.common.Player
    public void setVideoSurfaceView(SurfaceView surfaceView) {
        verifyApplicationThread();
        if (surfaceView instanceof Tm2) {
            removeSurfaceCallbacks();
            setVideoOutputInternal(surfaceView);
            setNonVideoOutputSurfaceHolderInternal(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof C11606jY1)) {
                setVideoSurfaceHolder(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            removeSurfaceCallbacks();
            this.sphericalGLSurfaceView = (C11606jY1) surfaceView;
            C13940xp1 createMessageInternal = createMessageInternal(this.frameMetadataListener);
            createMessageInternal.m35874e(10000);
            createMessageInternal.m35873d(this.sphericalGLSurfaceView);
            createMessageInternal.m35872c();
            this.sphericalGLSurfaceView.f50086a.add(this.componentListener);
            setVideoOutputInternal(this.sphericalGLSurfaceView.getVideoSurface());
            setNonVideoOutputSurfaceHolderInternal(surfaceView.getHolder());
        }
    }

    @Override // androidx.media3.common.Player
    public void setVideoTextureView(TextureView textureView) {
        verifyApplicationThread();
        if (textureView == null) {
            clearVideoSurface();
            return;
        }
        removeSurfaceCallbacks();
        this.textureView = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            Log.m10132w(TAG, "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.componentListener);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            setVideoOutputInternal(null);
            maybeNotifySurfaceSizeChanged(0, 0);
        } else {
            setSurfaceTextureInternal(surfaceTexture);
            maybeNotifySurfaceSizeChanged(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // androidx.media3.common.Player
    public void setVolume(float f) {
        verifyApplicationThread();
        final float constrainValue = Util.constrainValue(f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        if (this.volume == constrainValue) {
            return;
        }
        this.volume = constrainValue;
        sendVolumeToRenderers();
        this.listeners.sendEvent(22, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.e
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((Player.Listener) obj).onVolumeChanged(constrainValue);
            }
        });
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setWakeMode(int i) {
        verifyApplicationThread();
        if (i == 0) {
            this.wakeLockManager.m7754a(false);
            this.wifiLockManager.m9081a(false);
        } else if (i == 1) {
            this.wakeLockManager.m7754a(true);
            this.wifiLockManager.m9081a(false);
        } else {
            if (i != 2) {
                return;
            }
            this.wakeLockManager.m7754a(true);
            this.wifiLockManager.m9081a(true);
        }
    }

    @Override // androidx.media3.common.Player
    public void stop() {
        verifyApplicationThread();
        this.audioFocusManager.m4771d(1, getPlayWhenReady());
        stopInternal(null);
        this.currentCueGroup = new CueGroup(C11081gG1.f45491e, this.playbackInfo.f18843s);
    }

    private void sendRendererMessage(int i, int i2, Object obj) {
        for (TG1 tg1 : this.renderers) {
            if (i == -1 || ((AbstractC0578Im) tg1).f6582b == i) {
                C13940xp1 createMessageInternal = createMessageInternal(tg1);
                createMessageInternal.m35874e(i2);
                createMessageInternal.m35873d(obj);
                createMessageInternal.m35872c();
            }
        }
    }

    @Override // androidx.media3.common.Player
    public ExoPlaybackException getPlayerError() {
        verifyApplicationThread();
        return this.playbackInfo.f18830f;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void addMediaSource(int i, InterfaceC13238tY0 interfaceC13238tY0) {
        verifyApplicationThread();
        addMediaSources(i, Collections.singletonList(interfaceC13238tY0));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void addMediaSources(int i, List<InterfaceC13238tY0> list) {
        verifyApplicationThread();
        Assertions.checkArgument(i >= 0);
        int min = Math.min(i, this.mediaSourceHolderSnapshots.size());
        if (this.mediaSourceHolderSnapshots.isEmpty()) {
            setMediaSources(list, this.maskingWindowIndex == -1);
        } else {
            updatePlaybackInfo(addMediaSourcesInternal(this.playbackInfo, min, list), 0, false, 5, C1848C.TIME_UNSET, -1, false);
        }
    }

    @Override // androidx.media3.common.Player
    public void setMediaItems(List<MediaItem> list, int i, long j) {
        verifyApplicationThread();
        setMediaSources(createMediaSources(list), i, j);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setMediaSource(InterfaceC13238tY0 interfaceC13238tY0, long j) {
        verifyApplicationThread();
        setMediaSources(Collections.singletonList(interfaceC13238tY0), 0, j);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setMediaSources(List<InterfaceC13238tY0> list, boolean z) {
        verifyApplicationThread();
        setMediaSourcesInternal(list, -1, C1848C.TIME_UNSET, z);
    }

    @Override // androidx.media3.common.Player
    public void setDeviceMuted(boolean z, int i) {
        verifyApplicationThread();
        C11366i12 c11366i12 = this.streamVolumeManager;
        if (c11366i12 != null) {
            c11366i12.m30163b(i, z);
        }
    }

    @Override // androidx.media3.common.Player
    public void clearVideoSurface(Surface surface) {
        verifyApplicationThread();
        if (surface == null || surface != this.videoOutput) {
            return;
        }
        clearVideoSurface();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setMediaSources(List<InterfaceC13238tY0> list, int i, long j) {
        verifyApplicationThread();
        setMediaSourcesInternal(list, i, j, false);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    public void setMediaSource(InterfaceC13238tY0 interfaceC13238tY0, boolean z) {
        verifyApplicationThread();
        setMediaSources(Collections.singletonList(interfaceC13238tY0), z);
    }

    @Override // androidx.media3.common.Player
    public void decreaseDeviceVolume(int i) {
        verifyApplicationThread();
        C11366i12 c11366i12 = this.streamVolumeManager;
        if (c11366i12 != null) {
            AudioManager audioManager = c11366i12.f46776d;
            if (c11366i12.f46779g <= (Util.SDK_INT >= 28 ? audioManager.getStreamMinVolume(c11366i12.f46778f) : 0)) {
                return;
            }
            audioManager.adjustStreamVolume(c11366i12.f46778f, -1, i);
            c11366i12.m30164c();
        }
    }

    @Override // androidx.media3.common.Player
    public void increaseDeviceVolume(int i) {
        verifyApplicationThread();
        C11366i12 c11366i12 = this.streamVolumeManager;
        if (c11366i12 != null) {
            int i2 = c11366i12.f46779g;
            AudioManager audioManager = c11366i12.f46776d;
            if (i2 >= audioManager.getStreamMaxVolume(c11366i12.f46778f)) {
                return;
            }
            audioManager.adjustStreamVolume(c11366i12.f46778f, 1, i);
            c11366i12.m30164c();
        }
    }

    @Override // androidx.media3.common.Player
    public void setDeviceVolume(int i, int i2) {
        verifyApplicationThread();
        C11366i12 c11366i12 = this.streamVolumeManager;
        if (c11366i12 != null) {
            AudioManager audioManager = c11366i12.f46776d;
            if (i < (Util.SDK_INT >= 28 ? audioManager.getStreamMinVolume(c11366i12.f46778f) : 0) || i > audioManager.getStreamMaxVolume(c11366i12.f46778f)) {
                return;
            }
            audioManager.setStreamVolume(c11366i12.f46778f, i, i2);
            c11366i12.m30164c();
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @Deprecated
    public void prepare(InterfaceC13238tY0 interfaceC13238tY0) {
        verifyApplicationThread();
        setMediaSource(interfaceC13238tY0);
        prepare();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    @Deprecated
    public void prepare(InterfaceC13238tY0 interfaceC13238tY0, boolean z, boolean z2) {
        verifyApplicationThread();
        setMediaSource(interfaceC13238tY0, z);
        prepare();
    }
}
