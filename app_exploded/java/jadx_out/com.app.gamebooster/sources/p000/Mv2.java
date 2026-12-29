package p000;

import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class Mv2 extends AbstractC7790oC {

    /* renamed from: k */
    public final InterfaceC13238tY0 f9746k;

    public Mv2(InterfaceC13238tY0 interfaceC13238tY0) {
        this.f9746k = interfaceC13238tY0;
    }

    /* renamed from: A */
    public C12912rY0 mo4840A(C12912rY0 c12912rY0) {
        return c12912rY0;
    }

    /* renamed from: B */
    public abstract void mo4841B(Timeline timeline);

    /* renamed from: C */
    public final void m4842C() {
        m32954z(null, this.f9746k);
    }

    /* renamed from: D */
    public void mo4843D() {
        m4842C();
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: a */
    public final MediaItem mo4844a() {
        return this.f9746k.mo4844a();
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: b */
    public void mo4845b(MediaItem mediaItem) {
        this.f9746k.mo4845b(mediaItem);
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: e */
    public final boolean mo4846e() {
        return this.f9746k.mo4846e();
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: f */
    public final Timeline mo4847f() {
        return this.f9746k.mo4847f();
    }

    @Override // p000.AbstractC0052Am
    /* renamed from: p */
    public final void mo306p(InterfaceC13416ud2 interfaceC13416ud2) {
        this.f53831j = interfaceC13416ud2;
        this.f53830i = Util.createHandlerForCurrentLooper();
        mo4843D();
    }

    @Override // p000.AbstractC7790oC
    /* renamed from: v */
    public final C12912rY0 mo4848v(Object obj, C12912rY0 c12912rY0) {
        return mo4840A(c12912rY0);
    }

    @Override // p000.AbstractC7790oC
    /* renamed from: w */
    public final long mo4849w(long j, Object obj) {
        return j;
    }

    @Override // p000.AbstractC7790oC
    /* renamed from: x */
    public final int mo4850x(int i, Object obj) {
        return i;
    }

    @Override // p000.AbstractC7790oC
    /* renamed from: y */
    public final void mo4851y(Object obj, AbstractC0052Am abstractC0052Am, Timeline timeline) {
        mo4841B(timeline);
    }
}
