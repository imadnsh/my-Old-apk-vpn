package p000;

import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException;
import java.util.ArrayList;

/* renamed from: wy */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8401wy extends Mv2 {

    /* renamed from: l */
    public final long f60037l;

    /* renamed from: m */
    public final long f60038m;

    /* renamed from: n */
    public final boolean f60039n;

    /* renamed from: o */
    public final boolean f60040o;

    /* renamed from: p */
    public final boolean f60041p;

    /* renamed from: q */
    public final ArrayList f60042q;

    /* renamed from: r */
    public final Timeline.Window f60043r;

    /* renamed from: s */
    public C8338vy f60044s;

    /* renamed from: t */
    public ClippingMediaSource$IllegalClippingException f60045t;

    /* renamed from: u */
    public long f60046u;

    /* renamed from: v */
    public long f60047v;

    public C8401wy(InterfaceC13238tY0 interfaceC13238tY0, long j, long j2, boolean z, boolean z2, boolean z3) {
        super((InterfaceC13238tY0) Assertions.checkNotNull(interfaceC13238tY0));
        Assertions.checkArgument(j >= 0);
        this.f60037l = j;
        this.f60038m = j2;
        this.f60039n = z;
        this.f60040o = z2;
        this.f60041p = z3;
        this.f60042q = new ArrayList();
        this.f60043r = new Timeline.Window();
    }

    @Override // p000.Mv2
    /* renamed from: B */
    public final void mo4841B(Timeline timeline) {
        if (this.f60045t != null) {
            return;
        }
        m35557E(timeline);
    }

    /* renamed from: E */
    public final void m35557E(Timeline timeline) {
        long j;
        long j2;
        long j3;
        Timeline.Window window = this.f60043r;
        timeline.getWindow(0, window);
        long positionInFirstPeriodUs = window.getPositionInFirstPeriodUs();
        C8338vy c8338vy = this.f60044s;
        long j4 = this.f60038m;
        ArrayList arrayList = this.f60042q;
        if (c8338vy == null || arrayList.isEmpty() || this.f60040o) {
            boolean z = this.f60041p;
            j = this.f60037l;
            if (z) {
                long defaultPositionUs = window.getDefaultPositionUs();
                j += defaultPositionUs;
                j2 = defaultPositionUs + j4;
            } else {
                j2 = j4;
            }
            this.f60046u = positionInFirstPeriodUs + j;
            this.f60047v = j4 != Long.MIN_VALUE ? positionInFirstPeriodUs + j2 : Long.MIN_VALUE;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                C8271uy c8271uy = (C8271uy) arrayList.get(i);
                long j5 = this.f60046u;
                long j6 = this.f60047v;
                c8271uy.f58752e = j5;
                c8271uy.f58753f = j6;
            }
            j3 = j2;
        } else {
            j = this.f60046u - positionInFirstPeriodUs;
            j3 = j4 != Long.MIN_VALUE ? this.f60047v - positionInFirstPeriodUs : Long.MIN_VALUE;
        }
        try {
            C8338vy c8338vy2 = new C8338vy(timeline, j, j3);
            this.f60044s = c8338vy2;
            m307q(c8338vy2);
        } catch (ClippingMediaSource$IllegalClippingException e) {
            this.f60045t = e;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((C8271uy) arrayList.get(i2)).f58754g = this.f60045t;
            }
        }
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: c */
    public final InterfaceC12094mY0 mo7024c(C12912rY0 c12912rY0, C1091QM c1091qm, long j) {
        C8271uy c8271uy = new C8271uy(this.f9746k.mo7024c(c12912rY0, c1091qm, j), this.f60039n, this.f60046u, this.f60047v);
        this.f60042q.add(c8271uy);
        return c8271uy;
    }

    @Override // p000.AbstractC7790oC, p000.InterfaceC13238tY0
    /* renamed from: d */
    public final void mo7025d() {
        ClippingMediaSource$IllegalClippingException clippingMediaSource$IllegalClippingException = this.f60045t;
        if (clippingMediaSource$IllegalClippingException != null) {
            throw clippingMediaSource$IllegalClippingException;
        }
        super.mo7025d();
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: g */
    public final boolean mo7026g(MediaItem mediaItem) {
        InterfaceC13238tY0 interfaceC13238tY0 = this.f9746k;
        return interfaceC13238tY0.mo4844a().clippingConfiguration.equals(mediaItem.clippingConfiguration) && interfaceC13238tY0.mo7026g(mediaItem);
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: h */
    public final void mo7027h(InterfaceC12094mY0 interfaceC12094mY0) {
        ArrayList arrayList = this.f60042q;
        Assertions.checkState(arrayList.remove(interfaceC12094mY0));
        this.f9746k.mo7027h(((C8271uy) interfaceC12094mY0).f58748a);
        if (!arrayList.isEmpty() || this.f60040o) {
            return;
        }
        m35557E(((C8338vy) Assertions.checkNotNull(this.f60044s)).f8788a);
    }

    @Override // p000.AbstractC7790oC, p000.AbstractC0052Am
    /* renamed from: s */
    public final void mo309s() {
        super.mo309s();
        this.f60045t = null;
        this.f60044s = null;
    }
}
