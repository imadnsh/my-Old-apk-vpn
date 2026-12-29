package p000;

import android.net.Uri;
import android.os.Looper;
import androidx.media3.common.C1848C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* renamed from: et1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C10852et1 extends AbstractC0052Am {

    /* renamed from: h */
    public final InterfaceC0826MJ f44451h;

    /* renamed from: i */
    public final WX0 f44452i;

    /* renamed from: j */
    public final InterfaceC8308vX f44453j;

    /* renamed from: k */
    public final C1550XO f44454k;

    /* renamed from: l */
    public final int f44455l;

    /* renamed from: m */
    public boolean f44456m = true;

    /* renamed from: n */
    public long f44457n = C1848C.TIME_UNSET;

    /* renamed from: o */
    public boolean f44458o;

    /* renamed from: p */
    public boolean f44459p;

    /* renamed from: q */
    public InterfaceC13416ud2 f44460q;

    /* renamed from: r */
    public MediaItem f44461r;

    public C10852et1(MediaItem mediaItem, InterfaceC0826MJ interfaceC0826MJ, WX0 wx0, InterfaceC8308vX interfaceC8308vX, C1550XO c1550xo, int i) {
        this.f44461r = mediaItem;
        this.f44451h = interfaceC0826MJ;
        this.f44452i = wx0;
        this.f44453j = interfaceC8308vX;
        this.f44454k = c1550xo;
        this.f44455l = i;
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: a */
    public final synchronized MediaItem mo4844a() {
        return this.f44461r;
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: b */
    public final synchronized void mo4845b(MediaItem mediaItem) {
        this.f44461r = mediaItem;
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: c */
    public final InterfaceC12094mY0 mo7024c(C12912rY0 c12912rY0, C1091QM c1091qm, long j) {
        InterfaceC0955OJ createDataSource = this.f44451h.createDataSource();
        InterfaceC13416ud2 interfaceC13416ud2 = this.f44460q;
        if (interfaceC13416ud2 != null) {
            createDataSource.addTransferListener(interfaceC13416ud2);
        }
        MediaItem.LocalConfiguration localConfiguration = (MediaItem.LocalConfiguration) Assertions.checkNotNull(mo4844a().localConfiguration);
        Uri uri = localConfiguration.uri;
        return new C10362bt1(uri, createDataSource, new C0495HS((InterfaceC13009s50) this.f44452i.f17003b, false), this.f44453j, new C8030rX(this.f498d.f56193c, 0, c12912rY0), this.f44454k, new C13727wY0(this.f497c.f59770c, 0, c12912rY0), this, c1091qm, localConfiguration.customCacheKey, this.f44455l, Util.msToUs(localConfiguration.imageDurationMs));
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: d */
    public final void mo7025d() {
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: g */
    public final boolean mo7026g(MediaItem mediaItem) {
        MediaItem.LocalConfiguration localConfiguration = (MediaItem.LocalConfiguration) Assertions.checkNotNull(mo4844a().localConfiguration);
        MediaItem.LocalConfiguration localConfiguration2 = mediaItem.localConfiguration;
        return localConfiguration2 != null && localConfiguration2.uri.equals(localConfiguration.uri) && localConfiguration2.imageDurationMs == localConfiguration.imageDurationMs && Util.areEqual(localConfiguration2.customCacheKey, localConfiguration.customCacheKey);
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: h */
    public final void mo7027h(InterfaceC12094mY0 interfaceC12094mY0) {
        C10362bt1 c10362bt1 = (C10362bt1) interfaceC12094mY0;
        if (c10362bt1.f22125w) {
            for (C12232nL1 c12232nL1 : c10362bt1.f22122t) {
                c12232nL1.m32679g();
                InterfaceC7815oX interfaceC7815oX = c12232nL1.f53146h;
                if (interfaceC7815oX != null) {
                    interfaceC7815oX.mo6569d(c12232nL1.f53143e);
                    c12232nL1.f53146h = null;
                    c12232nL1.f53145g = null;
                }
            }
        }
        c10362bt1.f22114l.m3167P(c10362bt1);
        c10362bt1.f22119q.removeCallbacksAndMessages(null);
        c10362bt1.f22120r = null;
        c10362bt1.f22102N = true;
    }

    @Override // p000.AbstractC0052Am
    /* renamed from: p */
    public final void mo306p(InterfaceC13416ud2 interfaceC13416ud2) {
        this.f44460q = interfaceC13416ud2;
        Looper looper = (Looper) Assertions.checkNotNull(Looper.myLooper());
        C13451up1 c13451up1 = (C13451up1) Assertions.checkStateNotNull(this.f501g);
        InterfaceC8308vX interfaceC8308vX = this.f44453j;
        interfaceC8308vX.mo9252b(looper, c13451up1);
        interfaceC8308vX.prepare();
        m29213v();
    }

    @Override // p000.AbstractC0052Am
    /* renamed from: s */
    public final void mo309s() {
        this.f44453j.release();
    }

    /* renamed from: v */
    public final void m29213v() {
        long j = this.f44457n;
        boolean z = this.f44458o;
        boolean z2 = this.f44459p;
        MediaItem mo4844a = mo4844a();
        Timeline ru1 = new RU1(C1848C.TIME_UNSET, C1848C.TIME_UNSET, j, j, 0L, 0L, z, false, false, null, mo4844a, z2 ? mo4844a.liveConfiguration : null);
        if (this.f44456m) {
            ru1 = new C10526ct1(ru1);
        }
        m307q(ru1);
    }

    /* renamed from: w */
    public final void m29214w(long j, boolean z, boolean z2) {
        if (j == C1848C.TIME_UNSET) {
            j = this.f44457n;
        }
        if (!this.f44456m && this.f44457n == j && this.f44458o == z && this.f44459p == z2) {
            return;
        }
        this.f44457n = j;
        this.f44458o = z;
        this.f44459p = z2;
        this.f44456m = false;
        m29213v();
    }
}
