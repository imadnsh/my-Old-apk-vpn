package p000;

import android.os.Looper;
import android.util.SparseArray;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.ExoPlaybackException;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.io.IOException;
import java.util.List;

/* renamed from: WM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1483WM implements InterfaceC0601J7 {

    /* renamed from: a */
    public final Clock f16867a;

    /* renamed from: b */
    public final Timeline.Period f16868b;

    /* renamed from: c */
    public final Timeline.Window f16869c;

    /* renamed from: d */
    public final C1414VM f16870d;

    /* renamed from: e */
    public final SparseArray f16871e;

    /* renamed from: f */
    public ListenerSet f16872f;

    /* renamed from: g */
    public Player f16873g;

    /* renamed from: h */
    public HandlerWrapper f16874h;

    /* renamed from: i */
    public boolean f16875i;

    public C1483WM(Clock clock) {
        this.f16867a = (Clock) Assertions.checkNotNull(clock);
        this.f16872f = new ListenerSet(Util.getCurrentOrMainLooper(), clock, new C1159RM(21));
        Timeline.Period period = new Timeline.Period();
        this.f16868b = period;
        this.f16869c = new Timeline.Window();
        this.f16870d = new C1414VM(period);
        this.f16871e = new SparseArray();
    }

    @Override // p000.InterfaceC13890xY0
    /* renamed from: C */
    public final void mo7108C(int i, C12912rY0 c12912rY0, YP0 yp0, C11279hY0 c11279hY0) {
        m7909k(m7907g(i, c12912rY0), 1001, new C1224SM(18));
    }

    @Override // p000.InterfaceC8107sX
    /* renamed from: H */
    public final void mo7110H(int i, C12912rY0 c12912rY0) {
        m7909k(m7907g(i, c12912rY0), IronSourceError.ERROR_RV_LOAD_DURING_SHOW, new C1224SM(20));
    }

    /* renamed from: a */
    public final C0877N7 m7904a() {
        return m7905c(this.f16870d.f16219d);
    }

    @Override // p000.InterfaceC8107sX
    /* renamed from: b */
    public final void mo7126b(int i, C12912rY0 c12912rY0, Exception exc) {
        m7909k(m7907g(i, c12912rY0), 1024, new C1224SM(17));
    }

    /* renamed from: c */
    public final C0877N7 m7905c(C12912rY0 c12912rY0) {
        Assertions.checkNotNull(this.f16873g);
        Timeline timeline = c12912rY0 == null ? null : (Timeline) this.f16870d.f16218c.get(c12912rY0);
        if (c12912rY0 != null && timeline != null) {
            return m7906f(timeline, timeline.getPeriodByUid(c12912rY0.f56196a, this.f16868b).windowIndex, c12912rY0);
        }
        int currentMediaItemIndex = this.f16873g.getCurrentMediaItemIndex();
        Timeline currentTimeline = this.f16873g.getCurrentTimeline();
        if (currentMediaItemIndex >= currentTimeline.getWindowCount()) {
            currentTimeline = Timeline.EMPTY;
        }
        return m7906f(currentTimeline, currentMediaItemIndex, null);
    }

    @Override // p000.InterfaceC13890xY0
    /* renamed from: d */
    public final void mo7129d(int i, C12912rY0 c12912rY0, C11279hY0 c11279hY0) {
        m7909k(m7907g(i, c12912rY0), 1005, new C1224SM(19));
    }

    @Override // p000.InterfaceC8107sX
    /* renamed from: e */
    public final void mo7131e(int i, C12912rY0 c12912rY0, int i2) {
        m7909k(m7907g(i, c12912rY0), IronSourceError.ERROR_RV_SHOW_CALLED_DURING_SHOW, new C1224SM(16));
    }

    /* renamed from: f */
    public final C0877N7 m7906f(Timeline timeline, int i, C12912rY0 c12912rY0) {
        C12912rY0 c12912rY02 = timeline.isEmpty() ? null : c12912rY0;
        long elapsedRealtime = this.f16867a.elapsedRealtime();
        boolean z = timeline.equals(this.f16873g.getCurrentTimeline()) && i == this.f16873g.getCurrentMediaItemIndex();
        long j = 0;
        if (c12912rY02 == null || !c12912rY02.m33837b()) {
            if (z) {
                j = this.f16873g.getContentPosition();
            } else if (!timeline.isEmpty()) {
                j = timeline.getWindow(i, this.f16869c).getDefaultPositionMs();
            }
        } else if (z && this.f16873g.getCurrentAdGroupIndex() == c12912rY02.f56197b && this.f16873g.getCurrentAdIndexInAdGroup() == c12912rY02.f56198c) {
            j = this.f16873g.getCurrentPosition();
        }
        return new C0877N7(elapsedRealtime, timeline, i, c12912rY02, j, this.f16873g.getCurrentTimeline(), this.f16873g.getCurrentMediaItemIndex(), this.f16870d.f16219d, this.f16873g.getCurrentPosition(), this.f16873g.getTotalBufferedDuration());
    }

    /* renamed from: g */
    public final C0877N7 m7907g(int i, C12912rY0 c12912rY0) {
        Assertions.checkNotNull(this.f16873g);
        if (c12912rY0 != null) {
            return ((Timeline) this.f16870d.f16218c.get(c12912rY0)) != null ? m7905c(c12912rY0) : m7906f(Timeline.EMPTY, i, c12912rY0);
        }
        Timeline currentTimeline = this.f16873g.getCurrentTimeline();
        if (i >= currentTimeline.getWindowCount()) {
            currentTimeline = Timeline.EMPTY;
        }
        return m7906f(currentTimeline, i, null);
    }

    /* renamed from: h */
    public final C0877N7 m7908h() {
        return m7905c(this.f16870d.f16221f);
    }

    @Override // p000.InterfaceC13890xY0
    /* renamed from: i */
    public final void mo7138i(int i, C12912rY0 c12912rY0, YP0 yp0, C11279hY0 c11279hY0, IOException iOException, boolean z) {
        C0877N7 m7907g = m7907g(i, c12912rY0);
        m7909k(m7907g, 1003, new C7647m(m7907g, yp0, c11279hY0, iOException, z));
    }

    @Override // p000.InterfaceC8107sX
    /* renamed from: j */
    public final void mo7140j(int i, C12912rY0 c12912rY0) {
        m7909k(m7907g(i, c12912rY0), IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, new C1224SM(21));
    }

    /* renamed from: k */
    public final void m7909k(C0877N7 c0877n7, int i, ListenerSet.Event event) {
        this.f16871e.put(i, c0877n7);
        this.f16872f.sendEvent(i, event);
    }

    @Override // p000.InterfaceC8107sX
    /* renamed from: l */
    public final void mo7144l(int i, C12912rY0 c12912rY0) {
        m7909k(m7907g(i, c12912rY0), 1023, new C1224SM(22));
    }

    /* renamed from: m */
    public final void m7910m(Player player, Looper looper) {
        Assertions.checkState(this.f16873g == null || this.f16870d.f16217b.isEmpty());
        this.f16873g = (Player) Assertions.checkNotNull(player);
        this.f16874h = this.f16867a.createHandler(looper, null);
        this.f16872f = this.f16872f.copy(looper, new C8585zg(5, this, player));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onAudioAttributesChanged(AudioAttributes audioAttributes) {
        m7909k(m7908h(), 20, new C1159RM(10));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onAudioSessionIdChanged(int i) {
        m7909k(m7908h(), 21, new C1159RM(29));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onAvailableCommandsChanged(Player.Commands commands) {
        m7909k(m7904a(), 13, new C1159RM(1));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onCues(List list) {
        C0877N7 m7904a = m7904a();
        m7909k(m7904a, 27, new C7647m(m7904a, (Object) list, 15));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onDeviceInfoChanged(DeviceInfo deviceInfo) {
        m7909k(m7904a(), 29, new C1159RM(25));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onDeviceVolumeChanged(int i, boolean z) {
        m7909k(m7904a(), 30, new C1159RM(19));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onEvents(Player player, Player.Events events) {
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onIsLoadingChanged(boolean z) {
        m7909k(m7904a(), 3, new C1058Ps(29));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onIsPlayingChanged(boolean z) {
        m7909k(m7904a(), 7, new C1159RM(13));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onLoadingChanged(boolean z) {
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onMaxSeekToPreviousPositionChanged(long j) {
        m7909k(m7904a(), 18, new C1224SM(23));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onMediaItemTransition(MediaItem mediaItem, int i) {
        m7909k(m7904a(), 1, new C1159RM(3));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
        m7909k(m7904a(), 14, new C1224SM(5));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onMetadata(Metadata metadata) {
        m7909k(m7904a(), 28, new C1159RM(11));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayWhenReadyChanged(boolean z, int i) {
        m7909k(m7904a(), 5, new C1159RM(20));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        m7909k(m7904a(), 12, new C1058Ps(28));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackStateChanged(int i) {
        m7909k(m7904a(), 4, new C1159RM(24));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackSuppressionReasonChanged(int i) {
        m7909k(m7904a(), 6, new C1159RM(15));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayerError(PlaybackException playbackException) {
        C12912rY0 c12912rY0;
        C0877N7 m7904a = (!(playbackException instanceof ExoPlaybackException) || (c12912rY0 = ((ExoPlaybackException) playbackException).f21194f) == null) ? m7904a() : m7905c(c12912rY0);
        m7909k(m7904a, 10, new C7647m(m7904a, (Object) playbackException, 16));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayerErrorChanged(PlaybackException playbackException) {
        C12912rY0 c12912rY0;
        m7909k((!(playbackException instanceof ExoPlaybackException) || (c12912rY0 = ((ExoPlaybackException) playbackException).f21194f) == null) ? m7904a() : m7905c(c12912rY0), 10, new C1159RM(18));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayerStateChanged(boolean z, int i) {
        m7909k(m7904a(), -1, new C1159RM(9));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
        m7909k(m7904a(), 15, new C1224SM(0));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPositionDiscontinuity(int i) {
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onRenderedFirstFrame() {
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onRepeatModeChanged(int i) {
        m7909k(m7904a(), 8, new C1224SM(4));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onSeekBackIncrementChanged(long j) {
        m7909k(m7904a(), 16, new C1224SM(13));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onSeekForwardIncrementChanged(long j) {
        m7909k(m7904a(), 17, new C1224SM(26));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onShuffleModeEnabledChanged(boolean z) {
        m7909k(m7904a(), 9, new C1224SM(10));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onSkipSilenceEnabledChanged(boolean z) {
        m7909k(m7908h(), 23, new C1159RM(4));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onSurfaceSizeChanged(int i, int i2) {
        m7909k(m7908h(), 24, new C1224SM(11));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onTimelineChanged(Timeline timeline, int i) {
        Player player = (Player) Assertions.checkNotNull(this.f16873g);
        C1414VM c1414vm = this.f16870d;
        c1414vm.f16219d = C1414VM.m7621b(player, c1414vm.f16217b, c1414vm.f16220e, c1414vm.f16216a);
        c1414vm.m7624d(player.getCurrentTimeline());
        m7909k(m7904a(), 0, new C1159RM(2));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
        m7909k(m7904a(), 19, new C1224SM(24));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onTracksChanged(Tracks tracks) {
        m7909k(m7904a(), 2, new C1159RM(8));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onVideoSizeChanged(VideoSize videoSize) {
        C0877N7 m7908h = m7908h();
        m7909k(m7908h, 25, new C7647m(m7908h, (Object) videoSize, 17));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onVolumeChanged(float f) {
        m7909k(m7908h(), 22, new C1159RM(5));
    }

    @Override // p000.InterfaceC13890xY0
    /* renamed from: v */
    public final void mo7146v(int i, C12912rY0 c12912rY0, C11279hY0 c11279hY0) {
        C0877N7 m7907g = m7907g(i, c12912rY0);
        m7909k(m7907g, 1004, new C8585zg(6, m7907g, c11279hY0));
    }

    @Override // p000.InterfaceC13890xY0
    /* renamed from: w */
    public final void mo7147w(int i, C12912rY0 c12912rY0, YP0 yp0, C11279hY0 c11279hY0) {
        m7909k(m7907g(i, c12912rY0), 1000, new C1224SM(14));
    }

    @Override // p000.InterfaceC13890xY0
    /* renamed from: z */
    public final void mo7150z(int i, C12912rY0 c12912rY0, YP0 yp0, C11279hY0 c11279hY0) {
        m7909k(m7907g(i, c12912rY0), 1002, new C1224SM(15));
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPositionDiscontinuity(final Player.PositionInfo positionInfo, final Player.PositionInfo positionInfo2, final int i) {
        if (i == 1) {
            this.f16875i = false;
        }
        Player player = (Player) Assertions.checkNotNull(this.f16873g);
        C1414VM c1414vm = this.f16870d;
        c1414vm.f16219d = C1414VM.m7621b(player, c1414vm.f16217b, c1414vm.f16220e, c1414vm.f16216a);
        final C0877N7 m7904a = m7904a();
        m7909k(m7904a, 11, new ListenerSet.Event(m7904a, i, positionInfo, positionInfo2) { // from class: TM

            /* renamed from: a */
            public final /* synthetic */ int f14666a;

            {
                this.f14666a = i;
            }

            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                InterfaceC0943O7 interfaceC0943O7 = (InterfaceC0943O7) obj;
                interfaceC0943O7.getClass();
                C11768kY0 c11768kY0 = (C11768kY0) interfaceC0943O7;
                int i2 = this.f14666a;
                if (i2 == 1) {
                    c11768kY0.f50970u = true;
                }
                c11768kY0.f50960k = i2;
            }
        });
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onCues(CueGroup cueGroup) {
        m7909k(m7904a(), 27, new C1159RM(27));
    }
}
