package androidx.media3.exoplayer;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.C1848C;
import androidx.media3.common.Format;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.drm.DrmSession$DrmSessionException;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.AbstractC0578Im;
import p000.AbstractC10968fd2;
import p000.AbstractC12315ns0;
import p000.BZ1;
import p000.C1091QM;
import p000.C11081gG1;
import p000.C11131gd2;
import p000.C11500is0;
import p000.C11663js0;
import p000.C11851l01;
import p000.C12257nY0;
import p000.C12422oY0;
import p000.C12570pQ0;
import p000.C12733qQ0;
import p000.C12912rY0;
import p000.C13451up1;
import p000.C1353UO;
import p000.C13838x92;
import p000.C13940xp1;
import p000.C1416VO;
import p000.C1485WO;
import p000.C1749aP;
import p000.C2013cP;
import p000.C7804oQ;
import p000.C7885pN;
import p000.C8901Ep1;
import p000.C9979Yo1;
import p000.EY0;
import p000.FY0;
import p000.GX0;
import p000.GY0;
import p000.InterfaceC0601J7;
import p000.InterfaceC10558d40;
import p000.InterfaceC10805ed2;
import p000.InterfaceC11861l32;
import p000.InterfaceC11931lY0;
import p000.InterfaceC12094mY0;
import p000.InterfaceC12397oL1;
import p000.InterfaceC13614vp1;
import p000.InterfaceC1376Ul;
import p000.InterfaceC1682ZO;
import p000.LX0;
import p000.SG1;
import p000.TG1;
import p000.TP0;
import p000.UG1;
import p000.VG1;
import p000.VP0;
import p000.VT1;
import p000.Vc2;
import p000.WO1;
import p000.WP0;
import p000.WT1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class ExoPlayerImplInternal implements Handler.Callback, InterfaceC11931lY0, InterfaceC10805ed2, FY0, InterfaceC1682ZO, InterfaceC13614vp1 {
    private static final long BUFFERING_MAXIMUM_INTERVAL_MS = Util.usToMs(10000);
    private static final int MSG_ADD_MEDIA_SOURCES = 18;
    private static final int MSG_ATTEMPT_RENDERER_ERROR_RECOVERY = 25;
    private static final int MSG_DO_SOME_WORK = 2;
    private static final int MSG_MOVE_MEDIA_SOURCES = 19;
    private static final int MSG_PERIOD_PREPARED = 8;
    private static final int MSG_PLAYBACK_PARAMETERS_CHANGED_INTERNAL = 16;
    private static final int MSG_PLAYLIST_UPDATE_REQUESTED = 22;
    private static final int MSG_PREPARE = 29;
    private static final int MSG_RELEASE = 7;
    private static final int MSG_REMOVE_MEDIA_SOURCES = 20;
    private static final int MSG_RENDERER_CAPABILITIES_CHANGED = 26;
    private static final int MSG_SEEK_TO = 3;
    private static final int MSG_SEND_MESSAGE = 14;
    private static final int MSG_SEND_MESSAGE_TO_TARGET_THREAD = 15;
    private static final int MSG_SET_FOREGROUND_MODE = 13;
    private static final int MSG_SET_MEDIA_SOURCES = 17;
    private static final int MSG_SET_PAUSE_AT_END_OF_WINDOW = 23;
    private static final int MSG_SET_PLAYBACK_PARAMETERS = 4;
    private static final int MSG_SET_PLAY_WHEN_READY = 1;
    private static final int MSG_SET_PRELOAD_CONFIGURATION = 28;
    private static final int MSG_SET_REPEAT_MODE = 11;
    private static final int MSG_SET_SEEK_PARAMETERS = 5;
    private static final int MSG_SET_SHUFFLE_ENABLED = 12;
    private static final int MSG_SET_SHUFFLE_ORDER = 21;
    private static final int MSG_SOURCE_CONTINUE_LOADING_REQUESTED = 9;
    private static final int MSG_STOP = 6;
    private static final int MSG_TRACK_SELECTION_INVALIDATED = 10;
    private static final int MSG_UPDATE_MEDIA_SOURCES_WITH_MEDIA_ITEMS = 27;
    private static final long PLAYBACK_BUFFER_EMPTY_THRESHOLD_US = 500000;
    private static final long PLAYBACK_STUCK_AFTER_MS = 4000;
    private static final long READY_MAXIMUM_INTERVAL_MS = 1000;
    private static final String TAG = "ExoPlayerImplInternal";
    private final long backBufferDurationUs;
    private final InterfaceC1376Ul bandwidthMeter;
    private final Clock clock;
    private boolean deliverPendingMessageAtStartPositionRequired;
    private final boolean dynamicSchedulingEnabled;
    private final C11131gd2 emptyTrackSelectorResult;
    private int enabledRendererCount;
    private boolean foregroundMode;
    private final HandlerWrapper handler;
    private final HandlerThread internalPlaybackThread;
    private boolean isRebuffering;
    private final TP0 livePlaybackSpeedControl;
    private final WP0 loadControl;
    private final C1749aP mediaClock;
    private final GY0 mediaSourceList;
    private int nextPendingMessageIndexHint;
    private boolean offloadSchedulingEnabled;
    private boolean pauseAtEndOfWindow;
    private SeekPosition pendingInitialSeekPosition;
    private final ArrayList<PendingMessageInfo> pendingMessages;
    private boolean pendingPauseAtEndOfPeriod;
    private ExoPlaybackException pendingRecoverableRendererError;
    private final Timeline.Period period;
    private C9979Yo1 playbackInfo;
    private PlaybackInfoUpdate playbackInfoUpdate;
    private final PlaybackInfoUpdateListener playbackInfoUpdateListener;
    private final Looper playbackLooper;
    private final C13451up1 playerId;
    private ExoPlayer.PreloadConfiguration preloadConfiguration;
    private final C1884n queue;
    private final long releaseTimeoutMs;
    private boolean released;
    private final UG1[] rendererCapabilities;
    private long rendererPositionElapsedRealtimeUs;
    private long rendererPositionUs;
    private final TG1[] renderers;
    private final Set<TG1> renderersToReset;
    private int repeatMode;
    private boolean requestForRendererSleep;
    private WO1 seekParameters;
    private long setForegroundModeTimeoutMs;
    private boolean shouldContinueLoading;
    private boolean shuffleModeEnabled;
    private final AbstractC10968fd2 trackSelector;
    private final Timeline.Window window;
    private long playbackMaybeBecameStuckAtMs = C1848C.TIME_UNSET;
    private long lastRebufferRealtimeMs = C1848C.TIME_UNSET;
    private final boolean retainBackBufferFromKeyframe = false;
    private Timeline lastPreloadPoolInvalidationTimeline = Timeline.EMPTY;

    public static final class MediaSourceListUpdateMessage {
        private final List<EY0> mediaSourceHolders;
        private final long positionUs;
        private final WT1 shuffleOrder;
        private final int windowIndex;

        private MediaSourceListUpdateMessage(List<EY0> list, WT1 wt1, int i, long j) {
            this.mediaSourceHolders = list;
            this.shuffleOrder = wt1;
            this.windowIndex = i;
            this.positionUs = j;
        }
    }

    public static class MoveMediaItemsMessage {
        public final int fromIndex;
        public final int newFromIndex;
        public final WT1 shuffleOrder;
        public final int toIndex;

        public MoveMediaItemsMessage(int i, int i2, int i3, WT1 wt1) {
            this.fromIndex = i;
            this.toIndex = i2;
            this.newFromIndex = i3;
            this.shuffleOrder = wt1;
        }
    }

    public static final class PendingMessageInfo implements Comparable<PendingMessageInfo> {
        public final C13940xp1 message;
        public int resolvedPeriodIndex;
        public long resolvedPeriodTimeUs;
        public Object resolvedPeriodUid;

        public PendingMessageInfo(C13940xp1 c13940xp1) {
            this.message = c13940xp1;
        }

        public void setResolvedPosition(int i, long j, Object obj) {
            this.resolvedPeriodIndex = i;
            this.resolvedPeriodTimeUs = j;
            this.resolvedPeriodUid = obj;
        }

        @Override // java.lang.Comparable
        public int compareTo(PendingMessageInfo pendingMessageInfo) {
            Object obj = this.resolvedPeriodUid;
            if ((obj == null) != (pendingMessageInfo.resolvedPeriodUid == null)) {
                return obj != null ? -1 : 1;
            }
            if (obj == null) {
                return 0;
            }
            int i = this.resolvedPeriodIndex - pendingMessageInfo.resolvedPeriodIndex;
            return i != 0 ? i : Util.compareLong(this.resolvedPeriodTimeUs, pendingMessageInfo.resolvedPeriodTimeUs);
        }
    }

    public static final class PlaybackInfoUpdate {
        public int discontinuityReason;
        private boolean hasPendingChange;
        public int operationAcks;
        public C9979Yo1 playbackInfo;
        public boolean positionDiscontinuity;

        public PlaybackInfoUpdate(C9979Yo1 c9979Yo1) {
            this.playbackInfo = c9979Yo1;
        }

        public void incrementPendingOperationAcks(int i) {
            this.hasPendingChange |= i > 0;
            this.operationAcks += i;
        }

        public void setPlaybackInfo(C9979Yo1 c9979Yo1) {
            this.hasPendingChange |= this.playbackInfo != c9979Yo1;
            this.playbackInfo = c9979Yo1;
        }

        public void setPositionDiscontinuity(int i) {
            if (this.positionDiscontinuity && this.discontinuityReason != 5) {
                Assertions.checkArgument(i == 5);
                return;
            }
            this.hasPendingChange = true;
            this.positionDiscontinuity = true;
            this.discontinuityReason = i;
        }
    }

    public interface PlaybackInfoUpdateListener {
        void onPlaybackInfoUpdate(PlaybackInfoUpdate playbackInfoUpdate);
    }

    public static final class PositionUpdateForPlaylistChange {
        public final boolean endPlayback;
        public final boolean forceBufferingState;
        public final C12912rY0 periodId;
        public final long periodPositionUs;
        public final long requestedContentPositionUs;
        public final boolean setTargetLiveOffset;

        public PositionUpdateForPlaylistChange(C12912rY0 c12912rY0, long j, long j2, boolean z, boolean z2, boolean z3) {
            this.periodId = c12912rY0;
            this.periodPositionUs = j;
            this.requestedContentPositionUs = j2;
            this.forceBufferingState = z;
            this.endPlayback = z2;
            this.setTargetLiveOffset = z3;
        }
    }

    public static final class SeekPosition {
        public final Timeline timeline;
        public final int windowIndex;
        public final long windowPositionUs;

        public SeekPosition(Timeline timeline, int i, long j) {
            this.timeline = timeline;
            this.windowIndex = i;
            this.windowPositionUs = j;
        }
    }

    public ExoPlayerImplInternal(TG1[] tg1Arr, AbstractC10968fd2 abstractC10968fd2, C11131gd2 c11131gd2, WP0 wp0, InterfaceC1376Ul interfaceC1376Ul, int i, boolean z, InterfaceC0601J7 interfaceC0601J7, WO1 wo1, TP0 tp0, long j, boolean z2, boolean z3, Looper looper, Clock clock, PlaybackInfoUpdateListener playbackInfoUpdateListener, C13451up1 c13451up1, Looper looper2, ExoPlayer.PreloadConfiguration preloadConfiguration) {
        this.playbackInfoUpdateListener = playbackInfoUpdateListener;
        this.renderers = tg1Arr;
        this.trackSelector = abstractC10968fd2;
        this.emptyTrackSelectorResult = c11131gd2;
        this.loadControl = wp0;
        this.bandwidthMeter = interfaceC1376Ul;
        this.repeatMode = i;
        this.shuffleModeEnabled = z;
        this.seekParameters = wo1;
        this.livePlaybackSpeedControl = tp0;
        this.releaseTimeoutMs = j;
        this.setForegroundModeTimeoutMs = j;
        this.pauseAtEndOfWindow = z2;
        this.dynamicSchedulingEnabled = z3;
        this.clock = clock;
        this.playerId = c13451up1;
        this.preloadConfiguration = preloadConfiguration;
        this.backBufferDurationUs = ((C1485WO) wp0).f16923g;
        C9979Yo1 m8683i = C9979Yo1.m8683i(c11131gd2);
        this.playbackInfo = m8683i;
        this.playbackInfoUpdate = new PlaybackInfoUpdate(m8683i);
        this.rendererCapabilities = new UG1[tg1Arr.length];
        C7804oQ c7804oQ = (C7804oQ) abstractC10968fd2;
        c7804oQ.getClass();
        for (int i2 = 0; i2 < tg1Arr.length; i2++) {
            TG1 tg1 = tg1Arr[i2];
            AbstractC0578Im abstractC0578Im = (AbstractC0578Im) tg1;
            abstractC0578Im.f6585e = i2;
            abstractC0578Im.f6586f = c13451up1;
            abstractC0578Im.f6587g = clock;
            UG1[] ug1Arr = this.rendererCapabilities;
            AbstractC0578Im abstractC0578Im2 = (AbstractC0578Im) tg1;
            abstractC0578Im2.getClass();
            ug1Arr[i2] = abstractC0578Im2;
            AbstractC0578Im abstractC0578Im3 = (AbstractC0578Im) this.rendererCapabilities[i2];
            synchronized (abstractC0578Im3.f6581a) {
                abstractC0578Im3.f6597q = c7804oQ;
            }
        }
        this.mediaClock = new C1749aP(this, clock);
        this.pendingMessages = new ArrayList<>();
        this.renderersToReset = Collections.newSetFromMap(new IdentityHashMap());
        this.window = new Timeline.Window();
        this.period = new Timeline.Period();
        abstractC10968fd2.f45084a = this;
        abstractC10968fd2.f45085b = interfaceC1376Ul;
        this.deliverPendingMessageAtStartPositionRequired = true;
        HandlerWrapper createHandler = clock.createHandler(looper, null);
        this.queue = new C1884n(interfaceC0601J7, createHandler, new C1872b(this, 9), preloadConfiguration);
        this.mediaSourceList = new GY0(this, interfaceC0601J7, createHandler, c13451up1);
        if (looper2 != null) {
            this.internalPlaybackThread = null;
            this.playbackLooper = looper2;
        } else {
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
            this.internalPlaybackThread = handlerThread;
            handlerThread.start();
            this.playbackLooper = handlerThread.getLooper();
        }
        this.handler = clock.createHandler(this.playbackLooper, this);
    }

    private void addMediaItemsInternal(MediaSourceListUpdateMessage mediaSourceListUpdateMessage, int i) throws ExoPlaybackException {
        this.playbackInfoUpdate.incrementPendingOperationAcks(1);
        GY0 gy0 = this.mediaSourceList;
        if (i == -1) {
            i = gy0.f5055b.size();
        }
        handleMediaSourceListInfoRefreshed(gy0.m2657a(i, mediaSourceListUpdateMessage.mediaSourceHolders, mediaSourceListUpdateMessage.shuffleOrder), false);
    }

    private void allowRenderersToRenderStartOfStreams() {
        C11131gd2 c11131gd2 = this.queue.f21252i.f53308n;
        for (int i = 0; i < this.renderers.length; i++) {
            if (c11131gd2.m29803b(i)) {
                this.renderers[i].mo6988b();
            }
        }
    }

    private void attemptRendererErrorRecovery() throws ExoPlaybackException {
        reselectTracksInternalAndSeek();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C12257nY0 createMediaPeriodHolder(C12422oY0 c12422oY0, long j) {
        return new C12257nY0(this.rendererCapabilities, j, this.trackSelector, ((C1485WO) this.loadControl).f16917a, this.mediaSourceList, c12422oY0, this.emptyTrackSelectorResult);
    }

    private void deliverMessage(C13940xp1 c13940xp1) throws ExoPlaybackException {
        synchronized (c13940xp1) {
        }
        try {
            c13940xp1.f60646a.handleMessage(c13940xp1.f60650e, c13940xp1.f60651f);
        } finally {
            c13940xp1.m35871b(true);
        }
    }

    private void disableRenderer(TG1 tg1) throws ExoPlaybackException {
        if (isRendererEnabled(tg1)) {
            C1749aP c1749aP = this.mediaClock;
            if (tg1 == c1749aP.f20038c) {
                c1749aP.f20039d = null;
                c1749aP.f20038c = null;
                c1749aP.f20040e = true;
            }
            ensureStopped(tg1);
            AbstractC0578Im abstractC0578Im = (AbstractC0578Im) tg1;
            Assertions.checkState(abstractC0578Im.f6588h == 1);
            abstractC0578Im.f6583c.m29962k();
            abstractC0578Im.f6588h = 0;
            abstractC0578Im.f6589i = null;
            abstractC0578Im.f6590j = null;
            abstractC0578Im.f6594n = false;
            abstractC0578Im.mo2425p();
            this.enabledRendererCount--;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d7, code lost:
    
        if (r11 <= r38.playbackInfo.f18843s) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01f5  */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object, mY0] */
    /* JADX WARN: Type inference failed for: r7v38, types: [java.lang.Object, mY0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void doSomeWork() throws androidx.media3.exoplayer.ExoPlaybackException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 652
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.ExoPlayerImplInternal.doSomeWork():void");
    }

    private void enableRenderer(int i, boolean z, long j) throws ExoPlaybackException {
        GX0 gx0;
        TG1 tg1 = this.renderers[i];
        if (isRendererEnabled(tg1)) {
            return;
        }
        C1884n c1884n = this.queue;
        C12257nY0 c12257nY0 = c1884n.f21253j;
        boolean z2 = c12257nY0 == c1884n.f21252i;
        C11131gd2 c11131gd2 = c12257nY0.f53308n;
        VG1 vg1 = c11131gd2.f45714b[i];
        Format[] formats = getFormats(c11131gd2.f45715c[i]);
        boolean z3 = shouldPlayWhenReady() && this.playbackInfo.f18829e == 3;
        boolean z4 = !z && z3;
        this.enabledRendererCount++;
        this.renderersToReset.add(tg1);
        InterfaceC12397oL1 interfaceC12397oL1 = c12257nY0.f53297c[i];
        long j2 = c12257nY0.f53309o;
        C12912rY0 c12912rY0 = c12257nY0.f53300f.f54043a;
        AbstractC0578Im abstractC0578Im = (AbstractC0578Im) tg1;
        Assertions.checkState(abstractC0578Im.f6588h == 0);
        abstractC0578Im.f6584d = vg1;
        abstractC0578Im.f6588h = 1;
        abstractC0578Im.mo2426q(z4, z2);
        abstractC0578Im.m3673y(formats, interfaceC12397oL1, j, j2, c12912rY0);
        abstractC0578Im.f6594n = false;
        abstractC0578Im.f6592l = j;
        abstractC0578Im.f6593m = j;
        abstractC0578Im.mo2427r(j, z4);
        tg1.handleMessage(11, new SG1() { // from class: androidx.media3.exoplayer.ExoPlayerImplInternal.1
            @Override // p000.SG1
            public void onSleep() {
                ExoPlayerImplInternal.this.requestForRendererSleep = true;
            }

            @Override // p000.SG1
            public void onWakeup() {
                if (ExoPlayerImplInternal.this.dynamicSchedulingEnabled || ExoPlayerImplInternal.this.offloadSchedulingEnabled) {
                    ExoPlayerImplInternal.this.handler.sendEmptyMessage(2);
                }
            }
        });
        C1749aP c1749aP = this.mediaClock;
        c1749aP.getClass();
        GX0 mo3665k = tg1.mo3665k();
        if (mo3665k != null && mo3665k != (gx0 = c1749aP.f20039d)) {
            if (gx0 != null) {
                throw new ExoPlaybackException(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
            }
            c1749aP.f20039d = mo3665k;
            c1749aP.f20038c = tg1;
            ((LX0) mo3665k).setPlaybackParameters(c1749aP.f20036a.f1148e);
        }
        if (z3 && z2) {
            AbstractC0578Im abstractC0578Im2 = (AbstractC0578Im) tg1;
            Assertions.checkState(abstractC0578Im2.f6588h == 1);
            abstractC0578Im2.f6588h = 2;
            abstractC0578Im2.mo3670u();
        }
    }

    private void enableRenderers() throws ExoPlaybackException {
        enableRenderers(new boolean[this.renderers.length], this.queue.f21253j.m32757e());
    }

    private void ensureStopped(TG1 tg1) {
        AbstractC0578Im abstractC0578Im = (AbstractC0578Im) tg1;
        int i = abstractC0578Im.f6588h;
        if (i == 2) {
            Assertions.checkState(i == 2);
            abstractC0578Im.f6588h = 1;
            abstractC0578Im.mo3671v();
        }
    }

    private AbstractC12315ns0 extractMetadataFromTrackSelectionArray(InterfaceC10558d40[] interfaceC10558d40Arr) {
        C11500is0 c11500is0 = new C11500is0(4);
        boolean z = false;
        for (InterfaceC10558d40 interfaceC10558d40 : interfaceC10558d40Arr) {
            if (interfaceC10558d40 != null) {
                Metadata metadata = interfaceC10558d40.mo4784d(0).metadata;
                if (metadata == null) {
                    c11500is0.m29208a(new Metadata(new Metadata.Entry[0]));
                } else {
                    c11500is0.m29208a(metadata);
                    z = true;
                }
            }
        }
        if (z) {
            return c11500is0.m31341g();
        }
        C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
        return C11081gG1.f45491e;
    }

    private long getCurrentLiveOffsetUs() {
        C9979Yo1 c9979Yo1 = this.playbackInfo;
        return getLiveOffsetUs(c9979Yo1.f18825a, c9979Yo1.f18826b.f56196a, c9979Yo1.f18843s);
    }

    private static Format[] getFormats(InterfaceC10558d40 interfaceC10558d40) {
        int length = interfaceC10558d40 != null ? interfaceC10558d40.length() : 0;
        Format[] formatArr = new Format[length];
        for (int i = 0; i < length; i++) {
            formatArr[i] = interfaceC10558d40.mo4784d(i);
        }
        return formatArr;
    }

    private long getLiveOffsetUs(Timeline timeline, Object obj, long j) {
        timeline.getWindow(timeline.getPeriodByUid(obj, this.period).windowIndex, this.window);
        Timeline.Window window = this.window;
        if (window.windowStartTimeMs != C1848C.TIME_UNSET && window.isLive()) {
            Timeline.Window window2 = this.window;
            if (window2.isDynamic) {
                return Util.msToUs(window2.getCurrentUnixTimeMs() - this.window.windowStartTimeMs) - (this.period.getPositionInWindowUs() + j);
            }
        }
        return C1848C.TIME_UNSET;
    }

    private long getMaxRendererReadPositionUs() {
        C12257nY0 c12257nY0 = this.queue.f21253j;
        if (c12257nY0 == null) {
            return 0L;
        }
        long j = c12257nY0.f53309o;
        if (!c12257nY0.f53298d) {
            return j;
        }
        int i = 0;
        while (true) {
            TG1[] tg1Arr = this.renderers;
            if (i >= tg1Arr.length) {
                return j;
            }
            if (isRendererEnabled(tg1Arr[i])) {
                AbstractC0578Im abstractC0578Im = (AbstractC0578Im) this.renderers[i];
                if (abstractC0578Im.f6589i != c12257nY0.f53297c[i]) {
                    continue;
                } else {
                    long j2 = abstractC0578Im.f6593m;
                    if (j2 == Long.MIN_VALUE) {
                        return Long.MIN_VALUE;
                    }
                    j = Math.max(j2, j);
                }
            }
            i++;
        }
    }

    private Pair<C12912rY0, Long> getPlaceholderFirstMediaPeriodPositionUs(Timeline timeline) {
        if (timeline.isEmpty()) {
            return Pair.create(C9979Yo1.f18824u, 0L);
        }
        Pair<Object, Long> periodPositionUs = timeline.getPeriodPositionUs(this.window, this.period, timeline.getFirstWindowIndex(this.shuffleModeEnabled), C1848C.TIME_UNSET);
        C12912rY0 m10227p = this.queue.m10227p(timeline, periodPositionUs.first, 0L);
        long longValue = ((Long) periodPositionUs.second).longValue();
        if (m10227p.m33837b()) {
            timeline.getPeriodByUid(m10227p.f56196a, this.period);
            longValue = m10227p.f56198c == this.period.getFirstAdIndexToPlay(m10227p.f56197b) ? this.period.getAdResumePositionUs() : 0L;
        }
        return Pair.create(m10227p, Long.valueOf(longValue));
    }

    private long getTotalBufferedDurationUs() {
        return getTotalBufferedDurationUs(this.playbackInfo.f18841q);
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, tQ1] */
    private void handleContinueLoadingRequested(InterfaceC12094mY0 interfaceC12094mY0) {
        C12257nY0 c12257nY0 = this.queue.f21254k;
        if (c12257nY0 == null || c12257nY0.f53295a != interfaceC12094mY0) {
            return;
        }
        long j = this.rendererPositionUs;
        if (c12257nY0 != null) {
            Assertions.checkState(c12257nY0.f53306l == null);
            if (c12257nY0.f53298d) {
                c12257nY0.f53295a.mo4495t(j - c12257nY0.f53309o);
            }
        }
        maybeContinueLoading();
    }

    private void handleIoException(IOException iOException, int i) {
        ExoPlaybackException exoPlaybackException = new ExoPlaybackException(0, iOException, i);
        C12257nY0 c12257nY0 = this.queue.f21252i;
        if (c12257nY0 != null) {
            exoPlaybackException = exoPlaybackException.m10145a(c12257nY0.f53300f.f54043a);
        }
        Log.m10129e(TAG, "Playback error", exoPlaybackException);
        stopInternal(false, false);
        this.playbackInfo = this.playbackInfo.m8688e(exoPlaybackException);
    }

    private void handleLoadingMediaPeriodChanged(boolean z) {
        C12257nY0 c12257nY0 = this.queue.f21254k;
        C12912rY0 c12912rY0 = c12257nY0 == null ? this.playbackInfo.f18826b : c12257nY0.f53300f.f54043a;
        boolean equals = this.playbackInfo.f18835k.equals(c12912rY0);
        if (!equals) {
            this.playbackInfo = this.playbackInfo.m8685b(c12912rY0);
        }
        C9979Yo1 c9979Yo1 = this.playbackInfo;
        c9979Yo1.f18841q = c12257nY0 == null ? c9979Yo1.f18843s : c12257nY0.m32756d();
        this.playbackInfo.f18842r = getTotalBufferedDurationUs();
        if ((!equals || z) && c12257nY0 != null && c12257nY0.f53298d) {
            updateLoadControlTrackSelection(c12257nY0.f53300f.f54043a, c12257nY0.f53307m, c12257nY0.f53308n);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019d  */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r20v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void handleMediaSourceListInfoRefreshed(androidx.media3.common.Timeline r22, boolean r23) throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.ExoPlayerImplInternal.handleMediaSourceListInfoRefreshed(androidx.media3.common.Timeline, boolean):void");
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, mY0] */
    private void handlePeriodPrepared(InterfaceC12094mY0 interfaceC12094mY0) throws ExoPlaybackException {
        C12257nY0 c12257nY0 = this.queue.f21254k;
        if (c12257nY0 == null || c12257nY0.f53295a != interfaceC12094mY0) {
            return;
        }
        float f = this.mediaClock.getPlaybackParameters().speed;
        Timeline timeline = this.playbackInfo.f18825a;
        c12257nY0.f53298d = true;
        c12257nY0.f53307m = c12257nY0.f53295a.mo5010m();
        C11131gd2 m32760h = c12257nY0.m32760h(f, timeline);
        C12422oY0 c12422oY0 = c12257nY0.f53300f;
        long j = c12422oY0.f54044b;
        long j2 = c12422oY0.f54047e;
        if (j2 != C1848C.TIME_UNSET && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        long m32753a = c12257nY0.m32753a(m32760h, j, false, new boolean[c12257nY0.f53303i.length]);
        long j3 = c12257nY0.f53309o;
        C12422oY0 c12422oY02 = c12257nY0.f53300f;
        c12257nY0.f53309o = (c12422oY02.f54044b - m32753a) + j3;
        C12422oY0 m33015b = c12422oY02.m33015b(m32753a);
        c12257nY0.f53300f = m33015b;
        updateLoadControlTrackSelection(m33015b.f54043a, c12257nY0.f53307m, c12257nY0.f53308n);
        if (c12257nY0 == this.queue.f21252i) {
            resetRendererPosition(c12257nY0.f53300f.f54044b);
            enableRenderers();
            C9979Yo1 c9979Yo1 = this.playbackInfo;
            C12912rY0 c12912rY0 = c9979Yo1.f18826b;
            long j4 = c12257nY0.f53300f.f54044b;
            this.playbackInfo = handlePositionDiscontinuity(c12912rY0, j4, c9979Yo1.f18827c, j4, false, 5);
        }
        maybeContinueLoading();
    }

    private void handlePlaybackParameters(PlaybackParameters playbackParameters, boolean z) throws ExoPlaybackException {
        handlePlaybackParameters(playbackParameters, playbackParameters.speed, true, z);
    }

    private C9979Yo1 handlePositionDiscontinuity(C12912rY0 c12912rY0, long j, long j2, long j3, boolean z, int i) {
        this.deliverPendingMessageAtStartPositionRequired = (!this.deliverPendingMessageAtStartPositionRequired && j == this.playbackInfo.f18843s && c12912rY0.equals(this.playbackInfo.f18826b)) ? false : true;
        resetPendingPauseAtEndOfPeriod();
        C9979Yo1 c9979Yo1 = this.playbackInfo;
        Vc2 vc2 = c9979Yo1.f18832h;
        C11131gd2 c11131gd2 = c9979Yo1.f18833i;
        List list = c9979Yo1.f18834j;
        if (this.mediaSourceList.f5064k) {
            C12257nY0 c12257nY0 = this.queue.f21252i;
            vc2 = c12257nY0 == null ? Vc2.f16373d : c12257nY0.f53307m;
            c11131gd2 = c12257nY0 == null ? this.emptyTrackSelectorResult : c12257nY0.f53308n;
            list = extractMetadataFromTrackSelectionArray(c11131gd2.f45715c);
            if (c12257nY0 != null) {
                C12422oY0 c12422oY0 = c12257nY0.f53300f;
                if (c12422oY0.f54045c != j2) {
                    c12257nY0.f53300f = c12422oY0.m33014a(j2);
                }
            }
            maybeUpdateOffloadScheduling();
        } else if (!c12912rY0.equals(c9979Yo1.f18826b)) {
            vc2 = Vc2.f16373d;
            c11131gd2 = this.emptyTrackSelectorResult;
            list = C11081gG1.f45491e;
        }
        Vc2 vc22 = vc2;
        C11131gd2 c11131gd22 = c11131gd2;
        List list2 = list;
        if (z) {
            this.playbackInfoUpdate.setPositionDiscontinuity(i);
        }
        return this.playbackInfo.m8686c(c12912rY0, j, j2, j3, getTotalBufferedDurationUs(), vc22, c11131gd22, list2);
    }

    private boolean hasReachedServerSideInsertedAdsTransition(TG1 tg1, C12257nY0 c12257nY0) {
        C12257nY0 c12257nY02 = c12257nY0.f53306l;
        if (c12257nY0.f53300f.f54048f && c12257nY02.f53298d) {
            return (tg1 instanceof C13838x92) || (tg1 instanceof C11851l01) || ((AbstractC0578Im) tg1).f6593m >= c12257nY02.m32757e();
        }
        return false;
    }

    private boolean hasReadingPeriodFinishedReading() {
        C12257nY0 c12257nY0 = this.queue.f21253j;
        if (c12257nY0.f53298d) {
            int i = 0;
            while (true) {
                TG1[] tg1Arr = this.renderers;
                if (i >= tg1Arr.length) {
                    return true;
                }
                TG1 tg1 = tg1Arr[i];
                InterfaceC12397oL1 interfaceC12397oL1 = c12257nY0.f53297c[i];
                AbstractC0578Im abstractC0578Im = (AbstractC0578Im) tg1;
                if (abstractC0578Im.f6589i != interfaceC12397oL1 || (interfaceC12397oL1 != null && !abstractC0578Im.m3669o() && !hasReachedServerSideInsertedAdsTransition(tg1, c12257nY0))) {
                    break;
                }
                i++;
            }
        }
        return false;
    }

    private static boolean isIgnorableServerSideAdInsertionPeriodChange(boolean z, C12912rY0 c12912rY0, long j, C12912rY0 c12912rY02, Timeline.Period period, long j2) {
        if (!z && j == j2) {
            Object obj = c12912rY0.f56196a;
            int i = c12912rY0.f56198c;
            int i2 = c12912rY0.f56197b;
            if (obj.equals(c12912rY02.f56196a)) {
                if (c12912rY0.m33837b() && period.isServerSideInsertedAdGroup(i2)) {
                    return (period.getAdState(i2, i) == 4 || period.getAdState(i2, i) == 2) ? false : true;
                }
                if (c12912rY02.m33837b() && period.isServerSideInsertedAdGroup(c12912rY02.f56197b)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, mY0, tQ1] */
    private boolean isLoadingPossible() {
        C12257nY0 c12257nY0 = this.queue.f21254k;
        if (c12257nY0 != null) {
            try {
                ?? r2 = c12257nY0.f53295a;
                if (c12257nY0.f53298d) {
                    for (InterfaceC12397oL1 interfaceC12397oL1 : c12257nY0.f53297c) {
                        if (interfaceC12397oL1 != null) {
                            interfaceC12397oL1.mo3312a();
                        }
                    }
                } else {
                    r2.mo5008j();
                }
                if ((!c12257nY0.f53298d ? 0L : r2.mo4485c()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    private static boolean isRendererEnabled(TG1 tg1) {
        return ((AbstractC0578Im) tg1).f6588h != 0;
    }

    private boolean isTimelineReady() {
        C12257nY0 c12257nY0 = this.queue.f21252i;
        long j = c12257nY0.f53300f.f54047e;
        if (c12257nY0.f53298d) {
            return j == C1848C.TIME_UNSET || this.playbackInfo.f18843s < j || !shouldPlayWhenReady();
        }
        return false;
    }

    private static boolean isUsingPlaceholderPeriod(C9979Yo1 c9979Yo1, Timeline.Period period) {
        C12912rY0 c12912rY0 = c9979Yo1.f18826b;
        Timeline timeline = c9979Yo1.f18825a;
        return timeline.isEmpty() || timeline.getPeriodByUid(c12912rY0.f56196a, period).isPlaceholder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$release$0() {
        return Boolean.valueOf(this.released);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendMessageToTargetThread$1(C13940xp1 c13940xp1) {
        try {
            deliverMessage(c13940xp1);
        } catch (ExoPlaybackException e) {
            Log.m10129e(TAG, "Unexpected error delivering message on external thread.", e);
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, tQ1] */
    private void maybeContinueLoading() {
        boolean shouldContinueLoading = shouldContinueLoading();
        this.shouldContinueLoading = shouldContinueLoading;
        if (shouldContinueLoading) {
            C12257nY0 c12257nY0 = this.queue.f21254k;
            long j = this.rendererPositionUs;
            float f = this.mediaClock.getPlaybackParameters().speed;
            long j2 = this.lastRebufferRealtimeMs;
            Assertions.checkState(c12257nY0.f53306l == null);
            long j3 = j - c12257nY0.f53309o;
            ?? r0 = c12257nY0.f53295a;
            C12570pQ0 c12570pQ0 = new C12570pQ0();
            c12570pQ0.f54804a = j3;
            Assertions.checkArgument(f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f == -3.4028235E38f);
            c12570pQ0.f54805b = f;
            Assertions.checkArgument(j2 >= 0 || j2 == C1848C.TIME_UNSET);
            c12570pQ0.f54806c = j2;
            r0.mo4491o(new C12733qQ0(c12570pQ0));
        }
        updateIsLoading();
    }

    private void maybeNotifyPlaybackInfoChanged() {
        this.playbackInfoUpdate.setPlaybackInfo(this.playbackInfo);
        if (this.playbackInfoUpdate.hasPendingChange) {
            this.playbackInfoUpdateListener.onPlaybackInfoUpdate(this.playbackInfoUpdate);
            this.playbackInfoUpdate = new PlaybackInfoUpdate(this.playbackInfo);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0079, code lost:
    
        r3 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void maybeTriggerPendingMessages(long r9, long r11) throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.ExoPlayerImplInternal.maybeTriggerPendingMessages(long, long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d9  */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, mY0] */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.lang.Object, tQ1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean maybeUpdateLoadingPeriod() throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.ExoPlayerImplInternal.maybeUpdateLoadingPeriod():boolean");
    }

    private void maybeUpdateOffloadScheduling() {
        boolean z;
        C12257nY0 c12257nY0 = this.queue.f21252i;
        if (c12257nY0 != null) {
            C11131gd2 c11131gd2 = c12257nY0.f53308n;
            boolean z2 = false;
            int i = 0;
            boolean z3 = false;
            while (true) {
                if (i >= this.renderers.length) {
                    z = true;
                    break;
                }
                if (c11131gd2.m29803b(i)) {
                    if (((AbstractC0578Im) this.renderers[i]).f6582b != 1) {
                        z = false;
                        break;
                    } else if (c11131gd2.f45714b[i].f16175a != 0) {
                        z3 = true;
                    }
                }
                i++;
            }
            if (z3 && z) {
                z2 = true;
            }
            setOffloadSchedulingEnabled(z2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0069 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void maybeUpdatePlayingPeriod() throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            r14 = this;
            r0 = 0
            r1 = r0
        L2:
            boolean r2 = r14.shouldAdvancePlayingPeriod()
            if (r2 == 0) goto L6e
            if (r1 == 0) goto Ld
            r14.maybeNotifyPlaybackInfoChanged()
        Ld:
            androidx.media3.exoplayer.n r1 = r14.queue
            nY0 r1 = r1.m10213a()
            java.lang.Object r1 = androidx.media3.common.util.Assertions.checkNotNull(r1)
            nY0 r1 = (p000.C12257nY0) r1
            Yo1 r2 = r14.playbackInfo
            rY0 r2 = r2.f18826b
            java.lang.Object r2 = r2.f56196a
            oY0 r3 = r1.f53300f
            rY0 r3 = r3.f54043a
            java.lang.Object r3 = r3.f56196a
            boolean r2 = r2.equals(r3)
            r3 = 1
            if (r2 == 0) goto L45
            Yo1 r2 = r14.playbackInfo
            rY0 r2 = r2.f18826b
            int r4 = r2.f56197b
            r5 = -1
            if (r4 != r5) goto L45
            oY0 r4 = r1.f53300f
            rY0 r4 = r4.f54043a
            int r6 = r4.f56197b
            if (r6 != r5) goto L45
            int r2 = r2.f56200e
            int r4 = r4.f56200e
            if (r2 == r4) goto L45
            r2 = r3
            goto L46
        L45:
            r2 = r0
        L46:
            oY0 r1 = r1.f53300f
            rY0 r5 = r1.f54043a
            long r6 = r1.f54044b
            long r8 = r1.f54045c
            r12 = r2 ^ 1
            r13 = 0
            r10 = r6
            r4 = r14
            Yo1 r1 = r4.handlePositionDiscontinuity(r5, r6, r8, r10, r12, r13)
            r4.playbackInfo = r1
            r14.resetPendingPauseAtEndOfPeriod()
            r14.updatePlaybackPositions()
            Yo1 r1 = r4.playbackInfo
            int r1 = r1.f18829e
            r2 = 3
            if (r1 != r2) goto L69
            r14.startRenderers()
        L69:
            r14.allowRenderersToRenderStartOfStreams()
            r1 = r3
            goto L2
        L6e:
            r4 = r14
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.ExoPlayerImplInternal.maybeUpdatePlayingPeriod():void");
    }

    private void maybeUpdatePreloadPeriods(boolean z) {
        if (this.preloadConfiguration.targetPreloadDurationUs != C1848C.TIME_UNSET) {
            if (z || !this.playbackInfo.f18825a.equals(this.lastPreloadPoolInvalidationTimeline)) {
                Timeline timeline = this.playbackInfo.f18825a;
                this.lastPreloadPoolInvalidationTimeline = timeline;
                this.queue.m10221i(timeline);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, mY0] */
    private void maybeUpdateReadingPeriod() throws ExoPlaybackException {
        C12257nY0 c12257nY0 = this.queue.f21253j;
        if (c12257nY0 == null) {
            return;
        }
        int i = 0;
        if (c12257nY0.f53306l != null && !this.pendingPauseAtEndOfPeriod) {
            if (hasReadingPeriodFinishedReading()) {
                C12257nY0 c12257nY02 = c12257nY0.f53306l;
                if (c12257nY02.f53298d || this.rendererPositionUs >= c12257nY02.m32757e()) {
                    C11131gd2 c11131gd2 = c12257nY0.f53308n;
                    C1884n c1884n = this.queue;
                    c1884n.f21253j = ((C12257nY0) Assertions.checkStateNotNull(c1884n.f21253j)).f53306l;
                    c1884n.m10224l();
                    C12257nY0 c12257nY03 = (C12257nY0) Assertions.checkStateNotNull(c1884n.f21253j);
                    C11131gd2 c11131gd22 = c12257nY03.f53308n;
                    Timeline timeline = this.playbackInfo.f18825a;
                    updatePlaybackSpeedSettingsForNewPeriod(timeline, c12257nY03.f53300f.f54043a, timeline, c12257nY0.f53300f.f54043a, C1848C.TIME_UNSET, false);
                    if (c12257nY03.f53298d && c12257nY03.f53295a.mo5007g() != C1848C.TIME_UNSET) {
                        setAllRendererStreamsFinal(c12257nY03.m32757e());
                        if (c12257nY03.m32758f()) {
                            return;
                        }
                        this.queue.m10225m(c12257nY03);
                        handleLoadingMediaPeriodChanged(false);
                        maybeContinueLoading();
                        return;
                    }
                    for (int i2 = 0; i2 < this.renderers.length; i2++) {
                        boolean m29803b = c11131gd2.m29803b(i2);
                        boolean m29803b2 = c11131gd22.m29803b(i2);
                        if (m29803b && !((AbstractC0578Im) this.renderers[i2]).f6594n) {
                            boolean z = ((AbstractC0578Im) this.rendererCapabilities[i2]).f6582b == -2;
                            VG1 vg1 = c11131gd2.f45714b[i2];
                            VG1 vg12 = c11131gd22.f45714b[i2];
                            if (!m29803b2 || !vg12.equals(vg1) || z) {
                                setCurrentStreamFinal(this.renderers[i2], c12257nY03.m32757e());
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!c12257nY0.f53300f.f54051i && !this.pendingPauseAtEndOfPeriod) {
            return;
        }
        while (true) {
            TG1[] tg1Arr = this.renderers;
            if (i >= tg1Arr.length) {
                return;
            }
            TG1 tg1 = tg1Arr[i];
            InterfaceC12397oL1 interfaceC12397oL1 = c12257nY0.f53297c[i];
            if (interfaceC12397oL1 != null) {
                AbstractC0578Im abstractC0578Im = (AbstractC0578Im) tg1;
                if (abstractC0578Im.f6589i == interfaceC12397oL1 && abstractC0578Im.m3669o()) {
                    long j = c12257nY0.f53300f.f54047e;
                    setCurrentStreamFinal(tg1, (j == C1848C.TIME_UNSET || j == Long.MIN_VALUE) ? -9223372036854775807L : c12257nY0.f53309o + j);
                }
            }
            i++;
        }
    }

    private void maybeUpdateReadingRenderers() throws ExoPlaybackException {
        C1884n c1884n = this.queue;
        C12257nY0 c12257nY0 = c1884n.f21253j;
        if (c12257nY0 == null || c1884n.f21252i == c12257nY0 || c12257nY0.f53301g || !replaceStreamsOrDisableRendererForTransition()) {
            return;
        }
        enableRenderers();
    }

    private void mediaSourceListUpdateRequestedInternal() throws ExoPlaybackException {
        handleMediaSourceListInfoRefreshed(this.mediaSourceList.m2658b(), true);
    }

    private void moveMediaItemsInternal(MoveMediaItemsMessage moveMediaItemsMessage) throws ExoPlaybackException {
        Timeline m2658b;
        this.playbackInfoUpdate.incrementPendingOperationAcks(1);
        GY0 gy0 = this.mediaSourceList;
        int i = moveMediaItemsMessage.fromIndex;
        int i2 = moveMediaItemsMessage.toIndex;
        int i3 = moveMediaItemsMessage.newFromIndex;
        WT1 wt1 = moveMediaItemsMessage.shuffleOrder;
        ArrayList arrayList = gy0.f5055b;
        Assertions.checkArgument(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        gy0.f5063j = wt1;
        if (i == i2 || i == i3) {
            m2658b = gy0.m2658b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((EY0) arrayList.get(min)).f3460d;
            Util.moveItems(arrayList, i, i2, i3);
            while (min <= max) {
                EY0 ey0 = (EY0) arrayList.get(min);
                ey0.f3460d = i4;
                i4 += ey0.f3457a.f53272o.f8788a.getWindowCount();
                min++;
            }
            m2658b = gy0.m2658b();
        }
        handleMediaSourceListInfoRefreshed(m2658b, false);
    }

    private void notifyTrackSelectionDiscontinuity() {
        for (C12257nY0 c12257nY0 = this.queue.f21252i; c12257nY0 != null; c12257nY0 = c12257nY0.f53306l) {
            for (InterfaceC10558d40 interfaceC10558d40 : c12257nY0.f53308n.f45715c) {
                if (interfaceC10558d40 != null) {
                    interfaceC10558d40.mo6433i();
                }
            }
        }
    }

    private void notifyTrackSelectionPlayWhenReadyChanged(boolean z) {
        for (C12257nY0 c12257nY0 = this.queue.f21252i; c12257nY0 != null; c12257nY0 = c12257nY0.f53306l) {
            for (InterfaceC10558d40 interfaceC10558d40 : c12257nY0.f53308n.f45715c) {
                if (interfaceC10558d40 != null) {
                    interfaceC10558d40.mo6434m(z);
                }
            }
        }
    }

    private void notifyTrackSelectionRebuffer() {
        for (C12257nY0 c12257nY0 = this.queue.f21252i; c12257nY0 != null; c12257nY0 = c12257nY0.f53306l) {
            for (InterfaceC10558d40 interfaceC10558d40 : c12257nY0.f53308n.f45715c) {
                if (interfaceC10558d40 != null) {
                    interfaceC10558d40.mo6435r();
                }
            }
        }
    }

    private void prepareInternal() {
        this.playbackInfoUpdate.incrementPendingOperationAcks(1);
        resetInternal(false, false, false, true);
        WP0 wp0 = this.loadControl;
        C13451up1 c13451up1 = this.playerId;
        C1485WO c1485wo = (C1485WO) wp0;
        HashMap hashMap = c1485wo.f16924h;
        long id = Thread.currentThread().getId();
        long j = c1485wo.f16925i;
        Assertions.checkState(j == -1 || j == id, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        c1485wo.f16925i = id;
        if (!hashMap.containsKey(c13451up1)) {
            hashMap.put(c13451up1, new C1416VO());
        }
        C1416VO c1416vo = (C1416VO) Assertions.checkNotNull((C1416VO) hashMap.get(c13451up1));
        int i = c1485wo.f16922f;
        if (i == -1) {
            i = 13107200;
        }
        c1416vo.f16232b = i;
        c1416vo.f16231a = false;
        setState(this.playbackInfo.f18825a.isEmpty() ? 4 : 2);
        GY0 gy0 = this.mediaSourceList;
        C7885pN c7885pN = (C7885pN) this.bandwidthMeter;
        c7885pN.getClass();
        ArrayList arrayList = gy0.f5055b;
        Assertions.checkState(!gy0.f5064k);
        gy0.f5065l = c7885pN;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            EY0 ey0 = (EY0) arrayList.get(i2);
            gy0.m2661e(ey0);
            gy0.f5060g.add(ey0);
        }
        gy0.f5064k = true;
        this.handler.sendEmptyMessage(2);
    }

    private void releaseInternal() {
        try {
            resetInternal(true, false, true, false);
            releaseRenderers();
            WP0 wp0 = this.loadControl;
            C1485WO c1485wo = (C1485WO) wp0;
            if (c1485wo.f16924h.remove(this.playerId) != null) {
                c1485wo.m7924d();
            }
            if (c1485wo.f16924h.isEmpty()) {
                c1485wo.f16925i = -1L;
            }
            setState(1);
            HandlerThread handlerThread = this.internalPlaybackThread;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            synchronized (this) {
                this.released = true;
                notifyAll();
            }
        } catch (Throwable th) {
            HandlerThread handlerThread2 = this.internalPlaybackThread;
            if (handlerThread2 != null) {
                handlerThread2.quit();
            }
            synchronized (this) {
                this.released = true;
                notifyAll();
                throw th;
            }
        }
    }

    private void releaseRenderers() {
        for (int i = 0; i < this.renderers.length; i++) {
            AbstractC0578Im abstractC0578Im = (AbstractC0578Im) this.rendererCapabilities[i];
            synchronized (abstractC0578Im.f6581a) {
                abstractC0578Im.f6597q = null;
            }
            AbstractC0578Im abstractC0578Im2 = (AbstractC0578Im) this.renderers[i];
            Assertions.checkState(abstractC0578Im2.f6588h == 0);
            abstractC0578Im2.mo2428s();
        }
    }

    private void removeMediaItemsInternal(int i, int i2, WT1 wt1) throws ExoPlaybackException {
        this.playbackInfoUpdate.incrementPendingOperationAcks(1);
        GY0 gy0 = this.mediaSourceList;
        gy0.getClass();
        Assertions.checkArgument(i >= 0 && i <= i2 && i2 <= gy0.f5055b.size());
        gy0.f5063j = wt1;
        gy0.m2663g(i, i2);
        handleMediaSourceListInfoRefreshed(gy0.m2658b(), false);
    }

    private boolean replaceStreamsOrDisableRendererForTransition() throws ExoPlaybackException {
        C12257nY0 c12257nY0 = this.queue.f21253j;
        C11131gd2 c11131gd2 = c12257nY0.f53308n;
        InterfaceC12397oL1[] interfaceC12397oL1Arr = c12257nY0.f53297c;
        int i = 0;
        boolean z = false;
        while (true) {
            TG1[] tg1Arr = this.renderers;
            if (i >= tg1Arr.length) {
                return !z;
            }
            TG1 tg1 = tg1Arr[i];
            if (isRendererEnabled(tg1)) {
                AbstractC0578Im abstractC0578Im = (AbstractC0578Im) tg1;
                boolean z2 = abstractC0578Im.f6589i != interfaceC12397oL1Arr[i];
                if (!c11131gd2.m29803b(i) || z2) {
                    if (!abstractC0578Im.f6594n) {
                        abstractC0578Im.m3673y(getFormats(c11131gd2.f45715c[i]), interfaceC12397oL1Arr[i], c12257nY0.m32757e(), c12257nY0.f53309o, c12257nY0.f53300f.f54043a);
                        if (this.offloadSchedulingEnabled) {
                            setOffloadSchedulingEnabled(false);
                        }
                    } else if (tg1.isEnded()) {
                        disableRenderer(tg1);
                    } else {
                        z = true;
                    }
                }
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void reselectTracksInternal() throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.ExoPlayerImplInternal.reselectTracksInternal():void");
    }

    private void reselectTracksInternalAndSeek() throws ExoPlaybackException {
        reselectTracksInternal();
        seekToCurrentPosition(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00af, code lost:
    
        if (r0 == false) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void resetInternal(boolean r34, boolean r35, boolean r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.ExoPlayerImplInternal.resetInternal(boolean, boolean, boolean, boolean):void");
    }

    private void resetPendingPauseAtEndOfPeriod() {
        C12257nY0 c12257nY0 = this.queue.f21252i;
        this.pendingPauseAtEndOfPeriod = c12257nY0 != null && c12257nY0.f53300f.f54050h && this.pauseAtEndOfWindow;
    }

    private void resetRendererPosition(long j) throws ExoPlaybackException {
        C12257nY0 c12257nY0 = this.queue.f21252i;
        long j2 = j + (c12257nY0 == null ? 1000000000000L : c12257nY0.f53309o);
        this.rendererPositionUs = j2;
        this.mediaClock.f20036a.m688a(j2);
        for (TG1 tg1 : this.renderers) {
            if (isRendererEnabled(tg1)) {
                long j3 = this.rendererPositionUs;
                AbstractC0578Im abstractC0578Im = (AbstractC0578Im) tg1;
                abstractC0578Im.f6594n = false;
                abstractC0578Im.f6592l = j3;
                abstractC0578Im.f6593m = j3;
                abstractC0578Im.mo2427r(j3, false);
            }
        }
        notifyTrackSelectionDiscontinuity();
    }

    private static void resolvePendingMessageEndOfStreamPosition(Timeline timeline, PendingMessageInfo pendingMessageInfo, Timeline.Window window, Timeline.Period period) {
        int i = timeline.getWindow(timeline.getPeriodByUid(pendingMessageInfo.resolvedPeriodUid, period).windowIndex, window).lastPeriodIndex;
        Object obj = timeline.getPeriod(i, period, true).uid;
        long j = period.durationUs;
        pendingMessageInfo.setResolvedPosition(i, j != C1848C.TIME_UNSET ? j - 1 : Long.MAX_VALUE, obj);
    }

    private static boolean resolvePendingMessagePosition(PendingMessageInfo pendingMessageInfo, Timeline timeline, Timeline timeline2, int i, boolean z, Timeline.Window window, Timeline.Period period) {
        Object obj = pendingMessageInfo.resolvedPeriodUid;
        if (obj == null) {
            pendingMessageInfo.message.getClass();
            pendingMessageInfo.message.getClass();
            long msToUs = Util.msToUs(C1848C.TIME_UNSET);
            C13940xp1 c13940xp1 = pendingMessageInfo.message;
            Pair<Object, Long> resolveSeekPositionUs = resolveSeekPositionUs(timeline, new SeekPosition(c13940xp1.f60649d, c13940xp1.f60653h, msToUs), false, i, z, window, period);
            if (resolveSeekPositionUs == null) {
                return false;
            }
            pendingMessageInfo.setResolvedPosition(timeline.getIndexOfPeriod(resolveSeekPositionUs.first), ((Long) resolveSeekPositionUs.second).longValue(), resolveSeekPositionUs.first);
            pendingMessageInfo.message.getClass();
            return true;
        }
        int indexOfPeriod = timeline.getIndexOfPeriod(obj);
        if (indexOfPeriod == -1) {
            return false;
        }
        pendingMessageInfo.message.getClass();
        pendingMessageInfo.resolvedPeriodIndex = indexOfPeriod;
        timeline2.getPeriodByUid(pendingMessageInfo.resolvedPeriodUid, period);
        if (period.isPlaceholder && timeline2.getWindow(period.windowIndex, window).firstPeriodIndex == timeline2.getIndexOfPeriod(pendingMessageInfo.resolvedPeriodUid)) {
            Pair<Object, Long> periodPositionUs = timeline.getPeriodPositionUs(window, period, timeline.getPeriodByUid(pendingMessageInfo.resolvedPeriodUid, period).windowIndex, period.getPositionInWindowUs() + pendingMessageInfo.resolvedPeriodTimeUs);
            pendingMessageInfo.setResolvedPosition(timeline.getIndexOfPeriod(periodPositionUs.first), ((Long) periodPositionUs.second).longValue(), periodPositionUs.first);
        }
        return true;
    }

    private void resolvePendingMessagePositions(Timeline timeline, Timeline timeline2) {
        if (timeline.isEmpty() && timeline2.isEmpty()) {
            return;
        }
        int size = this.pendingMessages.size() - 1;
        while (size >= 0) {
            Timeline timeline3 = timeline;
            Timeline timeline4 = timeline2;
            if (!resolvePendingMessagePosition(this.pendingMessages.get(size), timeline3, timeline4, this.repeatMode, this.shuffleModeEnabled, this.window, this.period)) {
                this.pendingMessages.get(size).message.m35871b(false);
                this.pendingMessages.remove(size);
            }
            size--;
            timeline = timeline3;
            timeline2 = timeline4;
        }
        Collections.sort(this.pendingMessages);
    }

    private static PositionUpdateForPlaylistChange resolvePositionForPlaylistChange(Timeline timeline, C9979Yo1 c9979Yo1, SeekPosition seekPosition, C1884n c1884n, int i, boolean z, Timeline.Window window, Timeline.Period period) {
        int i2;
        long j;
        long j2;
        int i3;
        long j3;
        boolean z2;
        boolean z3;
        boolean z4;
        int i4;
        boolean z5;
        Timeline timeline2;
        Timeline.Period period2;
        long j4;
        int i5;
        long longValue;
        int i6;
        boolean z6;
        boolean z7;
        boolean z8;
        if (timeline.isEmpty()) {
            return new PositionUpdateForPlaylistChange(C9979Yo1.f18824u, 0L, C1848C.TIME_UNSET, false, true, false);
        }
        C12912rY0 c12912rY0 = c9979Yo1.f18826b;
        Object obj = c12912rY0.f56196a;
        boolean isUsingPlaceholderPeriod = isUsingPlaceholderPeriod(c9979Yo1, period);
        long j5 = (c9979Yo1.f18826b.m33837b() || isUsingPlaceholderPeriod) ? c9979Yo1.f18827c : c9979Yo1.f18843s;
        if (seekPosition != null) {
            i2 = -1;
            j = C1848C.TIME_UNSET;
            Pair<Object, Long> resolveSeekPositionUs = resolveSeekPositionUs(timeline, seekPosition, true, i, z, window, period);
            if (resolveSeekPositionUs == null) {
                i6 = timeline.getFirstWindowIndex(z);
                longValue = j5;
                z6 = false;
                z7 = false;
                z8 = true;
            } else {
                if (seekPosition.windowPositionUs == C1848C.TIME_UNSET) {
                    i6 = timeline.getPeriodByUid(resolveSeekPositionUs.first, period).windowIndex;
                    longValue = j5;
                    z6 = false;
                } else {
                    obj = resolveSeekPositionUs.first;
                    longValue = ((Long) resolveSeekPositionUs.second).longValue();
                    i6 = -1;
                    z6 = true;
                }
                z7 = c9979Yo1.f18829e == 4;
                z8 = false;
            }
            i3 = i6;
            j2 = longValue;
            z4 = z6;
            z2 = z7;
            z3 = z8;
        } else {
            i2 = -1;
            j = C1848C.TIME_UNSET;
            if (c9979Yo1.f18825a.isEmpty()) {
                i3 = timeline.getFirstWindowIndex(z);
            } else if (timeline.getIndexOfPeriod(obj) == -1) {
                int resolveSubsequentPeriod = resolveSubsequentPeriod(window, period, i, z, obj, c9979Yo1.f18825a, timeline);
                if (resolveSubsequentPeriod == -1) {
                    i4 = timeline.getFirstWindowIndex(z);
                    z5 = true;
                } else {
                    i4 = resolveSubsequentPeriod;
                    z5 = false;
                }
                i3 = i4;
                obj = obj;
                j2 = j5;
                z3 = z5;
                z2 = false;
                z4 = false;
            } else if (j5 == C1848C.TIME_UNSET) {
                i3 = timeline.getPeriodByUid(obj, period).windowIndex;
                obj = obj;
            } else if (isUsingPlaceholderPeriod) {
                c9979Yo1.f18825a.getPeriodByUid(c12912rY0.f56196a, period);
                if (c9979Yo1.f18825a.getWindow(period.windowIndex, window).firstPeriodIndex == c9979Yo1.f18825a.getIndexOfPeriod(c12912rY0.f56196a)) {
                    Pair<Object, Long> periodPositionUs = timeline.getPeriodPositionUs(window, period, timeline.getPeriodByUid(obj, period).windowIndex, period.getPositionInWindowUs() + j5);
                    obj = periodPositionUs.first;
                    j3 = ((Long) periodPositionUs.second).longValue();
                } else {
                    obj = obj;
                    j3 = j5;
                }
                j2 = j3;
                i3 = -1;
                z2 = false;
                z3 = false;
                z4 = true;
            } else {
                obj = obj;
                j2 = j5;
                i3 = -1;
                z2 = false;
                z3 = false;
                z4 = false;
            }
            j2 = j5;
            z2 = false;
            z3 = false;
            z4 = false;
        }
        if (i3 != i2) {
            period2 = period;
            Pair<Object, Long> periodPositionUs2 = timeline.getPeriodPositionUs(window, period2, i3, C1848C.TIME_UNSET);
            timeline2 = timeline;
            obj = periodPositionUs2.first;
            j2 = ((Long) periodPositionUs2.second).longValue();
            j4 = j;
        } else {
            timeline2 = timeline;
            period2 = period;
            j4 = j2;
        }
        C12912rY0 m10227p = c1884n.m10227p(timeline2, obj, j2);
        int i7 = m10227p.f56200e;
        boolean z9 = c12912rY0.f56196a.equals(obj) && !c12912rY0.m33837b() && !m10227p.m33837b() && (i7 == i2 || ((i5 = c12912rY0.f56200e) != i2 && i7 >= i5));
        long j6 = j4;
        C12912rY0 c12912rY02 = m10227p;
        boolean isIgnorableServerSideAdInsertionPeriodChange = isIgnorableServerSideAdInsertionPeriodChange(isUsingPlaceholderPeriod, c12912rY0, j5, c12912rY02, timeline2.getPeriodByUid(obj, period2), j6);
        if (z9 || isIgnorableServerSideAdInsertionPeriodChange) {
            c12912rY02 = c12912rY0;
        }
        if (c12912rY02.m33837b()) {
            if (c12912rY02.equals(c12912rY0)) {
                j2 = c9979Yo1.f18843s;
            } else {
                timeline2.getPeriodByUid(c12912rY02.f56196a, period2);
                j2 = c12912rY02.f56198c == period2.getFirstAdIndexToPlay(c12912rY02.f56197b) ? period2.getAdResumePositionUs() : 0L;
            }
        }
        return new PositionUpdateForPlaylistChange(c12912rY02, j2, j6, z2, z3, z4);
    }

    private static Pair<Object, Long> resolveSeekPositionUs(Timeline timeline, SeekPosition seekPosition, boolean z, int i, boolean z2, Timeline.Window window, Timeline.Period period) {
        Pair<Object, Long> periodPositionUs;
        Timeline timeline2;
        int resolveSubsequentPeriod;
        Timeline timeline3 = seekPosition.timeline;
        if (timeline.isEmpty()) {
            return null;
        }
        if (timeline3.isEmpty()) {
            timeline3 = timeline;
        }
        try {
            periodPositionUs = timeline3.getPeriodPositionUs(window, period, seekPosition.windowIndex, seekPosition.windowPositionUs);
            timeline2 = timeline3;
        } catch (IndexOutOfBoundsException unused) {
        }
        if (timeline.equals(timeline2)) {
            return periodPositionUs;
        }
        if (timeline.getIndexOfPeriod(periodPositionUs.first) != -1) {
            return (timeline2.getPeriodByUid(periodPositionUs.first, period).isPlaceholder && timeline2.getWindow(period.windowIndex, window).firstPeriodIndex == timeline2.getIndexOfPeriod(periodPositionUs.first)) ? timeline.getPeriodPositionUs(window, period, timeline.getPeriodByUid(periodPositionUs.first, period).windowIndex, seekPosition.windowPositionUs) : periodPositionUs;
        }
        if (z && (resolveSubsequentPeriod = resolveSubsequentPeriod(window, period, i, z2, periodPositionUs.first, timeline2, timeline)) != -1) {
            return timeline.getPeriodPositionUs(window, period, resolveSubsequentPeriod, C1848C.TIME_UNSET);
        }
        return null;
    }

    public static int resolveSubsequentPeriod(Timeline.Window window, Timeline.Period period, int i, boolean z, Object obj, Timeline timeline, Timeline timeline2) {
        Timeline.Period period2;
        Object obj2 = timeline.getWindow(timeline.getPeriodByUid(obj, period).windowIndex, window).uid;
        int i2 = 0;
        for (int i3 = 0; i3 < timeline2.getWindowCount(); i3++) {
            if (timeline2.getWindow(i3, window).uid.equals(obj2)) {
                return i3;
            }
        }
        int indexOfPeriod = timeline.getIndexOfPeriod(obj);
        int periodCount = timeline.getPeriodCount();
        int i4 = indexOfPeriod;
        int i5 = -1;
        while (i2 < periodCount && i5 == -1) {
            Timeline.Window window2 = window;
            period2 = period;
            int i6 = i;
            boolean z2 = z;
            Timeline timeline3 = timeline;
            i4 = timeline3.getNextPeriodIndex(i4, period2, window2, i6, z2);
            if (i4 == -1) {
                break;
            }
            i5 = timeline2.getIndexOfPeriod(timeline3.getUidOfPeriod(i4));
            i2++;
            timeline = timeline3;
            period = period2;
            window = window2;
            i = i6;
            z = z2;
        }
        period2 = period;
        if (i5 == -1) {
            return -1;
        }
        return timeline2.getPeriod(i5, period2).windowIndex;
    }

    private void scheduleNextWork(long j) {
        long j2 = (this.playbackInfo.f18829e != 3 || (!this.dynamicSchedulingEnabled && shouldPlayWhenReady())) ? BUFFERING_MAXIMUM_INTERVAL_MS : 1000L;
        if (this.dynamicSchedulingEnabled && shouldPlayWhenReady()) {
            for (TG1 tg1 : this.renderers) {
                if (isRendererEnabled(tg1)) {
                    j2 = Math.min(j2, Util.usToMs(tg1.mo6989f(this.rendererPositionUs, this.rendererPositionElapsedRealtimeUs)));
                }
            }
        }
        this.handler.sendEmptyMessageAtTime(2, j + j2);
    }

    private void seekToCurrentPosition(boolean z) throws ExoPlaybackException {
        C12912rY0 c12912rY0 = this.queue.f21252i.f53300f.f54043a;
        long seekToPeriodPosition = seekToPeriodPosition(c12912rY0, this.playbackInfo.f18843s, true, false);
        if (seekToPeriodPosition != this.playbackInfo.f18843s) {
            C9979Yo1 c9979Yo1 = this.playbackInfo;
            this.playbackInfo = handlePositionDiscontinuity(c12912rY0, seekToPeriodPosition, c9979Yo1.f18827c, c9979Yo1.f18828d, z, 5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00a1 A[Catch: all -> 0x00a4, TryCatch #2 {all -> 0x00a4, blocks: (B:6:0x0097, B:8:0x00a1, B:16:0x00ad, B:18:0x00b3, B:19:0x00b6, B:20:0x00be, B:55:0x00ce, B:59:0x00d6), top: B:5:0x0097 }] */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, mY0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void seekToInternal(androidx.media3.exoplayer.ExoPlayerImplInternal.SeekPosition r20) throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.ExoPlayerImplInternal.seekToInternal(androidx.media3.exoplayer.ExoPlayerImplInternal$SeekPosition):void");
    }

    private long seekToPeriodPosition(C12912rY0 c12912rY0, long j, boolean z) throws ExoPlaybackException {
        C1884n c1884n = this.queue;
        return seekToPeriodPosition(c12912rY0, j, c1884n.f21252i != c1884n.f21253j, z);
    }

    private void sendMessageInternal(C13940xp1 c13940xp1) throws ExoPlaybackException {
        c13940xp1.getClass();
        sendMessageToTarget(c13940xp1);
    }

    private void sendMessageToTarget(C13940xp1 c13940xp1) throws ExoPlaybackException {
        if (c13940xp1.f60652g != this.playbackLooper) {
            this.handler.obtainMessage(15, c13940xp1).sendToTarget();
            return;
        }
        deliverMessage(c13940xp1);
        int i = this.playbackInfo.f18829e;
        if (i == 3 || i == 2) {
            this.handler.sendEmptyMessage(2);
        }
    }

    private void sendMessageToTargetThread(C13940xp1 c13940xp1) {
        Looper looper = c13940xp1.f60652g;
        if (looper.getThread().isAlive()) {
            this.clock.createHandler(looper, null).post(new RunnableC1879i(1, this, c13940xp1));
        } else {
            Log.m10132w("TAG", "Trying to send message on a dead thread.");
            c13940xp1.m35871b(false);
        }
    }

    private void setAllRendererStreamsFinal(long j) {
        for (TG1 tg1 : this.renderers) {
            if (((AbstractC0578Im) tg1).f6589i != null) {
                setCurrentStreamFinal(tg1, j);
            }
        }
    }

    private void setCurrentStreamFinal(TG1 tg1, long j) {
        ((AbstractC0578Im) tg1).f6594n = true;
        if (tg1 instanceof C13838x92) {
            C13838x92 c13838x92 = (C13838x92) tg1;
            Assertions.checkState(c13838x92.f6594n);
            c13838x92.f60185K = j;
        }
    }

    private void setForegroundModeInternal(boolean z, AtomicBoolean atomicBoolean) {
        if (this.foregroundMode != z) {
            this.foregroundMode = z;
            if (!z) {
                for (TG1 tg1 : this.renderers) {
                    if (!isRendererEnabled(tg1) && this.renderersToReset.remove(tg1)) {
                        ((AbstractC0578Im) tg1).m3674z();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    private void setMediaClockPlaybackParameters(PlaybackParameters playbackParameters) {
        this.handler.removeMessages(16);
        this.mediaClock.setPlaybackParameters(playbackParameters);
    }

    private void setMediaItemsInternal(MediaSourceListUpdateMessage mediaSourceListUpdateMessage) throws ExoPlaybackException {
        this.playbackInfoUpdate.incrementPendingOperationAcks(1);
        if (mediaSourceListUpdateMessage.windowIndex != -1) {
            this.pendingInitialSeekPosition = new SeekPosition(new C8901Ep1(mediaSourceListUpdateMessage.mediaSourceHolders, mediaSourceListUpdateMessage.shuffleOrder), mediaSourceListUpdateMessage.windowIndex, mediaSourceListUpdateMessage.positionUs);
        }
        GY0 gy0 = this.mediaSourceList;
        List list = mediaSourceListUpdateMessage.mediaSourceHolders;
        WT1 wt1 = mediaSourceListUpdateMessage.shuffleOrder;
        ArrayList arrayList = gy0.f5055b;
        gy0.m2663g(0, arrayList.size());
        handleMediaSourceListInfoRefreshed(gy0.m2657a(arrayList.size(), list, wt1), false);
    }

    private void setOffloadSchedulingEnabled(boolean z) {
        if (z == this.offloadSchedulingEnabled) {
            return;
        }
        this.offloadSchedulingEnabled = z;
        if (z || !this.playbackInfo.f18840p) {
            return;
        }
        this.handler.sendEmptyMessage(2);
    }

    private void setPauseAtEndOfWindowInternal(boolean z) throws ExoPlaybackException {
        this.pauseAtEndOfWindow = z;
        resetPendingPauseAtEndOfPeriod();
        if (this.pendingPauseAtEndOfPeriod) {
            C1884n c1884n = this.queue;
            if (c1884n.f21253j != c1884n.f21252i) {
                seekToCurrentPosition(true);
                handleLoadingMediaPeriodChanged(false);
            }
        }
    }

    private void setPlayWhenReadyInternal(boolean z, int i, boolean z2, int i2) throws ExoPlaybackException {
        this.playbackInfoUpdate.incrementPendingOperationAcks(z2 ? 1 : 0);
        this.playbackInfo = this.playbackInfo.m8687d(i2, i, z);
        updateRebufferingState(false, false);
        notifyTrackSelectionPlayWhenReadyChanged(z);
        if (!shouldPlayWhenReady()) {
            stopRenderers();
            updatePlaybackPositions();
            return;
        }
        int i3 = this.playbackInfo.f18829e;
        if (i3 != 3) {
            if (i3 == 2) {
                this.handler.sendEmptyMessage(2);
                return;
            }
            return;
        }
        C1749aP c1749aP = this.mediaClock;
        c1749aP.f20041f = true;
        BZ1 bz1 = c1749aP.f20036a;
        if (!bz1.f1145b) {
            bz1.f1147d = bz1.f1144a.elapsedRealtime();
            bz1.f1145b = true;
        }
        startRenderers();
        this.handler.sendEmptyMessage(2);
    }

    private void setPlaybackParametersInternal(PlaybackParameters playbackParameters) throws ExoPlaybackException {
        setMediaClockPlaybackParameters(playbackParameters);
        handlePlaybackParameters(this.mediaClock.getPlaybackParameters(), true);
    }

    private void setPreloadConfigurationInternal(ExoPlayer.PreloadConfiguration preloadConfiguration) {
        this.preloadConfiguration = preloadConfiguration;
        C1884n c1884n = this.queue;
        Timeline timeline = this.playbackInfo.f18825a;
        c1884n.f21258o = preloadConfiguration;
        c1884n.m10221i(timeline);
    }

    private void setRepeatModeInternal(int i) throws ExoPlaybackException {
        this.repeatMode = i;
        C1884n c1884n = this.queue;
        Timeline timeline = this.playbackInfo.f18825a;
        c1884n.f21250g = i;
        if (!c1884n.m10229r(timeline)) {
            seekToCurrentPosition(true);
        }
        handleLoadingMediaPeriodChanged(false);
    }

    private void setSeekParametersInternal(WO1 wo1) {
        this.seekParameters = wo1;
    }

    private void setShuffleModeEnabledInternal(boolean z) throws ExoPlaybackException {
        this.shuffleModeEnabled = z;
        C1884n c1884n = this.queue;
        Timeline timeline = this.playbackInfo.f18825a;
        c1884n.f21251h = z;
        if (!c1884n.m10229r(timeline)) {
            seekToCurrentPosition(true);
        }
        handleLoadingMediaPeriodChanged(false);
    }

    private void setShuffleOrderInternal(WT1 wt1) throws ExoPlaybackException {
        this.playbackInfoUpdate.incrementPendingOperationAcks(1);
        GY0 gy0 = this.mediaSourceList;
        int size = gy0.f5055b.size();
        VT1 vt1 = (VT1) wt1;
        if (vt1.f16271b.length != size) {
            wt1 = new VT1(new Random(vt1.f16270a.nextLong())).m7627a(0, size);
        }
        gy0.f5063j = wt1;
        handleMediaSourceListInfoRefreshed(gy0.m2658b(), false);
    }

    private void setState(int i) {
        C9979Yo1 c9979Yo1 = this.playbackInfo;
        if (c9979Yo1.f18829e != i) {
            if (i != 2) {
                this.playbackMaybeBecameStuckAtMs = C1848C.TIME_UNSET;
            }
            this.playbackInfo = c9979Yo1.m8690g(i);
        }
    }

    private boolean shouldAdvancePlayingPeriod() {
        C12257nY0 c12257nY0;
        C12257nY0 c12257nY02;
        return shouldPlayWhenReady() && !this.pendingPauseAtEndOfPeriod && (c12257nY0 = this.queue.f21252i) != null && (c12257nY02 = c12257nY0.f53306l) != null && this.rendererPositionUs >= c12257nY02.m32757e() && c12257nY02.f53301g;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object, mY0] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, tQ1] */
    private boolean shouldContinueLoading() {
        if (!isLoadingPossible()) {
            return false;
        }
        C12257nY0 c12257nY0 = this.queue.f21254k;
        long totalBufferedDurationUs = getTotalBufferedDurationUs(!c12257nY0.f53298d ? 0L : c12257nY0.f53295a.mo4485c());
        if (c12257nY0 != this.queue.f21252i) {
            long j = c12257nY0.f53300f.f54044b;
        }
        long j2 = shouldUseLivePlaybackSpeedControl(this.playbackInfo.f18825a, c12257nY0.f53300f.f54043a) ? ((C1353UO) this.livePlaybackSpeedControl).f15378h : C1848C.TIME_UNSET;
        C13451up1 c13451up1 = this.playerId;
        Timeline timeline = this.playbackInfo.f18825a;
        C12912rY0 c12912rY0 = c12257nY0.f53300f.f54043a;
        float f = this.mediaClock.getPlaybackParameters().speed;
        boolean z = this.playbackInfo.f18836l;
        VP0 vp0 = new VP0(c13451up1, totalBufferedDurationUs, f, this.isRebuffering, j2);
        boolean m7923c = ((C1485WO) this.loadControl).m7923c(vp0);
        C12257nY0 c12257nY02 = this.queue.f21252i;
        if (m7923c || !c12257nY02.f53298d || totalBufferedDurationUs >= PLAYBACK_BUFFER_EMPTY_THRESHOLD_US) {
            return m7923c;
        }
        if (this.backBufferDurationUs <= 0 && !this.retainBackBufferFromKeyframe) {
            return m7923c;
        }
        c12257nY02.f53295a.mo5011r(this.playbackInfo.f18843s, false);
        return ((C1485WO) this.loadControl).m7923c(vp0);
    }

    private boolean shouldPlayWhenReady() {
        C9979Yo1 c9979Yo1 = this.playbackInfo;
        return c9979Yo1.f18836l && c9979Yo1.f18838n == 0;
    }

    private boolean shouldTransitionToReadyState(boolean z) {
        int i;
        if (this.enabledRendererCount == 0) {
            return isTimelineReady();
        }
        if (z) {
            C9979Yo1 c9979Yo1 = this.playbackInfo;
            if (c9979Yo1.f18831g) {
                C12257nY0 c12257nY0 = this.queue.f21252i;
                long j = shouldUseLivePlaybackSpeedControl(c9979Yo1.f18825a, c12257nY0.f53300f.f54043a) ? ((C1353UO) this.livePlaybackSpeedControl).f15378h : -9223372036854775807L;
                C12257nY0 c12257nY02 = this.queue.f21254k;
                boolean z2 = c12257nY02.m32758f() && c12257nY02.f53300f.f54051i;
                boolean z3 = c12257nY02.f53300f.f54043a.m33837b() && !c12257nY02.f53298d;
                if (!z2 && !z3) {
                    WP0 wp0 = this.loadControl;
                    Timeline timeline = this.playbackInfo.f18825a;
                    C12912rY0 c12912rY0 = c12257nY0.f53300f.f54043a;
                    long totalBufferedDurationUs = getTotalBufferedDurationUs();
                    float f = this.mediaClock.getPlaybackParameters().speed;
                    boolean z4 = this.playbackInfo.f18836l;
                    boolean z5 = this.isRebuffering;
                    C1485WO c1485wo = (C1485WO) wp0;
                    c1485wo.getClass();
                    long playoutDurationForMediaDuration = Util.getPlayoutDurationForMediaDuration(totalBufferedDurationUs, f);
                    long j2 = z5 ? c1485wo.f16921e : c1485wo.f16920d;
                    if (j != C1848C.TIME_UNSET) {
                        j2 = Math.min(j / 2, j2);
                    }
                    if (j2 > 0 && playoutDurationForMediaDuration < j2) {
                        C1091QM c1091qm = c1485wo.f16917a;
                        synchronized (c1091qm) {
                            i = c1091qm.f12422d * c1091qm.f12420b;
                        }
                        if (i >= c1485wo.m7922b()) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    private boolean shouldUseLivePlaybackSpeedControl(Timeline timeline, C12912rY0 c12912rY0) {
        if (!c12912rY0.m33837b() && !timeline.isEmpty()) {
            timeline.getWindow(timeline.getPeriodByUid(c12912rY0.f56196a, this.period).windowIndex, this.window);
            if (this.window.isLive()) {
                Timeline.Window window = this.window;
                if (window.isDynamic && window.windowStartTimeMs != C1848C.TIME_UNSET) {
                    return true;
                }
            }
        }
        return false;
    }

    private void startRenderers() throws ExoPlaybackException {
        C12257nY0 c12257nY0 = this.queue.f21252i;
        if (c12257nY0 == null) {
            return;
        }
        C11131gd2 c11131gd2 = c12257nY0.f53308n;
        for (int i = 0; i < this.renderers.length; i++) {
            if (c11131gd2.m29803b(i)) {
                AbstractC0578Im abstractC0578Im = (AbstractC0578Im) this.renderers[i];
                int i2 = abstractC0578Im.f6588h;
                if (i2 == 1) {
                    Assertions.checkState(i2 == 1);
                    abstractC0578Im.f6588h = 2;
                    abstractC0578Im.mo3670u();
                }
            }
        }
    }

    private void stopInternal(boolean z, boolean z2) {
        resetInternal(z || !this.foregroundMode, false, true, false);
        this.playbackInfoUpdate.incrementPendingOperationAcks(z2 ? 1 : 0);
        C1485WO c1485wo = (C1485WO) this.loadControl;
        if (c1485wo.f16924h.remove(this.playerId) != null) {
            c1485wo.m7924d();
        }
        setState(1);
    }

    private void stopRenderers() throws ExoPlaybackException {
        C1749aP c1749aP = this.mediaClock;
        c1749aP.f20041f = false;
        BZ1 bz1 = c1749aP.f20036a;
        if (bz1.f1145b) {
            bz1.m688a(bz1.mo689g());
            bz1.f1145b = false;
        }
        for (TG1 tg1 : this.renderers) {
            if (isRendererEnabled(tg1)) {
                ensureStopped(tg1);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, tQ1] */
    private void updateIsLoading() {
        C12257nY0 c12257nY0 = this.queue.f21254k;
        boolean z = this.shouldContinueLoading || (c12257nY0 != null && c12257nY0.f53295a.isLoading());
        C9979Yo1 c9979Yo1 = this.playbackInfo;
        if (z != c9979Yo1.f18831g) {
            this.playbackInfo = new C9979Yo1(c9979Yo1.f18825a, c9979Yo1.f18826b, c9979Yo1.f18827c, c9979Yo1.f18828d, c9979Yo1.f18829e, c9979Yo1.f18830f, z, c9979Yo1.f18832h, c9979Yo1.f18833i, c9979Yo1.f18834j, c9979Yo1.f18835k, c9979Yo1.f18836l, c9979Yo1.f18837m, c9979Yo1.f18838n, c9979Yo1.f18839o, c9979Yo1.f18841q, c9979Yo1.f18842r, c9979Yo1.f18843s, c9979Yo1.f18844t, c9979Yo1.f18840p);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private void updateLoadControlTrackSelection(C12912rY0 c12912rY0, Vc2 vc2, C11131gd2 c11131gd2) {
        WP0 wp0 = this.loadControl;
        C13451up1 c13451up1 = this.playerId;
        Timeline timeline = this.playbackInfo.f18825a;
        TG1[] tg1Arr = this.renderers;
        InterfaceC10558d40[] interfaceC10558d40Arr = c11131gd2.f45715c;
        C1485WO c1485wo = (C1485WO) wp0;
        C1416VO c1416vo = (C1416VO) Assertions.checkNotNull((C1416VO) c1485wo.f16924h.get(c13451up1));
        int i = c1485wo.f16922f;
        if (i == -1) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int i4 = 13107200;
                if (i2 < tg1Arr.length) {
                    if (interfaceC10558d40Arr[i2] != null) {
                        switch (((AbstractC0578Im) tg1Arr[i2]).f6582b) {
                            case 0:
                                i4 = 144310272;
                                i3 += i4;
                                break;
                            case 1:
                                i3 += i4;
                                break;
                            case 2:
                                i4 = 131072000;
                                i3 += i4;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                i4 = 131072;
                                i3 += i4;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                    }
                    i2++;
                } else {
                    i = Math.max(13107200, i3);
                }
            }
        }
        c1416vo.f16232b = i;
        c1485wo.m7924d();
    }

    private void updateMediaSourcesWithMediaItemsInternal(int i, int i2, List<MediaItem> list) throws ExoPlaybackException {
        this.playbackInfoUpdate.incrementPendingOperationAcks(1);
        GY0 gy0 = this.mediaSourceList;
        gy0.getClass();
        ArrayList arrayList = gy0.f5055b;
        Assertions.checkArgument(i >= 0 && i <= i2 && i2 <= arrayList.size());
        Assertions.checkArgument(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((EY0) arrayList.get(i3)).f3457a.mo4845b(list.get(i3 - i));
        }
        handleMediaSourceListInfoRefreshed(gy0.m2658b(), false);
    }

    private void updatePeriods() throws ExoPlaybackException {
        if (this.playbackInfo.f18825a.isEmpty() || !this.mediaSourceList.f5064k) {
            return;
        }
        boolean maybeUpdateLoadingPeriod = maybeUpdateLoadingPeriod();
        maybeUpdateReadingPeriod();
        maybeUpdateReadingRenderers();
        maybeUpdatePlayingPeriod();
        maybeUpdatePreloadPeriods(maybeUpdateLoadingPeriod);
    }

    /* JADX WARN: Type inference failed for: r2v21, types: [java.lang.Object, mY0] */
    private void updatePlaybackPositions() throws ExoPlaybackException {
        long j;
        long j2;
        float f;
        C12257nY0 c12257nY0 = this.queue.f21252i;
        if (c12257nY0 == null) {
            return;
        }
        long mo5007g = c12257nY0.f53298d ? c12257nY0.f53295a.mo5007g() : -9223372036854775807L;
        if (mo5007g != C1848C.TIME_UNSET) {
            if (!c12257nY0.m32758f()) {
                this.queue.m10225m(c12257nY0);
                handleLoadingMediaPeriodChanged(false);
                maybeContinueLoading();
            }
            resetRendererPosition(mo5007g);
            if (mo5007g != this.playbackInfo.f18843s) {
                C9979Yo1 c9979Yo1 = this.playbackInfo;
                this.playbackInfo = handlePositionDiscontinuity(c9979Yo1.f18826b, mo5007g, c9979Yo1.f18827c, mo5007g, true, 5);
            }
        } else {
            C1749aP c1749aP = this.mediaClock;
            boolean z = c12257nY0 != this.queue.f21253j;
            BZ1 bz1 = c1749aP.f20036a;
            TG1 tg1 = c1749aP.f20038c;
            if (tg1 == null || tg1.isEnded() || ((z && ((AbstractC0578Im) c1749aP.f20038c).f6588h != 2) || (!c1749aP.f20038c.isReady() && (z || ((AbstractC0578Im) c1749aP.f20038c).m3669o())))) {
                c1749aP.f20040e = true;
                if (c1749aP.f20041f && !bz1.f1145b) {
                    bz1.f1147d = bz1.f1144a.elapsedRealtime();
                    bz1.f1145b = true;
                }
            } else {
                GX0 gx0 = (GX0) Assertions.checkNotNull(c1749aP.f20039d);
                long mo689g = gx0.mo689g();
                if (c1749aP.f20040e) {
                    if (mo689g >= bz1.mo689g()) {
                        c1749aP.f20040e = false;
                        if (c1749aP.f20041f && !bz1.f1145b) {
                            bz1.f1147d = bz1.f1144a.elapsedRealtime();
                            bz1.f1145b = true;
                        }
                    } else if (bz1.f1145b) {
                        bz1.m688a(bz1.mo689g());
                        bz1.f1145b = false;
                    }
                }
                bz1.m688a(mo689g);
                PlaybackParameters playbackParameters = gx0.getPlaybackParameters();
                if (!playbackParameters.equals(bz1.f1148e)) {
                    bz1.setPlaybackParameters(playbackParameters);
                    c1749aP.f20037b.onPlaybackParametersChanged(playbackParameters);
                }
            }
            long mo689g2 = c1749aP.mo689g();
            this.rendererPositionUs = mo689g2;
            long j3 = mo689g2 - c12257nY0.f53309o;
            maybeTriggerPendingMessages(this.playbackInfo.f18843s, j3);
            if (this.mediaClock.mo2656d()) {
                boolean z2 = !this.playbackInfoUpdate.positionDiscontinuity;
                C9979Yo1 c9979Yo12 = this.playbackInfo;
                this.playbackInfo = handlePositionDiscontinuity(c9979Yo12.f18826b, j3, c9979Yo12.f18827c, j3, z2, 6);
            } else {
                C9979Yo1 c9979Yo13 = this.playbackInfo;
                c9979Yo13.f18843s = j3;
                c9979Yo13.f18844t = SystemClock.elapsedRealtime();
            }
        }
        this.playbackInfo.f18841q = this.queue.f21254k.m32756d();
        this.playbackInfo.f18842r = getTotalBufferedDurationUs();
        C9979Yo1 c9979Yo14 = this.playbackInfo;
        if (c9979Yo14.f18836l && c9979Yo14.f18829e == 3 && shouldUseLivePlaybackSpeedControl(c9979Yo14.f18825a, c9979Yo14.f18826b)) {
            float f2 = 1.0f;
            if (this.playbackInfo.f18839o.speed == 1.0f) {
                TP0 tp0 = this.livePlaybackSpeedControl;
                long currentLiveOffsetUs = getCurrentLiveOffsetUs();
                long totalBufferedDurationUs = getTotalBufferedDurationUs();
                C1353UO c1353uo = (C1353UO) tp0;
                if (c1353uo.f15373c != C1848C.TIME_UNSET) {
                    long j4 = currentLiveOffsetUs - totalBufferedDurationUs;
                    long j5 = c1353uo.f15383m;
                    if (j5 == C1848C.TIME_UNSET) {
                        c1353uo.f15383m = j4;
                        c1353uo.f15384n = 0L;
                        j = -9223372036854775807L;
                    } else {
                        j = -9223372036854775807L;
                        c1353uo.f15383m = Math.max(j4, (long) ((j4 * 9.999871E-4f) + (j5 * 0.999f)));
                        c1353uo.f15384n = (long) ((9.999871E-4f * Math.abs(j4 - r9)) + (c1353uo.f15384n * 0.999f));
                    }
                    if (c1353uo.f15382l != j) {
                        j2 = 1000;
                        if (SystemClock.elapsedRealtime() - c1353uo.f15382l < 1000) {
                            f2 = c1353uo.f15381k;
                        }
                    } else {
                        j2 = 1000;
                    }
                    c1353uo.f15382l = SystemClock.elapsedRealtime();
                    long j6 = (c1353uo.f15384n * 3) + c1353uo.f15383m;
                    if (c1353uo.f15378h > j6) {
                        float msToUs = Util.msToUs(j2);
                        f = 1.0E-7f;
                        long[] jArr = {j6, c1353uo.f15375e, c1353uo.f15378h - (((long) ((c1353uo.f15381k - 1.0f) * msToUs)) + ((long) ((c1353uo.f15379i - 1.0f) * msToUs)))};
                        long j7 = jArr[0];
                        for (int i = 1; i < 3; i++) {
                            long j8 = jArr[i];
                            if (j8 > j7) {
                                j7 = j8;
                            }
                        }
                        c1353uo.f15378h = j7;
                    } else {
                        f = 1.0E-7f;
                        long constrainValue = Util.constrainValue(currentLiveOffsetUs - ((long) (Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, c1353uo.f15381k - 1.0f) / 1.0E-7f)), c1353uo.f15378h, j6);
                        c1353uo.f15378h = constrainValue;
                        long j9 = c1353uo.f15377g;
                        if (j9 != j && constrainValue > j9) {
                            c1353uo.f15378h = j9;
                        }
                    }
                    long j10 = currentLiveOffsetUs - c1353uo.f15378h;
                    if (Math.abs(j10) < c1353uo.f15371a) {
                        c1353uo.f15381k = 1.0f;
                    } else {
                        c1353uo.f15381k = Util.constrainValue((f * j10) + 1.0f, c1353uo.f15380j, c1353uo.f15379i);
                    }
                    f2 = c1353uo.f15381k;
                }
                if (this.mediaClock.getPlaybackParameters().speed != f2) {
                    setMediaClockPlaybackParameters(this.playbackInfo.f18839o.withSpeed(f2));
                    handlePlaybackParameters(this.playbackInfo.f18839o, this.mediaClock.getPlaybackParameters().speed, false, false);
                }
            }
        }
    }

    private void updatePlaybackSpeedSettingsForNewPeriod(Timeline timeline, C12912rY0 c12912rY0, Timeline timeline2, C12912rY0 c12912rY02, long j, boolean z) throws ExoPlaybackException {
        if (!shouldUseLivePlaybackSpeedControl(timeline, c12912rY0)) {
            PlaybackParameters playbackParameters = c12912rY0.m33837b() ? PlaybackParameters.DEFAULT : this.playbackInfo.f18839o;
            if (this.mediaClock.getPlaybackParameters().equals(playbackParameters)) {
                return;
            }
            setMediaClockPlaybackParameters(playbackParameters);
            handlePlaybackParameters(this.playbackInfo.f18839o, playbackParameters.speed, false, false);
            return;
        }
        timeline.getWindow(timeline.getPeriodByUid(c12912rY0.f56196a, this.period).windowIndex, this.window);
        TP0 tp0 = this.livePlaybackSpeedControl;
        MediaItem.LiveConfiguration liveConfiguration = (MediaItem.LiveConfiguration) Util.castNonNull(this.window.liveConfiguration);
        C1353UO c1353uo = (C1353UO) tp0;
        c1353uo.getClass();
        c1353uo.f15373c = Util.msToUs(liveConfiguration.targetOffsetMs);
        c1353uo.f15376f = Util.msToUs(liveConfiguration.minOffsetMs);
        c1353uo.f15377g = Util.msToUs(liveConfiguration.maxOffsetMs);
        float f = liveConfiguration.minPlaybackSpeed;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        c1353uo.f15380j = f;
        float f2 = liveConfiguration.maxPlaybackSpeed;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        c1353uo.f15379i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            c1353uo.f15373c = C1848C.TIME_UNSET;
        }
        c1353uo.m7304a();
        if (j != C1848C.TIME_UNSET) {
            C1353UO c1353uo2 = (C1353UO) this.livePlaybackSpeedControl;
            c1353uo2.f15374d = getLiveOffsetUs(timeline, c12912rY0.f56196a, j);
            c1353uo2.m7304a();
            return;
        }
        if (!Util.areEqual(!timeline2.isEmpty() ? timeline2.getWindow(timeline2.getPeriodByUid(c12912rY02.f56196a, this.period).windowIndex, this.window).uid : null, this.window.uid) || z) {
            C1353UO c1353uo3 = (C1353UO) this.livePlaybackSpeedControl;
            c1353uo3.f15374d = C1848C.TIME_UNSET;
            c1353uo3.m7304a();
        }
    }

    private void updateRebufferingState(boolean z, boolean z2) {
        this.isRebuffering = z;
        this.lastRebufferRealtimeMs = (!z || z2) ? C1848C.TIME_UNSET : this.clock.elapsedRealtime();
    }

    private void updateTrackSelectionPlaybackSpeed(float f) {
        for (C12257nY0 c12257nY0 = this.queue.f21252i; c12257nY0 != null; c12257nY0 = c12257nY0.f53306l) {
            for (InterfaceC10558d40 interfaceC10558d40 : c12257nY0.f53308n.f45715c) {
                if (interfaceC10558d40 != null) {
                    interfaceC10558d40.mo4787g(f);
                }
            }
        }
    }

    private synchronized void waitUninterruptibly(InterfaceC11861l32 interfaceC11861l32, long j) {
        long elapsedRealtime = this.clock.elapsedRealtime() + j;
        boolean z = false;
        while (!((Boolean) interfaceC11861l32.get()).booleanValue() && j > 0) {
            try {
                this.clock.onThreadBlocked();
                wait(j);
            } catch (InterruptedException unused) {
                z = true;
            }
            j = elapsedRealtime - this.clock.elapsedRealtime();
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public void addMediaSources(int i, List<EY0> list, WT1 wt1) {
        this.handler.obtainMessage(18, i, 0, new MediaSourceListUpdateMessage(list, wt1, -1, C1848C.TIME_UNSET)).sendToTarget();
    }

    public void experimentalSetForegroundModeTimeoutMs(long j) {
        this.setForegroundModeTimeoutMs = j;
    }

    public Looper getPlaybackLooper() {
        return this.playbackLooper;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        C12257nY0 c12257nY0;
        int i;
        C12257nY0 c12257nY02;
        int i2;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i3 = message.arg2;
                    setPlayWhenReadyInternal(z, i3 >> 4, true, i3 & 15);
                    break;
                case 2:
                    doSomeWork();
                    break;
                case 3:
                    seekToInternal((SeekPosition) message.obj);
                    break;
                case 4:
                    setPlaybackParametersInternal((PlaybackParameters) message.obj);
                    break;
                case 5:
                    setSeekParametersInternal((WO1) message.obj);
                    break;
                case 6:
                    stopInternal(false, true);
                    break;
                case 7:
                    releaseInternal();
                    return true;
                case 8:
                    handlePeriodPrepared((InterfaceC12094mY0) message.obj);
                    break;
                case 9:
                    handleContinueLoadingRequested((InterfaceC12094mY0) message.obj);
                    break;
                case 10:
                    reselectTracksInternal();
                    break;
                case 11:
                    setRepeatModeInternal(message.arg1);
                    break;
                case 12:
                    setShuffleModeEnabledInternal(message.arg1 != 0);
                    break;
                case 13:
                    setForegroundModeInternal(message.arg1 != 0, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    sendMessageInternal((C13940xp1) message.obj);
                    break;
                case 15:
                    sendMessageToTargetThread((C13940xp1) message.obj);
                    break;
                case 16:
                    handlePlaybackParameters((PlaybackParameters) message.obj, false);
                    break;
                case 17:
                    setMediaItemsInternal((MediaSourceListUpdateMessage) message.obj);
                    break;
                case 18:
                    addMediaItemsInternal((MediaSourceListUpdateMessage) message.obj, message.arg1);
                    break;
                case 19:
                    moveMediaItemsInternal((MoveMediaItemsMessage) message.obj);
                    break;
                case 20:
                    removeMediaItemsInternal(message.arg1, message.arg2, (WT1) message.obj);
                    break;
                case 21:
                    setShuffleOrderInternal((WT1) message.obj);
                    break;
                case 22:
                    mediaSourceListUpdateRequestedInternal();
                    break;
                case 23:
                    setPauseAtEndOfWindowInternal(message.arg1 != 0);
                    break;
                case 24:
                default:
                    return false;
                case 25:
                    attemptRendererErrorRecovery();
                    break;
                case 26:
                    reselectTracksInternalAndSeek();
                    break;
                case 27:
                    updateMediaSourcesWithMediaItemsInternal(message.arg1, message.arg2, (List) message.obj);
                    break;
                case 28:
                    setPreloadConfigurationInternal((ExoPlayer.PreloadConfiguration) message.obj);
                    break;
                case 29:
                    prepareInternal();
                    break;
            }
        } catch (ParserException e) {
            int i4 = e.dataType;
            if (i4 == 1) {
                i2 = e.contentIsMalformed ? 3001 : 3003;
            } else {
                if (i4 == 4) {
                    i2 = e.contentIsMalformed ? 3002 : 3004;
                }
                handleIoException(e, r4);
            }
            r4 = i2;
            handleIoException(e, r4);
        } catch (DataSourceException e2) {
            handleIoException(e2, e2.f21179a);
        } catch (ExoPlaybackException e3) {
            e = e3;
            if (e.f21189a == 1 && (c12257nY02 = this.queue.f21253j) != null) {
                e = e.m10145a(c12257nY02.f53300f.f54043a);
            }
            if (e.f21195g && (this.pendingRecoverableRendererError == null || (i = e.errorCode) == 5004 || i == 5003)) {
                Log.m10133w(TAG, "Recoverable renderer error", e);
                ExoPlaybackException exoPlaybackException = this.pendingRecoverableRendererError;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.pendingRecoverableRendererError;
                } else {
                    this.pendingRecoverableRendererError = e;
                }
                HandlerWrapper handlerWrapper = this.handler;
                handlerWrapper.sendMessageAtFrontOfQueue(handlerWrapper.obtainMessage(25, e));
            } else {
                ExoPlaybackException exoPlaybackException2 = this.pendingRecoverableRendererError;
                if (exoPlaybackException2 != null) {
                    exoPlaybackException2.addSuppressed(e);
                    e = this.pendingRecoverableRendererError;
                }
                Log.m10129e(TAG, "Playback error", e);
                if (e.f21189a == 1) {
                    C1884n c1884n = this.queue;
                    if (c1884n.f21252i != c1884n.f21253j) {
                        while (true) {
                            C1884n c1884n2 = this.queue;
                            c12257nY0 = c1884n2.f21252i;
                            if (c12257nY0 == c1884n2.f21253j) {
                                break;
                            }
                            c1884n2.m10213a();
                        }
                        C12257nY0 c12257nY03 = (C12257nY0) Assertions.checkNotNull(c12257nY0);
                        maybeNotifyPlaybackInfoChanged();
                        C12422oY0 c12422oY0 = c12257nY03.f53300f;
                        C12912rY0 c12912rY0 = c12422oY0.f54043a;
                        long j = c12422oY0.f54044b;
                        this.playbackInfo = handlePositionDiscontinuity(c12912rY0, j, c12422oY0.f54045c, j, true, 0);
                    }
                }
                stopInternal(true, false);
                this.playbackInfo = this.playbackInfo.m8688e(e);
            }
        } catch (DrmSession$DrmSessionException e4) {
            handleIoException(e4, e4.f21211a);
        } catch (BehindLiveWindowException e5) {
            handleIoException(e5, 1002);
        } catch (IOException e6) {
            handleIoException(e6, 2000);
        } catch (RuntimeException e7) {
            ExoPlaybackException exoPlaybackException3 = new ExoPlaybackException(2, e7, ((e7 instanceof IllegalStateException) || (e7 instanceof IllegalArgumentException)) ? 1004 : 1000);
            Log.m10129e(TAG, "Playback error", exoPlaybackException3);
            stopInternal(true, false);
            this.playbackInfo = this.playbackInfo.m8688e(exoPlaybackException3);
        }
        maybeNotifyPlaybackInfoChanged();
        return true;
    }

    public void moveMediaSources(int i, int i2, int i3, WT1 wt1) {
        this.handler.obtainMessage(19, new MoveMediaItemsMessage(i, i2, i3, wt1)).sendToTarget();
    }

    @Override // p000.InterfaceC1682ZO
    public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        this.handler.obtainMessage(16, playbackParameters).sendToTarget();
    }

    @Override // p000.FY0
    public void onPlaylistUpdateRequested() {
        this.handler.removeMessages(2);
        this.handler.sendEmptyMessage(22);
    }

    @Override // p000.InterfaceC11931lY0
    public void onPrepared(InterfaceC12094mY0 interfaceC12094mY0) {
        this.handler.obtainMessage(8, interfaceC12094mY0).sendToTarget();
    }

    public void onRendererCapabilitiesChanged(TG1 tg1) {
        this.handler.sendEmptyMessage(26);
    }

    @Override // p000.InterfaceC10805ed2
    public void onTrackSelectionsInvalidated() {
        this.handler.sendEmptyMessage(10);
    }

    public void prepare() {
        this.handler.obtainMessage(29).sendToTarget();
    }

    public synchronized boolean release() {
        if (!this.released && this.playbackLooper.getThread().isAlive()) {
            this.handler.sendEmptyMessage(7);
            waitUninterruptibly(new InterfaceC11861l32() { // from class: androidx.media3.exoplayer.m
                @Override // p000.InterfaceC11861l32
                public final Object get() {
                    Boolean lambda$release$0;
                    lambda$release$0 = ExoPlayerImplInternal.this.lambda$release$0();
                    return lambda$release$0;
                }
            }, this.releaseTimeoutMs);
            return this.released;
        }
        return true;
    }

    public void removeMediaSources(int i, int i2, WT1 wt1) {
        this.handler.obtainMessage(20, i, i2, wt1).sendToTarget();
    }

    public void seekTo(Timeline timeline, int i, long j) {
        this.handler.obtainMessage(3, new SeekPosition(timeline, i, j)).sendToTarget();
    }

    @Override // p000.InterfaceC13614vp1
    public synchronized void sendMessage(C13940xp1 c13940xp1) {
        if (!this.released && this.playbackLooper.getThread().isAlive()) {
            this.handler.obtainMessage(14, c13940xp1).sendToTarget();
            return;
        }
        Log.m10132w(TAG, "Ignoring messages sent after release.");
        c13940xp1.m35871b(false);
    }

    public synchronized boolean setForegroundMode(boolean z) {
        if (!this.released && this.playbackLooper.getThread().isAlive()) {
            if (z) {
                this.handler.obtainMessage(13, 1, 0).sendToTarget();
                return true;
            }
            AtomicBoolean atomicBoolean = new AtomicBoolean();
            this.handler.obtainMessage(13, 0, 0, atomicBoolean).sendToTarget();
            waitUninterruptibly(new C2013cP(1, atomicBoolean), this.setForegroundModeTimeoutMs);
            return atomicBoolean.get();
        }
        return true;
    }

    public void setMediaSources(List<EY0> list, int i, long j, WT1 wt1) {
        this.handler.obtainMessage(17, new MediaSourceListUpdateMessage(list, wt1, i, j)).sendToTarget();
    }

    public void setPauseAtEndOfWindow(boolean z) {
        this.handler.obtainMessage(23, z ? 1 : 0, 0).sendToTarget();
    }

    public void setPlayWhenReady(boolean z, int i, int i2) {
        this.handler.obtainMessage(1, z ? 1 : 0, i | (i2 << 4)).sendToTarget();
    }

    public void setPlaybackParameters(PlaybackParameters playbackParameters) {
        this.handler.obtainMessage(4, playbackParameters).sendToTarget();
    }

    public void setPreloadConfiguration(ExoPlayer.PreloadConfiguration preloadConfiguration) {
        this.handler.obtainMessage(28, preloadConfiguration).sendToTarget();
    }

    public void setRepeatMode(int i) {
        this.handler.obtainMessage(11, i, 0).sendToTarget();
    }

    public void setSeekParameters(WO1 wo1) {
        this.handler.obtainMessage(5, wo1).sendToTarget();
    }

    public void setShuffleModeEnabled(boolean z) {
        this.handler.obtainMessage(12, z ? 1 : 0, 0).sendToTarget();
    }

    public void setShuffleOrder(WT1 wt1) {
        this.handler.obtainMessage(21, wt1).sendToTarget();
    }

    public void stop() {
        this.handler.obtainMessage(6).sendToTarget();
    }

    public void updateMediaSourcesWithMediaItems(int i, int i2, List<MediaItem> list) {
        this.handler.obtainMessage(27, i, i2, list).sendToTarget();
    }

    private long getTotalBufferedDurationUs(long j) {
        C12257nY0 c12257nY0 = this.queue.f21254k;
        if (c12257nY0 == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.rendererPositionUs - c12257nY0.f53309o));
    }

    private void handlePlaybackParameters(PlaybackParameters playbackParameters, float f, boolean z, boolean z2) throws ExoPlaybackException {
        if (z) {
            if (z2) {
                this.playbackInfoUpdate.incrementPendingOperationAcks(1);
            }
            this.playbackInfo = this.playbackInfo.m8689f(playbackParameters);
        }
        updateTrackSelectionPlaybackSpeed(playbackParameters.speed);
        for (TG1 tg1 : this.renderers) {
            if (tg1 != null) {
                tg1.mo6990h(f, playbackParameters.speed);
            }
        }
    }

    @Override // p000.InterfaceC13060sQ1
    public void onContinueLoadingRequested(InterfaceC12094mY0 interfaceC12094mY0) {
        this.handler.obtainMessage(9, interfaceC12094mY0).sendToTarget();
    }

    private void enableRenderers(boolean[] zArr, long j) throws ExoPlaybackException {
        C12257nY0 c12257nY0 = this.queue.f21253j;
        C11131gd2 c11131gd2 = c12257nY0.f53308n;
        for (int i = 0; i < this.renderers.length; i++) {
            if (!c11131gd2.m29803b(i) && this.renderersToReset.remove(this.renderers[i])) {
                ((AbstractC0578Im) this.renderers[i]).m3674z();
            }
        }
        for (int i2 = 0; i2 < this.renderers.length; i2++) {
            if (c11131gd2.m29803b(i2)) {
                enableRenderer(i2, zArr[i2], j);
            }
        }
        c12257nY0.f53301g = true;
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, mY0] */
    private long seekToPeriodPosition(C12912rY0 c12912rY0, long j, boolean z, boolean z2) throws ExoPlaybackException {
        C1884n c1884n;
        stopRenderers();
        updateRebufferingState(false, true);
        if (z2 || this.playbackInfo.f18829e == 3) {
            setState(2);
        }
        C12257nY0 c12257nY0 = this.queue.f21252i;
        C12257nY0 c12257nY02 = c12257nY0;
        while (c12257nY02 != null && !c12912rY0.equals(c12257nY02.f53300f.f54043a)) {
            c12257nY02 = c12257nY02.f53306l;
        }
        if (z || c12257nY0 != c12257nY02 || (c12257nY02 != null && c12257nY02.f53309o + j < 0)) {
            for (TG1 tg1 : this.renderers) {
                disableRenderer(tg1);
            }
            if (c12257nY02 != null) {
                while (true) {
                    c1884n = this.queue;
                    if (c1884n.f21252i == c12257nY02) {
                        break;
                    }
                    c1884n.m10213a();
                }
                c1884n.m10225m(c12257nY02);
                c12257nY02.f53309o = 1000000000000L;
                enableRenderers();
            }
        }
        if (c12257nY02 != null) {
            ?? r6 = c12257nY02.f53295a;
            this.queue.m10225m(c12257nY02);
            if (!c12257nY02.f53298d) {
                c12257nY02.f53300f = c12257nY02.f53300f.m33015b(j);
            } else if (c12257nY02.f53299e) {
                j = r6.mo5006f(j);
                r6.mo5011r(j - this.backBufferDurationUs, this.retainBackBufferFromKeyframe);
            }
            resetRendererPosition(j);
            maybeContinueLoading();
        } else {
            this.queue.m10214b();
            resetRendererPosition(j);
        }
        handleLoadingMediaPeriodChanged(false);
        this.handler.sendEmptyMessage(2);
        return j;
    }
}
