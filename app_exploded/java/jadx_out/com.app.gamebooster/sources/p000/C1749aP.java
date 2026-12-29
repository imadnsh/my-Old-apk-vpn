package p000;

import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;

/* renamed from: aP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1749aP implements GX0 {

    /* renamed from: a */
    public final BZ1 f20036a;

    /* renamed from: b */
    public final InterfaceC1682ZO f20037b;

    /* renamed from: c */
    public TG1 f20038c;

    /* renamed from: d */
    public GX0 f20039d;

    /* renamed from: e */
    public boolean f20040e = true;

    /* renamed from: f */
    public boolean f20041f;

    public C1749aP(InterfaceC1682ZO interfaceC1682ZO, Clock clock) {
        this.f20037b = interfaceC1682ZO;
        this.f20036a = new BZ1(clock);
    }

    @Override // p000.GX0
    /* renamed from: d */
    public final boolean mo2656d() {
        if (!this.f20040e) {
            return ((GX0) Assertions.checkNotNull(this.f20039d)).mo2656d();
        }
        this.f20036a.getClass();
        return false;
    }

    @Override // p000.GX0
    /* renamed from: g */
    public final long mo689g() {
        return this.f20040e ? this.f20036a.mo689g() : ((GX0) Assertions.checkNotNull(this.f20039d)).mo689g();
    }

    @Override // p000.GX0
    public final PlaybackParameters getPlaybackParameters() {
        GX0 gx0 = this.f20039d;
        return gx0 != null ? gx0.getPlaybackParameters() : this.f20036a.f1148e;
    }

    @Override // p000.GX0
    public final void setPlaybackParameters(PlaybackParameters playbackParameters) {
        GX0 gx0 = this.f20039d;
        if (gx0 != null) {
            gx0.setPlaybackParameters(playbackParameters);
            playbackParameters = this.f20039d.getPlaybackParameters();
        }
        this.f20036a.setPlaybackParameters(playbackParameters);
    }
}
