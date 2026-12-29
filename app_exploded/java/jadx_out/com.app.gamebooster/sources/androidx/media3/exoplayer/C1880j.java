package androidx.media3.exoplayer;

import androidx.media3.common.FlagSet;
import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.ExoPlayerImplInternal;

/* renamed from: androidx.media3.exoplayer.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C1880j implements ListenerSet.Event, ListenerSet.IterationFinishedEvent, ExoPlayerImplInternal.PlaybackInfoUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ int f21231a;

    /* renamed from: b */
    public final /* synthetic */ ExoPlayerImpl f21232b;

    public /* synthetic */ C1880j(ExoPlayerImpl exoPlayerImpl, int i) {
        this.f21231a = i;
        this.f21232b = exoPlayerImpl;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        switch (this.f21231a) {
            case 0:
                this.f21232b.lambda$setPlaylistMetadata$7((Player.Listener) obj);
                break;
            default:
                this.f21232b.lambda$updateAvailableCommands$26((Player.Listener) obj);
                break;
        }
    }

    @Override // androidx.media3.exoplayer.ExoPlayerImplInternal.PlaybackInfoUpdateListener
    public void onPlaybackInfoUpdate(ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
        this.f21232b.lambda$new$2(playbackInfoUpdate);
    }

    @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
    public void invoke(Object obj, FlagSet flagSet) {
        this.f21232b.lambda$new$0((Player.Listener) obj, flagSet);
    }
}
