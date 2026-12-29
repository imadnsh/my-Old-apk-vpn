package p000;

import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.p004ui.PlayerView;
import androidx.media3.p004ui.SubtitleView;

/* renamed from: zp1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class ViewOnLayoutChangeListenerC14264zp1 implements Player.Listener, View.OnLayoutChangeListener, View.OnClickListener, InterfaceC12144mp1, InterfaceC10350bp1 {

    /* renamed from: a */
    public final Timeline.Period f62046a = new Timeline.Period();

    /* renamed from: b */
    public Object f62047b;

    /* renamed from: c */
    public final /* synthetic */ PlayerView f62048c;

    public ViewOnLayoutChangeListenerC14264zp1(PlayerView playerView) {
        this.f62048c = playerView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = PlayerView.f21267H;
        this.f62048c.m10241j();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onCues(CueGroup cueGroup) {
        SubtitleView subtitleView = this.f62048c.f21283i;
        if (subtitleView != null) {
            subtitleView.setCues(cueGroup.cues);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        PlayerView.m10233b((TextureView) view, this.f62048c.f21274G);
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayWhenReadyChanged(boolean z, int i) {
        int i2 = PlayerView.f21267H;
        PlayerView playerView = this.f62048c;
        playerView.m10243l();
        if (!playerView.m10236e() || !playerView.f21272E) {
            playerView.m10237f(false);
            return;
        }
        C12307np1 c12307np1 = playerView.f21286l;
        if (c12307np1 != null) {
            c12307np1.m32822g();
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackStateChanged(int i) {
        int i2 = PlayerView.f21267H;
        PlayerView playerView = this.f62048c;
        playerView.m10243l();
        playerView.m10245n();
        if (!playerView.m10236e() || !playerView.f21272E) {
            playerView.m10237f(false);
            return;
        }
        C12307np1 c12307np1 = playerView.f21286l;
        if (c12307np1 != null) {
            c12307np1.m32822g();
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        C12307np1 c12307np1;
        int i2 = PlayerView.f21267H;
        PlayerView playerView = this.f62048c;
        if (playerView.m10236e() && playerView.f21272E && (c12307np1 = playerView.f21286l) != null) {
            c12307np1.m32822g();
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onRenderedFirstFrame() {
        PlayerView playerView = this.f62048c;
        View view = playerView.f21277c;
        if (view != null) {
            view.setVisibility(4);
            if (!playerView.m10234c()) {
                playerView.m10235d();
                return;
            }
            ImageView imageView = playerView.f21281g;
            if (imageView != null) {
                imageView.setVisibility(4);
            }
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onSurfaceSizeChanged(int i, int i2) {
        PlayerView playerView = this.f62048c;
        View view = playerView.f21278d;
        if (Util.SDK_INT == 34 && (view instanceof SurfaceView)) {
            ((C8793Cp1) Assertions.checkNotNull(playerView.f21280f)).m1404b(playerView.f21289o, (SurfaceView) view, new RunnableC12416oV0(playerView, 21));
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onTracksChanged(Tracks tracks) {
        PlayerView playerView = this.f62048c;
        Player player = (Player) Assertions.checkNotNull(playerView.f21293s);
        Timeline currentTimeline = player.isCommandAvailable(17) ? player.getCurrentTimeline() : Timeline.EMPTY;
        if (currentTimeline.isEmpty()) {
            this.f62047b = null;
        } else {
            boolean isCommandAvailable = player.isCommandAvailable(30);
            Timeline.Period period = this.f62046a;
            if (!isCommandAvailable || player.getCurrentTracks().isEmpty()) {
                Object obj = this.f62047b;
                if (obj != null) {
                    int indexOfPeriod = currentTimeline.getIndexOfPeriod(obj);
                    if (indexOfPeriod != -1) {
                        if (player.getCurrentMediaItemIndex() == currentTimeline.getPeriod(indexOfPeriod, period).windowIndex) {
                            return;
                        }
                    }
                    this.f62047b = null;
                }
            } else {
                this.f62047b = currentTimeline.getPeriod(player.getCurrentPeriodIndex(), period, true).uid;
            }
        }
        playerView.m10246o(false);
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onVideoSizeChanged(VideoSize videoSize) {
        PlayerView playerView;
        Player player;
        if (videoSize.equals(VideoSize.UNKNOWN) || (player = (playerView = this.f62048c).f21293s) == null || player.getPlaybackState() == 1) {
            return;
        }
        playerView.m10242k();
    }
}
