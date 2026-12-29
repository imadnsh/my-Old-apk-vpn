package p000;

import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.util.Size;

/* renamed from: dP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final /* synthetic */ class C6430dP implements InterfaceC11861l32 {

    /* renamed from: a */
    public final /* synthetic */ int f43330a;

    /* renamed from: b */
    public final /* synthetic */ Object f43331b;

    /* renamed from: c */
    public final /* synthetic */ Object f43332c;

    public /* synthetic */ C6430dP(int i, Object obj, Object obj2) {
        this.f43330a = i;
        this.f43331b = obj;
        this.f43332c = obj2;
    }

    @Override // p000.InterfaceC11861l32
    public final Object get() {
        SimpleBasePlayer.State lambda$setVideoTextureView$20;
        SimpleBasePlayer.State lambda$setPlaylistMetadata$15;
        SimpleBasePlayer.State lambda$setVideoSurfaceHolder$18;
        SimpleBasePlayer.State lambda$setVideoSurfaceView$19;
        SimpleBasePlayer.State lambda$setAudioAttributes$30;
        SimpleBasePlayer.State lambda$setPlaybackParameters$11;
        SimpleBasePlayer.State lambda$setTrackSelectionParameters$14;
        switch (this.f43330a) {
            case 0:
                return new C10689dt1((InterfaceC0826MJ) this.f43332c, ((C6493eP) this.f43331b).f44076a);
            case 1:
                lambda$setVideoTextureView$20 = SimpleBasePlayer.lambda$setVideoTextureView$20((SimpleBasePlayer.State) this.f43331b, (Size) this.f43332c);
                return lambda$setVideoTextureView$20;
            case 2:
                lambda$setPlaylistMetadata$15 = SimpleBasePlayer.lambda$setPlaylistMetadata$15((SimpleBasePlayer.State) this.f43331b, (MediaMetadata) this.f43332c);
                return lambda$setPlaylistMetadata$15;
            case 3:
                lambda$setVideoSurfaceHolder$18 = SimpleBasePlayer.lambda$setVideoSurfaceHolder$18((SimpleBasePlayer.State) this.f43331b, (SurfaceHolder) this.f43332c);
                return lambda$setVideoSurfaceHolder$18;
            case 4:
                lambda$setVideoSurfaceView$19 = SimpleBasePlayer.lambda$setVideoSurfaceView$19((SimpleBasePlayer.State) this.f43331b, (SurfaceView) this.f43332c);
                return lambda$setVideoSurfaceView$19;
            case 5:
                lambda$setAudioAttributes$30 = SimpleBasePlayer.lambda$setAudioAttributes$30((SimpleBasePlayer.State) this.f43331b, (AudioAttributes) this.f43332c);
                return lambda$setAudioAttributes$30;
            case 6:
                lambda$setPlaybackParameters$11 = SimpleBasePlayer.lambda$setPlaybackParameters$11((SimpleBasePlayer.State) this.f43331b, (PlaybackParameters) this.f43332c);
                return lambda$setPlaybackParameters$11;
            default:
                lambda$setTrackSelectionParameters$14 = SimpleBasePlayer.lambda$setTrackSelectionParameters$14((SimpleBasePlayer.State) this.f43331b, (TrackSelectionParameters) this.f43332c);
                return lambda$setTrackSelectionParameters$14;
        }
    }
}
